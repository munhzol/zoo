package zoo;

abstract class Animal {
    private String name;
    private String type;

    // fond, enclosure, cage, ..
    private String habitatType;

    public Animal(String name, String type, String habitatType) {
        this.name = name;
        this.type = type;
        this.habitatType = habitatType;
    }

    public String getName() {
        return name;
    }

    public String getHabitatType() {
        return habitatType;
    }

    public String getType() {
        return type;
    }

}