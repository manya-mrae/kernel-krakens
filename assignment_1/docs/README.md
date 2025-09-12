1. Class diagram
    Meaning:
        A Class Diagram is a blueprint of a program structure, it shows the classes, their attributes, the relations between them and methods.
        It is one of the most used UML diagram in software development. 

    Purpose:
        1. To model the static structure of a system.
        2. To visualize, describe and document different classes in a system and how they interact.
        3. To serve as a blueprint for coding(developers can understand what classes and methods are needed in the program).
        4. To help in database design by showing entities and their relationships.

    Contents:
        A class diagram typically includes:
            1. Classes – represented as boxes divided into three parts:
                1.1 Class name
                1.2 Attributes (fields/variables)
                1.3 Methods (functions/operations)

            2. Relationships between classes, such as: 
                2.1 Association (simple link)
                2.2 Inheritance/Generalization (one class inherits from another)
                2.3 Aggregation/Composition (whole–part relationships)
                2.4 Dependencies (one class uses another)

            3. Visibility modifiers (e.g., + public, - private, # protected).

    Example situation:
        Suppose we are designing a campus cafe system, Class diagram can show:
            1. Customer
                1.1 Attributes: name, phoneNumber
                1.2 Methods: placeOrder(), makePayment()
            2. Order
                2.1 Attributes: orderID, date, totalPrice
                2.2 Methods: calculateTotal(), printReceipt()
            3. MenuItem
                3.1 Attributes: itemName, price, description
                3.2 Methods: updatePrice(), getDetails()
            4. Category
                4.1 Attributes: categoryName (e.g., Coffee, Pastry, Sandwich)
                4.2 Methods: listItems()
            5. Payment
                5.1 Attributes: paymentID, amount, paymentMethod (Cash, Card, Swish, etc.)
                5.2 Methods: processPayment()
-----------------------
2. Object diagram:
    Meaning:
        An Object diagram in UML shows a snapshot of object (instance of a class) at a particular moment in time and how they are linked.
        While a class diagram shows the blueprint (classes, attributes, and methods),An object diagram shows actual examples of data (objects with values).

    Purpose:
         1. To illustrate real examples of how a system works.
         2. To test class diagrams by showing that they make sense with actual data.
         3. To explain real-world scenarios to stakeholders in a simple way.

    Contents:
         1. Objects (instances of classes) – written as objectName : ClassName.
         2. Attribute values of objects (instead of just attribute names).
         3. Links (associations) between specific objects.

    Example Situation:
        Imagine this situation:
            A customer named Alice places an order #101 on 12-Sep-2025.
            The order contains two menu items: Cappuccino and Croissant.
            The order belongs to Category: Coffee and Category: Pastry.
            Payment is made by Swish.
-----------------------
3. Sequence diagram:
    Meaning:
        A sequence diagram is a UML diagram that shows how objects interact over time by exchanging messages.
        It focuses on the order of interactions (the "sequence") between different parts of a system.
        It represents the dynamic behavior of the system, unlike class/object diagrams which show structure.

    Purpose:
        1. To visualize the flow of logic in a use case.
        2. To help developers understand how objects collaborate to complete a process.
        3. To identify responsibilities of each class and confirm system design. 
    
    Contents:
        1. Actors/Objects (shown as rectangles at the top).
        2. Lifelines (vertical dashed lines representing the existence of an object over time).
        3. Messages (horizontal arrows showing calls, signals, or data passed).
        4. Activation bars (thin rectangles showing when an object is active/performing an action).

    Example Situation:
        Alice orders a Cappuccino at the café.
        The system creates an order, adds the item, calculates the total, and processes the payment.
------------------------
4. Use case diagram:
    Meaning:
        A use case diagram is a UML diagram that shows the functional requirements of a system from the perspective of users (actors).
        It answers: “Who uses the system and what can they do with it?”
        It focuses on interactions between actors and the system rather than internal details.

    Purpose:
        1. To capture the high-level functionality of a system.
        2. To clarify system scope (what is inside vs. outside).
        3. To communicate requirements between developers, stakeholders, and users.

    Contents:
        1. Actors – people or external systems interacting with the system (e.g., Customer, Cashier, Payment Gateway).
        2. System boundary – the rectangle that represents the system being modeled.
        3. Use cases – oval shapes inside the system boundary that describe actions or goals (e.g., Place Order, Make Payment).
        4. Relationships: Association (actor ↔ use case) - Include (a use case always uses another) - Extend (an optional or conditional use case)

    Example Situation:
        Actors:
            Customer
            Barista
            Payment System (external actor, e.g., Swish, Card terminal)

        Use Cases:
            Browse Menu
            Place Order
            Make Payment
            Prepare Order
            Serve Order

        Relationships:
            Customer → Browse Menu, Place Order, Make Payment
            Payment System ↔ Make Payment
            Barista → Prepare Order, Serve Order
            Place Order includes Make Payment
-------------------------
5. Activity diagram
    Meaning:
        An Activity diagram is a UML diagram that represents the workflow or a process flow of a system. It shows sequences of activities and decisions/branches in the process. It is like a flowchart but specially used for modeling system behavior.

    Purpose:
        1. To describe how a process works step by step.
        2. To visualize business workflows or use case flows.
        3. To identify parallel activities and decision points.
        4. To help developers and stakeholders understand process logic clearly.

    Contents:
        1. Start node(Solid black circle)
        2. Activities(Rounded rectangles for steps)
        3. Decisions/Branches (Diamond shapes)
        4. Arrows(Showing flow)
        5. End node(Black circle inside a ring) 
        6. Swimlanes(Optional)→ To show responsibility of different actors 

    Example situation:
        1. Customer enters café system.
        2. Browses menu → Places order.
        3. System calculates total.
        4. Customer makes payment (if successful → order confirmed, else → retry).
        5. Barista prepares and serves the order.
        6. Process ends.









