# Java Lab Programs (S12BLH31 Programming in Java)

Lab programs for all five units, one folder per exercise. The code follows the lab manual, with compile errors and bugs fixed so every program builds.

## How to run

You need a JDK, version 8 or later. Run each program from inside its own exercise folder:

```
javac *.java
java <ClassName>
```

For 3a (packages), run from `unit-3/3a-packages-interfaces`:

```
javac shapes/*.java Main.java
java Main
```

Programs that ask for input check it: a wrong value shows a message and, in most programs, asks again.

### Servlet and JSP (5c, 5d)

These run on [Apache Tomcat](https://tomcat.apache.org/). In the steps below, `<tomcat>` is the Tomcat installation folder.

**5c Servlet** (Tomcat 9; for Tomcat 10 or later, first change `javax.servlet` to `jakarta.servlet` in `HelloWorld.java`)

1. Compile: `javac -cp "<tomcat>/lib/servlet-api.jar" HelloWorld.java`
2. Copy `HelloWorld.class` to `<tomcat>/webapps/ROOT/WEB-INF/classes/` (create the folder if it is missing).
3. Add the entries from this exercise's `web.xml` inside `<web-app>` in `<tomcat>/webapps/ROOT/WEB-INF/web.xml`.
4. Restart Tomcat and open <http://localhost:8080/HelloWorld>.

**5d JSP** (any Tomcat version from 8.5)

1. Copy `showDateTime.jsp` to `<tomcat>/webapps/ROOT/`.
2. Open <http://localhost:8080/showDateTime.jsp>.

## Contents

| Unit | Exercise | Folder | Main class |
| --- | --- | --- | --- |
| I | 1.a1 Matrix addition | `unit-1/1a1-matrix-addition` | `MatrixAddition` |
| I | 1.a2 Matrix multiplication | `unit-1/1a2-matrix-multiplication` | `matrixmultiplication` |
| I | 1.a3 Matrix transpose | `unit-1/1a3-matrix-transpose` | `Transpose` |
| I | 1.b String operations | `unit-1/1b-string-operations` | `StringOperations` |
| I | 1.c Looping statements | `unit-1/1c-looping-statements` | `LoopExamples` |
| I | 1.d Conditional statements | `unit-1/1d-conditional-statements` | `StudentEvaluation` |
| II | 2.a1 Default constructor | `unit-2/2a1-default-constructor` | `Cabservice` |
| II | 2.a2 Parameterised constructor | `unit-2/2a2-parameterised-constructor` | `Employee_Sal` |
| II | 2.b1 Single inheritance | `unit-2/2b1-single-inheritance` | `SingleInheritanceDemo` |
| II | 2.b2 Multilevel inheritance | `unit-2/2b2-multilevel-inheritance` | `MultilevelInheritanceDemo` |
| II | 2.b3 Hierarchical inheritance | `unit-2/2b3-hierarchical-inheritance` | `HierarchicalInheritanceDemo` |
| II | 2.c1 Static polymorphism | `unit-2/2c1-static-polymorphism` | `Main` |
| II | 2.c2 Runtime polymorphism | `unit-2/2c2-runtime-polymorphism` | `Findareas` |
| II | 2.d Abstraction | `unit-2/2d-abstraction` | `Main1` |
| III | 3.a Packages and interfaces | `unit-3/3a-packages-interfaces` | `Main` |
| III | 3.b Multiple exceptions | `unit-3/3b-exception-handling` | `MultipleExceptionsExample` |
| III | 3.c Single vs multi-threading | `unit-3/3c-threads` | `SingleThreadDemo`, `MultiThreadDemo` |
| IV | 4a Write and read a file | `unit-4/4a-file-write` | `Writeonfile` |
| IV | 4b Copy a file | `unit-4/4b-file-copy` | `FileCopyAndDisplayExample` |
| IV | 4c Collections | `unit-4/4c-collections` | `CollectionsExample` |
| V | 5a AWT frame | `unit-5/5a-awt-frame` | `Testawt` |
| V | 5b AWT calculator | `unit-5/5b-awt-calculator` | `SimpleCalculator` |
| V | 5c Servlet Hello World | `unit-5/5c-servlet` | `HelloWorld` (Tomcat) |
| V | 5d JSP date and time | `unit-5/5d-jsp` | `showDateTime.jsp` (Tomcat) |

## Fixes from the manual

- 1.a3: transpose loops swapped so non-square matrices work.
- 2.b1: missing closing brace added.
- 3.a: `importshapes` typos fixed to `import shapes`.
- 3.b: `voidmain` and `intresult` typos fixed.
- 4a: curly quotes replaced with straight quotes; added reading the file back.
- 5a, 5b: window close button now works.
- 5b: Cancel works even when the boxes are empty.

## Other improvements

- 1.a1, 1.a2, 1.a3: sizes and elements are checked, large values do not overflow, and columns line up.
- 1.c: the sum is correct for large numbers (it overflowed from 65536 onwards).
- 1.d: marks outside 0-100 are rejected instead of being graded.
- 2.a1, 2.a2: each detail has its own prompt, and the bill and salary slip are lined up.
- 2.d: dividing by zero shows only the error, not `Result: NaN` as well.
- 3.c: both demos do the same work and print the time taken, so they can be compared.
- 4b: a failed copy no longer displays an old `destination.txt`, and UTF-8 text displays correctly.
- 5b: decimals work (7 / 2 = 3.5), errors say what is wrong, a Clear button is added, and the window can be resized.
- 5c, 5d: complete HTML pages that also fit small screens.
