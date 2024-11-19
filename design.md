# Stuff Lending System-Design
This document describes the design according to the requirements presented in assignment 2.

**Performed by**: Mattias Ubbesen (mu222cu), Alex Lindström (al223gv), Alex Söderberg (as228gc)

## Architectural Overview
The application uses the model-view-controller (MVC) architectural pattern. The view is passive and gets called from the controller. The view may only read information from the model, not directly change it.

![class diagram architecture](img/package_diagram.jpg)

## Detailed Design

These are out implementations of the class diagram, sequence diagram, and object diagram. We have provided detail to such level that it is easy to understand the design of the application, without cluttering the diagrams with unnecessary information.

### Class Diagram
Our implementation of the class diagram is as follows.

![class diagram](img/class-diagram.png)

### Sequence Diagram
Our implementation of the sequence diagram is as follows.

![sequence diagram](img/sequence-diagram.png)

### Object Diagram

Our implementation of the object diagram is as follows.

![object diagram](img/object-diagram.png)