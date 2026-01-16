# Design Patterns Report
### For this part we used those patterns:
Creational: Factory Method
Structural: Adapter
Behavioral: Strategy

# Factory Method Pattern (Creational)
### UML Diagram
![Factory Method](../diagrams/Factory_pattern.png)


### How the Pattern Works:
The factory pattern is a way to create objects without using "new" directly in many places.
Instead of calling a constructor, we use a factory method that decides and returns the correct type of object.

### Problem It Solves

The factory pattern solves the problem of creating objects in many different places.
It lets us make objects in one place (the factory), so the code is easier to change and doesn’t depend on specific classes.

### Code snippet
```
interface Drink { 
    void prepare(); 
}

class Latte implements Drink { 
    public void prepare() { System.out.println("Latte ready"); } 
}

class BlackCoffee implements Drink { 
    public void prepare() { System.out.println("Black Coffee ready"); } 
}

class DrinkFactory {
    static Drink create(String type) {
        return switch (type) {
            case "latte" -> new Latte();
            case "black" -> new BlackCoffee();
            default -> null;
        };
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        Drink drink = DrinkFactory.create("latte");
        drink.prepare();
    }
}
```

### Real-World Example
A real world example could be a coffee machine.
When we choose the drink type, we can just press a button, and the machine (factory) creates the correct drink (example - chocolate, latte, black) without us needing to do it manually.

### Appropriate Use Cases
1. When object creation logic is complex or repeated in many places.
2. When we want to isolate code that depends on concrete classes.

### Inappropriate Use Cases
1. When object creation is simple.
2. When we don’t expect new subclasses.

# Adapter Method Pattern (Behavioral)
### UML Diagram
![Adapter Pattern](../diagrams/adapter_pattern.png)

### How the Pattern Works:
The Adapter pattern helps objects with different (or incompatible) interfaces to work together.
It acts like a bridge, converting one object’s interface into the one the client expects.

### Code snippet
```
interface MediaPlayer { 
    void play(String file); 
}

class Mp4Player { 
    void playMp4(String f) { System.out.println("Playing " + f); } 
}

class MediaAdapter implements MediaPlayer {
    private final Mp4Player player = new Mp4Player();
    
    public void play(String file) { 
        player.playMp4(file); 
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        MediaPlayer mp = new MediaAdapter();
        mp.play("video.mp4");
    }
}
```

### Problem It Solves
Sometimes we have a class that does what we need but its interface doesn’t match what your program expects. Instead of rewriting or changing the class, we can create an adapter.

### Real-World Example
An example here could be a charging plug.
If laptop charger uses a European plug, but the wall socket is for example UK type, we don’t replace the laptop or the socket, but instead we can use an adapter that fits both sides.

### Appropriate Use Cases
1. When you want to use existing classes but their interfaces are incompatible.
2. When integrating old (legacy) code with new systems.

### Inappropriate Use Cases
1. When you can modify the source code directly - no need for an adapter.
2. When too many adapters make the design confusing and hard to maintain.

# Adapter Method Pattern (Behavioral)
### UML Diagram
![Strategy Pattern](../diagrams/strategy_pattern.png)

### How the Pattern Works:
The Strategy pattern lets an object change its behavior by using different strategies.
It makes it easy to swap how something works without changing the main code.

### Code snippet
```
interface Payment { 
    void pay(); 
}

class Swish implements Payment { 
    public void pay() { System.out.println("Paid with Swish"); } 
}

class Revolut implements Payment { 
    public void pay() { System.out.println("Paid with Revolut"); } 
}

class PaymentContext {
    private Payment method;
    
    void setMethod(Payment m) { method = m; }
    
    void execute() { method.pay(); }
}

public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext c = new PaymentContext();
        c.setMethod(new Swish());
        c.execute();
    }
}
```
### Problem It Solves
When we have several ways to perform an action (like different sorting or payment methods), and we want to switch between them without modifying the main class.

### Real-World Example
A payment system in an online store can support multiple payment methods - Credit Card, PayPal, or Swish.
The customer chooses the strategy, and the system answers to that accordingly.

### Appropriate Use Cases
1. When we have multiple algorithms for a specific task and want to switch easily.
2. When using too many if-else or switch statements to choose behavior.

### Inappropriate Use Cases
1. When you only have one fixed algorithm.
2. When the strategy interface adds unnecessary complexity for simple cases.














