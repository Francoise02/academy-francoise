package it.codeland.academyfrancoise.core.models;

public class CustomListItem {

    private String title;
    private String path;
    private String description;
    private String componentProperty;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getComponentProperty() {
        return componentProperty;
    }

    public void setComponentProperty(String componentProperty) {
        this.componentProperty = componentProperty;
    }

    public String getLink() {
        return path + ".html";
    }
}
