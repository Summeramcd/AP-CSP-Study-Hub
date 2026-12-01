
public class StudyTopic {

    private String name;
    private String description;

    public StudyTopic(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void displayTopic() {
        System.out.println("\n" + name);
        System.out.println(description);
    }
}
