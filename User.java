package libraryManagement.library;

public abstract class User {
    protected String id;
    protected String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setDetails(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayBasicInfo() {
        System.out.println("User ID  : " + id);
        System.out.println("User Name: " + name);
    }

    public abstract void displayInfo();
}
