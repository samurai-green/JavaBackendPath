## Why you used ArrayList instead of array
    Arraylist is used instead of array because it provides dynamic sizing, 
    allowing for easy addition and removal of students and courses without needing to manage array size manually.

## Where you used static members and why
    Static properties were used in service to share the common in memory data store across all the instances of the serviceclass.
    static methods were used in the utility class to provide common functionality without needing to instantiate the class.
    static methods and properties were used in util/IdGenerator.java to make it a singleton utility class.

## Where you used inheritance and what you gained from it
    Inheritance was used in the model package where Student and Course classes inherit from a common BaseEntity class.
    This allows for code reuse and a common structure for entities, making it easier to manage shared
    Person properties like id and name and methods. It also facilitates polymorphism when handling different entity types.
