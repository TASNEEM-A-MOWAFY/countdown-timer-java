# Countdown Timer

A simple console-based countdown timer written in Java, built while learning the language.

## What it does

Asks the user for a number of seconds, then counts down once per
second, printing each number as it goes. When it reaches zero, it
prints "Happy New Year!!" and stops.

## What I learned

- Scheduling repeated tasks with `Timer` and `TimerTask`
- Using an anonymous inner class to define task behavior
- Basic countdown logic with a running counter

## How to run

```bash
javac Main.java
java Main
```

## Example

```
Enter # seconds of the countdown:3
3
2
1
0
Happy New Year!!
```
