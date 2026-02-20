package PaqueteDungeonGenerator;

import java.util.*;

interface Prototype {
 Prototype clone();
}

class Room implements Prototype, Cloneable {
 private List<String> doors;
 private List<String> enemies;
 private List<String> traps;
 private List<String> pickups;
 private List<String> chests;

 private Room(RoomBuilder builder) {
     this.doors = new ArrayList<>(builder.doors);
     this.enemies = new ArrayList<>(builder.enemies);
     this.traps = new ArrayList<>(builder.traps);
     this.pickups = new ArrayList<>(builder.pickups);
     this.chests = new ArrayList<>(builder.chests);
 }

 @Override
 public Room clone() {
     try {
         Room cloned = (Room) super.clone();
         cloned.doors = new ArrayList<>(this.doors);
         cloned.enemies = new ArrayList<>(this.enemies);
         cloned.traps = new ArrayList<>(this.traps);
         cloned.pickups = new ArrayList<>(this.pickups);
         cloned.chests = new ArrayList<>(this.chests);
         return cloned;
     } catch (CloneNotSupportedException e) {
         throw new RuntimeException("Clonación no soportada", e);
     }
 }

 public List<String> getDoors() { return new ArrayList<>(doors); }
 public List<String> getEnemies() { return new ArrayList<>(enemies); }
 public List<String> getTraps() { return new ArrayList<>(traps); }
 public List<String> getPickups() { return new ArrayList<>(pickups); }
 public List<String> getChests() { return new ArrayList<>(chests); }

 @Override
 public String toString() {
     return "Sala Isaac [Puertas=" + doors +
            ", Enemigos=" + enemies +
            ", Trampas=" + traps +
            ", Pickups=" + pickups +
            ", Chests=" + chests + "]";
 }

 public static class RoomBuilder {
     private final List<String> doors = new ArrayList<>();
     private final List<String> enemies = new ArrayList<>();
     private final List<String> traps = new ArrayList<>();
     private final List<String> pickups = new ArrayList<>();
     private final List<String> chests = new ArrayList<>();

     public RoomBuilder() {}

     public RoomBuilder fromPrototype(Room prototype) {
         this.doors.clear();
         this.doors.addAll(prototype.getDoors());
         return this;
     }

     public RoomBuilder setDoors(List<String> doors) {
         this.doors.clear();
         this.doors.addAll(doors);
         return this;
     }

     public RoomBuilder addEnemy(String enemy) {
         this.enemies.add(enemy);
         return this;
     }

     public RoomBuilder addTrap(String trap) {
         this.traps.add(trap);
         return this;
     }

     public RoomBuilder addPickup(String pickup) {
         this.pickups.add(pickup);
         return this;
     }

     public RoomBuilder addChest(String chest) {
         this.chests.add(chest);
         return this;
     }

     public Room build() {
         return new Room(this);
     }
 }
}

public class generator {
 public static void main(String[] args) {

     Room standardTemplate = new Room.RoomBuilder()
             .setDoors(Arrays.asList("LEFT", "RIGHT", "DOWN"))
             .build();

     System.out.println("TEMPLATE Base (Sala Normal): " + standardTemplate);

     Room clonedTemplate = standardTemplate.clone();
     System.out.println("Clon del Template: " + clonedTemplate);

     Room salaEnemigos = new Room.RoomBuilder()
             .fromPrototype(clonedTemplate)
             .addEnemy("Fly")
             .addEnemy("Fly")
             .addEnemy("Gaper")
             .addEnemy("Boil")
             .addTrap("Poop")
             .addPickup("Coin")
             .addPickup("Key")
             .addChest("Chest")
             .build();

     System.out.println("\nSala Generada 1 (Enemigos): " + salaEnemigos);

     Room salaTrampas = new Room.RoomBuilder()
             .fromPrototype(standardTemplate)
             .addEnemy("Clot")
             .addTrap("Spike")
             .addTrap("Fireplace")
             .addPickup("Bomb")
             .addPickup("Heart")
             .addChest("RedChest")
             .build();

     System.out.println("Sala Generada 2 (Trampas): " + salaTrampas);
 }
}