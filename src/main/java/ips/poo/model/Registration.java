package ips.poo.model;

public class Registration {

    private String option;
    private String item;
    private String name;
    private String message;

    public Registration(String option, String item, String name, String message) {
        this.option = option;
        this.item = item;
        this.name = name;
        this.message = message;
    }

    public String getOption() {
        return option;
    }

    public String getItem() {
        return item;
    }

    public String getName() {
        return name;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "Registration{" +
                "option='" + option + '\'' +
                ", item='" + item + '\'' +
                ", name='" + name + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}