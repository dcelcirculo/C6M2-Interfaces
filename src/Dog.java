// Class implementing the interface
public class Dog implements SoundEmitter {
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(this.name + " dice: ¡Guau guau!");
    }
}
