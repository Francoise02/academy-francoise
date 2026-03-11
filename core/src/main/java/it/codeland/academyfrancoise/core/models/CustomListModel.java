package it.codeland.academyfrancoise.core.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CustomListModel {

    private static final int ITEMS_PER_PAGE = 3;
    private static final String COMPONENT_RESOURCE_TYPE = "academy-francoise/components/content/hello-text";
    private static final String COMPONENT_PROPERTY_NAME = "greeting";

    @Self
    private SlingHttpServletRequest request;

    @ValueMapValue
    private String parentPage;

    @ValueMapValue
    private String listTitle;

    @ValueMapValue
    private String layout;

    @ValueMapValue
    private String showIcon;

    @ValueMapValue
    private String linkItems;

    @ValueMapValue
    private String showDescription;

    private List<CustomListItem> allItems = new ArrayList<>();
    private List<CustomListItem> paginatedItems = new ArrayList<>();
    private int currentPageNum = 1;
    private int totalPages = 1;

    @PostConstruct
    protected void init() {
        String[] selectors = request.getRequestPathInfo().getSelectors();
        if (selectors != null && selectors.length > 0) {
            try {
                currentPageNum = Integer.parseInt(selectors[0]);
            } catch (NumberFormatException e) {
                currentPageNum = 1;
            }
        }

        ResourceResolver resolver = request.getResourceResolver();
        PageManager pageManager = resolver.adaptTo(PageManager.class);

        Page rootPage = null;
        if (parentPage != null && !parentPage.isEmpty()) {
            rootPage = pageManager.getPage(parentPage);
        } else {
            Page containingPage = pageManager.getContainingPage(request.getResource());
            rootPage = containingPage;
        }

        if (rootPage != null) {
            Iterator<Page> children = rootPage.listChildren();
            while (children.hasNext()) {
                Page child = children.next();
                CustomListItem item = new CustomListItem();
                item.setTitle(child.getTitle());
                item.setPath(child.getPath());
                item.setDescription(child.getDescription());
                item.setComponentProperty(findComponentProperty(child));
                allItems.add(item);
            }
        }

        totalPages = Math.max(1, (int) Math.ceil((double) allItems.size() / ITEMS_PER_PAGE));
        if (currentPageNum < 1) currentPageNum = 1;
        if (currentPageNum > totalPages) currentPageNum = totalPages;

        int start = (currentPageNum - 1) * ITEMS_PER_PAGE;
        int end = Math.min(start + ITEMS_PER_PAGE, allItems.size());
        if (start < allItems.size()) {
            paginatedItems = allItems.subList(start, end);
        }
    }

    private String findComponentProperty(Page page) {
        Resource content = page.getContentResource();
        if (content == null) return null;

        Resource parsys = content.getChild("par");
        if (parsys == null) return null;

        for (Resource comp : parsys.getChildren()) {
            ValueMap props = comp.getValueMap();
            String rt = props.get("sling:resourceType", "");
            if (COMPONENT_RESOURCE_TYPE.equals(rt)) {
                return props.get(COMPONENT_PROPERTY_NAME, String.class);
            }
        }
        return null;
    }

    public List<CustomListItem> getItems() {
        return paginatedItems;
    }

    public int getCurrentPageNum() {
        return currentPageNum;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getTotalItems() {
        return allItems.size();
    }

    public boolean getHasPrevious() {
        return currentPageNum > 1;
    }

    public boolean getHasNext() {
        return currentPageNum < totalPages;
    }

    public int getPreviousPageNum() {
        return currentPageNum - 1;
    }

    public int getNextPageNum() {
        return currentPageNum + 1;
    }

    public boolean getHasItems() {
        return !allItems.isEmpty();
    }

    public String getListTitle() {
        return listTitle;
    }

    public boolean getIsCardLayout() {
        return "card".equals(layout);
    }

    public boolean getShowIcon() {
        return "true".equals(showIcon);
    }

    public boolean getLinkItems() {
        return "true".equals(linkItems);
    }

    public boolean getShowDescription() {
        return "true".equals(showDescription);
    }

    public boolean getShowPagination() {
        return totalPages > 1;
    }

    public List<Integer> getPageNumbers() {
        List<Integer> pages = new ArrayList<>();
        for (int i = 1; i <= totalPages; i++) {
            pages.add(i);
        }
        return pages;
    }
}
