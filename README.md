# Student Grade Report

A Java console program that reads student names and marks from a text file,
calculates each student's percentage and letter grade, and writes a report to
a separate output file. Invalid records are reported and skipped so the
remaining valid students can still be processed.

Marks are entered out of 100. The grade scale is A (90-100), B (80-89.99),
C (70-79.99), D (60-69.99), and F (below 60).

## Input format

Put one student on each line in `students.txt`, with the name and marks
separated by a comma:

```text
Ava Patel,92
Noah Kim,78.5
Mia Garcia,61
```

Blank lines are ignored. Lines with a missing name, malformed marks, or marks
outside 0-100 are skipped with a warning.

## How to run

Install a JDK, then run these commands from the project directory:

```text
javac Task5Java.java
java Task5Java
```

By default, the program reads `students.txt` and creates
`student_report.txt`. You can provide different paths as arguments:

```text
java Task5Java input.txt report.txt
```

If the input file is missing or cannot be read, the program prints an error
instead of creating a report.
