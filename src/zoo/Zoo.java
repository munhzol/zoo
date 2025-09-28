package zoo;

import java.util.*;

public class Zoo {

    // Using ArrayList to store all animals in the zoo
    ArrayList<Animal> animals = new ArrayList<>();

    // Using TreeSet to avoid duplicate animal types and keep them sorted
    Set<String> visitorsMap = new TreeSet<>();

    // Using ArrayDeque as a queue for feeding animals in a round
    ArrayDeque<Animal> feedQue = new ArrayDeque<>();

    public void addAnimal(Animal animal) {
        animals.add(animal);

        visitorsMap.add(animal.getType());

        // Feed the animal when added to the zoo
        this.feedAnimal(animal);
    }

    //Feed zoo animals in a round, 1 by 1
    public void feedAnimal(Animal newAnimal) {
        
        Animal amimal = newAnimal == null ? feedQue.poll() : newAnimal;

        System.out.println("Feeding " + amimal.getType() + ": " + amimal.getName());
        feedQue.add(amimal);
    }

    public void displayVisitorsMap() {
        System.out.println(visitorsMap);
    }

    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        Animal bird = new Bird("Parrot", "Bird", "cage");
        Animal reptile = new Reptile("Lizard", "Reptile", "enclosure");

        zoo.addAnimal(bird);
        zoo.addAnimal(reptile);

        zoo.displayVisitorsMap();

    }

}
