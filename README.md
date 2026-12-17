# 🧬 GENOMATRIX
### A Laboratory of Java Generics

![GENOMATRIX Banner](https://capsule-render.vercel.app/api?type=soft&color=0:071D2B,35:126E75,70:42B883,100:B8EBD0&height=230&section=header&text=GENOMATRIX&fontSize= sixty&fontColor=FFFFFF&animation=fadeIn&desc=One%20Type%20Parameter.%20Multiple%20Possibilities.&descSize=16&descAlignY=68)

![Java](https://img.shields.io/badge/Java-Generics-orange?style=flat-square&logo=openjdk)
![Type Safety](https://img.shields.io/badge/Type-Safety-42B883?style=flat-square)
![Programs](https://img.shields.io/badge/Experiments-04-126E75?style=flat-square)
![Status](https://img.shields.io/badge/Status-Completed-2EA44F?style=flat-square)

---

## 🔬 THE EXPERIMENT

What if one class could work with different numeric types?

What if the same method could process different kinds of number arrays without rewriting the logic?

**GENOMATRIX** explores Java Generics through four practical experiments involving array summation and maximum element identification.

The central idea:

```java
<T extends Number>
```

One bounded type parameter. Different numeric types. Reusable logic.

---

## 🧪 LABORATORY EXPERIMENTS

| Experiment | Implementation | Operation |
|---|---|---|
| 01 | Generic Class | Sum of N numbers |
| 02 | Generic Method | Sum of N numbers |
| 03 | Generic Class | Maximum of N numbers |
| 04 | Generic Method | Maximum of N numbers |

### EXPERIMENT 01 — SUM THROUGH A GENERIC CLASS

A generic class receives an array of numeric values and calculates their sum.

**Core logic:**

```java
class GenericSum<T extends Number> {
    private T[] numbers;

    double calculateSum() {
        double sum = 0;

        for (T value : numbers) {
            sum += value.doubleValue();
        }

        return sum;
    }
}
```

### EXPERIMENT 02 — SUM THROUGH A GENERIC METHOD

A generic method accepts an array and calculates its sum without requiring a separate generic class.

**Core logic:**

```java
public static <T extends Number> double calculateSum(T[] numbers) {
    double sum = 0;

    for (T value : numbers) {
        sum += value.doubleValue();
    }

    return sum;
}
```

### EXPERIMENT 03 — MAXIMUM THROUGH A GENERIC CLASS

A generic class identifies the largest element by converting values to double for comparison.

**Core logic:**

```java
T maximum = numbers[0];

for (int i = 1; i < numbers.length; i++) {
    if (numbers[i].doubleValue() > maximum.doubleValue()) {
        maximum = numbers[i];
    }
}
```

### EXPERIMENT 04 — MAXIMUM THROUGH A GENERIC METHOD

The same maximum-finding logic is implemented as a reusable generic method.

**Core logic:**

```java
public static <T extends Number> T findMaximum(T[] numbers) {
    T maximum = numbers[0];

    for (int i = 1; i < numbers.length; i++) {
        if (numbers[i].doubleValue() > maximum.doubleValue()) {
            maximum = numbers[i];
        }
    }

    return maximum;
}
```

---

## 🧬 HOW THE LOGIC FLOWS

### The GENOMATRIX processing pipeline

```mermaid
flowchart TD
    A([Numeric Array]) --> B[Generic Type T extends Number]
    B --> C{Choose Operation}
    C --> D[Calculate Sum]
    C --> E[Find Maximum]
    D --> F[Convert Using doubleValue]
    E --> F
    F --> G[Process Numeric Values]
    G --> H([Display Result])

    style A fill:#126E75,color:#fff
    style H fill:#42B883,color:#071D2B
```

### Generic Class vs Generic Method

```mermaid
flowchart LR
    A[Generic Programming] --> B[Generic Class]
    A --> C[Generic Method]
    B --> D[Type Parameter at Class Level]
    C --> E[Type Parameter at Method Level]
    D --> F[Reusable Object]
    E --> G[Reusable Method]
```

---

## 📂 PROJECT STRUCTURE

```text
GENOMATRIX/
│
├── 01_Sum_Generic_Class/
│   └── SumGenericClass.java
│
├── 02_Sum_Generic_Method/
│   └── SumGenericMethod.java
│
├── 03_Maximum_Generic_Class/
│   └── MaximumGenericClass.java
│
├── 04_Maximum_Generic_Method/
│   └── MaximumGenericMethod.java
│
└── README.md
```

---

## ⚙️ THE SCIENCE BEHIND IT

| Java Feature | Purpose |
|---|---|
| `T` | Represents a generic type |
| `extends Number` | Restricts T to numeric wrapper types |
| `doubleValue()` | Converts a numeric value into double |
| Generic Class | Reuses logic through an object |
| Generic Method | Reuses logic through a method |
| Array | Stores N numeric elements |

**Why use `doubleValue()`?**

Java does not allow arithmetic operators directly on generic type variables. Since `Number` provides `doubleValue()`, we can convert values for addition and comparison.

The maximum programs retain the original generic element rather than returning the converted double.

---

## ▶️ RUN THE EXPERIMENTS

Clone the repository:

```bash
git clone https://github.com/Hansikamanikandan/GENOMATRIX.git
```

Example — Sum using Generic Class:

```bash
cd GENOMATRIX/01_Sum_Generic_Class
javac SumGenericClass.java
java SumGenericClass
```

Repeat with the respective folder and public class name for the other experiments.

---

## 🌱 WHAT THIS PROJECT TEACHES

- Understanding Java Generic Classes.
- Understanding Java Generic Methods.
- Using bounded type parameters.
- Working with numeric wrapper classes.
- Processing arrays using reusable logic.
- Comparing numeric values using `doubleValue()`.

---

## 👩‍💻 AUTHOR

**Hansika B. M**

Computer Science and Engineering

[GitHub Profile](https://github.com/Hansikamanikandan)

---

<p align="center">

### 🧬 SAME LOGIC. DIFFERENT NUMERIC TYPES. REUSABLE CODE.

![Footer](https://capsule-render.vercel.app/api?type=wave&color=0:071D2B,50:126E75,100:42B883&height=120&section=footer&animation=twinkling)

</p>
