// Another class implementing the same interface (not related by inheritance to Dog)
public class CarAlarm implements SoundEmitter {
    @Override
    public void makeSound() {
        System.out.println("La alarma del coche suena: ¡Bip bip bip!");
    }
}