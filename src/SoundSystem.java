// Class that holds an array of interface references
public class SoundSystem {
    private SoundEmitter[] emitters; // SoundSystem HAS SoundEmitters (Aggregation or Composition)

    public SoundSystem(int maxEmitters) {
        this.emitters = new SoundEmitter[maxEmitters];
        System.out.println("Sistema de sonido creado con espacio para " + maxEmitters + " emisores.");
    }

    // Method to add an emitter (accepts any object implementing SoundEmitter)
    public void addEmitter(int index, SoundEmitter emitter) {
        if (index >= 0 && index < this.emitters.length) {
            this.emitters[index] = emitter;
            System.out.println("Emisor de sonido agregado en posición " + index);
        } else {
            System.out.println("Índice inválido para agregar emisor.");
        }
    }

    public void activateAll() {
        System.out.println("Activando todos los emisores de sonido:");
        // Iterate and call makeSound() polymorphically
        for (int i = 0; i < this.emitters.length; i++) {
            if (this.emitters[i] != null) {
                // The correct makeSound() method is called based on the actual object type
                // (Dog, CarAlarm, etc.)
                this.emitters[i].makeSound();
            }
        }
    }
}