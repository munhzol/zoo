package zoo;

import java.util.*;

public class House {
    private String name;
    private boolean isCage;
    private boolean isPond;
    private int capacity;
    private boolean canHouseSameTypeAnimals;
    private ArrayList<Animal> animals = new ArrayList<>();

    public House(String name, boolean isCage, boolean isPond, int capacity, boolean canHouseSameTypeAnimals) {
        this.name = name;
        this.isCage = isCage;
        this.isPond = isPond;
        this.capacity = capacity;
        this.canHouseSameTypeAnimals = canHouseSameTypeAnimals;
    }

    public void addAnimal(Animal animal) {
        if (animals.size() < capacity) {

            if(!canHouseSameTypeAnimals) {
                for(Animal a : animals) {
                    if(a.getType().equals(animal.getType())) {
                        System.out.println("Cannot add animal of the same type");
                        return;
                    }
                }
            }




            animals.add(animal);
        } else {
            System.out.println("House is full");
        }
    }



}
