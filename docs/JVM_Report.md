# JVM Report

## Class Loader

The class loader loads `.class` bytecode into the JVM when the application starts or when a class is first referenced. Java uses delegation, so bootstrap classes are considered first, then platform/extension classes, then application classes. In MediTrack, classes such as `Main`, `PatientService`, and `Appointment` are loaded from the compiled `out` directory.

## Runtime Data Areas

## Heap

The heap stores objects created at runtime, such as `Patient`, `Doctor`, `Appointment`, and `Bill`. The garbage collector reclaims heap memory when objects are no longer reachable.

## Stack

Each thread has its own stack. Method calls, local variables, primitive values, and object references are stored in stack frames. For example, local variables inside `Main.run()` live on the stack while the actual service objects live on the heap.

## Method Area

The method area stores class-level metadata, static fields, method information, and constants. Static configuration in `Constants` and static counters in `IdGenerator` are examples of class-level data.

## PC Register

Each thread has a program counter register that tracks the current bytecode instruction being executed. This is important when multiple threads run concurrently, such as the reminder thread used by MediTrack.

## Execution Engine

The execution engine runs bytecode. It may interpret bytecode instruction by instruction or compile frequently executed code into native machine code using the JIT compiler.

## JIT Compiler vs Interpreter

The interpreter starts quickly and executes bytecode one instruction at a time. The JIT compiler improves performance by compiling hot code paths into native instructions after the JVM observes repeated execution. For a console app like MediTrack, startup uses interpretation heavily, while repeated menu operations and service calls may benefit from JIT optimization.

## Write Once, Run Anywhere

Java source code is compiled into platform-independent bytecode. Any machine with a compatible JVM can execute that bytecode. MediTrack can be compiled on Windows and run on Linux or macOS as long as the target system has a suitable JRE/JDK.
