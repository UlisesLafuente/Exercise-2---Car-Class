Exercise 2 – Car Class
Objective

With this exercise you will learn the difference between the modifiers 
static and final applied to attributes and methods. You will see how these keywords 
behave and in which cases an attribute may or cannot be initialized to the constructor. 
You will also understand the difference between static and non-static methods, and how 
they are invoked correctly from the main().

You have to create a class that represents a Car with some particularities that will 
allow you to understand how memory and initialization work in Java.

Steps to follow
Make an explanatory commit for each point, following the Conventional Commits standard.

Create a class called Car with the following attributes:

        brand: must be static final
        model: must be static
        power: must be final

Reflect, check and document in your Readme:

        Which of these attributes can be initialized from the builder?
        Which one can never be changed?
        What affects all instances of the class?

Add two methods:

        A static method called brake()Show for console:
        "El vehicle està frenant"
        A non-static method called accelerate()Show for console:
        "El vehicle està accelerant"

Create a class Main with the method main() and:

        Call the method brake()without creating any object.
        Create an instance of Carand calls the method accelerate()from this instance.

It can help you better understand the behavior of staticuse System.out.println()to print values and check 
when they change and when not. You can try creating multiple cars and see if the changes in the modelaffect 
everyone, or just one. Document your discoveries.