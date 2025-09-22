//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Zoo myZoo = new Zoo("MyZoo", "Tunis", 20);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal crocodile = new Animal("Crocodylidae", "Kroko", 7, false);

        System.out.println("Zoo : " + myZoo.name + " - " + myZoo.city);
        System.out.println("Animaux créés : ");
        System.out.println(lion.name);
        System.out.println(elephant.name);
        System.out.println(crocodile.name);
        System.out.println("Zoo : " + myZoo.name + " - " + myZoo.city + " (" + myZoo.nbrCages + " cages)");
        System.out.println("Animal : " + lion.name + ", famille " + lion.family + ", âge " + lion.age);
        myZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(lion);
    }


    }
