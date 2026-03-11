package it.codeland.academyfrancoise.core.models;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class HeroSlider {

    @Self
    private Resource resource;

    private List<Slide> slides = new ArrayList<>();

    @PostConstruct
    protected void init() {
        Resource slidesNode = resource.getChild("slides");
        if (slidesNode != null) {
            for (Resource child : slidesNode.getChildren()) {
                ValueMap props = child.getValueMap();
                String title = props.get("title", String.class);
                if (title != null && !title.isEmpty()) {
                    Slide slide = new Slide();
                    slide.setImage(props.get("image", ""));
                    slide.setTitle(title);
                    slide.setPretitle(props.get("pretitle", ""));
                    slide.setSubtitle(props.get("subtitle", ""));
                    slide.setCtaText(props.get("ctaText", ""));
                    slide.setCtaLink(props.get("ctaLink", ""));
                    slides.add(slide);
                }
            }
        }
    }

    public List<Slide> getSlides() {
        return slides;
    }

    public boolean getHasSlides() {
        return !slides.isEmpty();
    }
}
