# Adventure Barn 

 

Made by: 

81989 - Michal Jakubowski 

93183 - Bartosz Adamczyk 

## Introduction 

This is a simple farming game made for the third and final SDE assignment. You start by creating your own personalized barn, choosing from possible options. Next you decide on what types and how many animals you want to have in your barn. There is a day-night cycle, so watch out for the freezing nights. The animals will require regular feeding, so make sure they stay healthy and well. 

 

## Used design patterns
 

### Creational 


#### Prototype Pattern 

For this we’ve created a prototype animal class on which each animal is built. This cloning of a pre-built prototype allows us to get rid of repeated initialization code. 

#### Builder Pattern 

The construction of the barn in which the animals will be placed can be done by several different builder classes, depending on the building steps and components that you want to use. First, start up the device and configure your barn. The builder then constructs the barn based on your chosen steps. 

 

### Structural 


#### Decorator Pattern 

Adds a new behavior makeSound() to the animal. Using a decorator allows us to do this without making a new subclass. It can also be added and removed at runtime. 

#### Bridge Pattern 

The animal classes will differ by two classes, the animal itself and its type/gender. 

 

### Behavioral 


#### The State Pattern 

The device/monitor on which you build the barn has multiple states: on, off, building, error. You must turn on the device to start building the barn. Only one component of the barn (walls, roof, rooms) can be built at a time, attempting to build a second component will throw an error and stop both components from being built. 
