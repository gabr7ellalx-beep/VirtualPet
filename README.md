# Little Days - Virtual Pet Game

Console virtual pet game in Java for 6G4Z0044 Introduction to Programming (2CWK50).
Name: Gabriella Victoria Peprah   Student ID: 26149173

Github link: https://github.com/gabr7ellalx-beep/VirtualPet.git
Test plan: Little Days Test Plan.xlsx (in the project folder)

## How to run it
I ran it in VS Code with the Java extension: open the main project folder (the one containing the app, model and view folders) and run app/PetGame.java with the Run button.

From the command line (needs a JDK, I tested this with JDK 21), open a terminal in the main project folder and run:

- javac -d out -sourcepath . app/PetGame.java test/PetTest.java
- java -cp out app.PetGame

## How to use it
- Enter your name, then choose how to name your pet: 1) type one, 2) random name (YES to keep it, NO for another), 3) pick a category, then a name
- Main menu: 1) Dress up, 2) Feed, 3) Memory game, 4) Quit
- Menus take numbers. Anything else shows an error and asks again - it shouldn't crash
- Option 3 (memory game) isn't built. It shows a "coming soon" message on purpose

## Levelling up
- Dress up gives 20 XP and Feed gives 15 XP
- The pet starts at level 1 with 0 XP - the bar above the menu has 10 slots and each # is worth 10 XP
- At 100 XP the pet levels up and the XP goes back down by 100 and any extra XP carries over (e.g 101 XP = level 2 with 1 XP)
- You get a "Level up!" message when you do level up

## Display note
- The boxes use plain characters (+ - |)
- If the terminal window is very narrow they may wrap and look off, but nothing is wrong with the game

## Running the tests
- In VS Code, run test/PetTest.java with the Run button
- From the command line, after the javac line above: java -cp out test.PetTest

Prints PASS or FAIL for each check and a total (16 passed, 0 failed on my last run). The tests cover the Pet class. I tested the menus by playing the game. The test plan is in Little Days Test Plan.xlsx