public class Snippet {
    private String title;
    private String tags;
    private String code;

    public Snippet(String title, String tags, String code) {
        this.title = title;
        this.tags = tags;
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getTags() {
        return tags;
    }

    public String getCode() {
        return code;
    }

    public boolean matches(String keyword) {
        String search = keyword.toLowerCase();
        return title.toLowerCase().contains(search)
            || tags.toLowerCase().contains(search)
            || code.toLowerCase().contains(search);
    }

    public void print(int number) {
        System.out.println("\n[" + number + "] " + title + " | Tags: " + tags);
        System.out.println("----------------------------------------");
        System.out.println(code);
        System.out.println("----------------------------------------");
    }
}