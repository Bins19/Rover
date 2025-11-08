# Rover Project

A simple Java project simulating the movement of rovers on a rectangular plateau on planet Mars.  
Each rover receives a sequence of instructions and moves accordingly while staying within the plateau boundaries.

---

## Features

- Parse input defining the plateau and rover data
- Execute rover movements
- Prevent rovers from leaving the plateau
- Output the final position and direction of each rover

---

## Usage

Build the project:

```
mvn clean package
java -jar target/rover.jar src/main/resources/input.txt
```

---

## Example
Input file :
```
5 5
1 2 N
LMLMLMLMM
3 3 E
MMRMMRMRRM
```

Output :
```
1 3 N
5 1 E
```
