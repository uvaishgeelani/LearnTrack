# JVM Basics

## JDK, JRE and JVM

**JVM (Java Virtual Machine):** The JVM is the part that runs Java programs.
It takes the compiled code and executes it on my computer.

**JRE (Java Runtime Environment):** The JRE has the JVM plus the built-in Java
libraries. If I only want to run a Java program, the JRE is enough.

**JDK (Java Development Kit):** The JDK has the JRE plus tools for writing
Java code, like `javac` (the compiler). I need the JDK to build programs.

So the JDK contains the JRE, and the JRE contains the JVM.

## What is Bytecode?

When I run `javac` on my `.java` file, it creates a `.class` file. This file
is called bytecode. It is not made for any one computer. The JVM reads the
bytecode and runs it. In my project, I can see these `.class` files in the
`bin` folder.

## Write Once, Run Anywhere

This means I write my Java code once and it can run on any computer that has
a JVM, like Windows, Mac or Linux. I don't have to change the code for each
system.

It works because the bytecode is the same everywhere, and each system has its
own JVM that knows how to run it.