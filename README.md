# Petri Lab: Grow Your First Colony

## 1. What the program does
The program simulates microbes in a Petri dish. A Microbe can eat, burn energy, divide and die.
A PetriDish holds microbes in an array and moves time forward one tick at a time.
All fields are private and every rule protects the data, so invalid values never get into an object.
Main shows a simulation with divisions and deaths, and PetriTests checks the rules.

## 2. How to compile and run
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests

## 3. Screenshots
![Main output 1](docs/screenshots/main1.png)
![Main output 2](docs/screenshots/main2.png)
![Main output 3](docs/screenshots/main3.png)
![Tests](docs/screenshots/tests.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**
## 4. Questions
**Why is there no setter for species, energy and generation?**
So that nobody can break these fields from outside the class.
The species never changes. The energy changes only by the rules in eat(), live() and divide().
The generation is set only when a microbe is born. A setter would let anyone put, for example, energy 9999.

**Why does tick() save `before`?**
Daughters are added to the end of the array during the tick, so count grows.
I save `before` so that the loops go only over the microbes that were there at the start of the tick.
New daughters start to live and divide only from the next tick.

**One bug I met and how I fixed it:**
I left the ___ blanks in my code without filling them, so the code had red errors and did not compile.
I replaced them with the right numbers and true/false, and the errors were gone.

**Why does tick() save `before`?**
...

**One bug I met and how I fixed it:**
...

## 5. AI use
Tool: Claude.
What for: to explain the assignment step by step and to give code templates with blanks, which I filled in and checked.
Parts touched: Microbe, PetriDish, Main, PetriTests, the class diagram (PlantUML text) and this README template.