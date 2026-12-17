# 🧬 GENOMATRIX
### A Laboratory of Java Generics

![GENOMATRIX Animated Banner](https://capsule-render.vercel.app/api?type=waving&color=0:071D2B,35:126E75,70:42B883,100:B8EBD0&height=220&section=header&text=GENOMATRIX&fontSize=60&fontColor=FFFFFF&fontAlignY=38&desc=ONE%20TYPE%20PARAMETER%20%7C%20MULTIPLE%20POSSIBILITIES&descSize=15&descAlignY=60&animation=twinkling)

<p align="center">

![Java](https://img.shields.io/badge/JAVA-GENERICS-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Experiments](https://img.shields.io/badge/EXPERIMENTS-04-126E75?style=for-the-badge)
![Concept](https://img.shields.io/badge/CONCEPT-TYPE%20SAFETY-42B883?style=for-the-badge)

</p>

---

## 🔬 01. THE EXPERIMENT

Can one Java class work with different numeric types?

Can one method perform the same operation on different numeric arrays?

**GENOMATRIX** explores the power of Java Generics through four practical experiments.

The foundation of this project is:

```java
<T extends Number>
```

One generic type parameter. Four experiments. Reusable logic.

---

## 🧪 02. EXPERIMENT CHAMBERS

<details>
<summary><b>EXPERIMENT 01 — Sum Using Generic Class</b></summary>

Calculate the sum of N numbers using a generic class.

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

**Concept:** Generic class and bounded type parameter.

</details>

<details>
<summary><b>EXPERIMENT 02 — Sum Using Generic Method</b></summary>

Calculate the sum of N numbers using a generic method.

```java
public static <T extends Number> double calculateSum(T[] numbers) {
    double sum = 0;

    for (T value : numbers) {
        sum += value.doubleValue();
    }

    return sum;
}
```

**Concept:** Generic method and numeric conversion.

</details>

<details>
<summary><b>EXPERIMENT 03 — Maximum Using Generic Class</b></summary>

Find the largest element in an array using a generic class.

```java
T maximum = numbers[0];

for (int i = 1; i < numbers.length; i++) {
    if (numbers[i].doubleValue() > maximum.doubleValue()) {
        maximum = numbers[i];
    }
}
```

**Concept:** Generic class and maximum element identification.

</details>

<details>
<summary><b>EXPERIMENT 04 — Maximum Using Generic Method</b></summary>

Find the largest element using a generic method.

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

**Concept:** Generic method and numeric comparison.

</details>

---

## 🧬 03. THE PROCESSING ENGINE

```mermaid
flowchart TD
    A([START]) --> B[Input N Numbers]
    B --> C["T extends Number"]
    C --> D{Select Operation}
    D --> E[Calculate Sum]
    D --> F[Find Maximum]
    E --> G["Convert Using doubleValue()"]
    F --> G
    G --> H[Process Array Elements]
    H --> I([Display Result])

    style A fill:#126E75,color:#fff
    style C fill:#126E75,color:#fff
    style I fill:#42B883,color:#071D2B
```

## ⚙️ 04. CLASS VS METHOD

```mermaid
flowchart LR
    A[Java Generics] --> B[Generic Class]
    A --> C[Generic Method]

    B --> D[Type Parameter at Class Level]
    C --> E[Type Parameter at Method Level]

    D --> F[Object-Based Reusability]
    E --> G[Method-Based Reusability]
```

| Feature | Generic Class | Generic Method |
|---|---|---|
| Type parameter | Class declaration | Method declaration |
| Reusability | Through objects | Through method calls |
| Example | `GenericSum<T>` | `<T extends Number>` |
| Application | Sum and maximum | Sum and maximum |

---

## 🧮 05. NUMERIC CONVERSION

Why do we use `doubleValue()`?

Java does not allow arithmetic operators directly on generic type variables.

The `Number` class provides the `doubleValue()` method, allowing us to convert numeric values for calculations.

| Input Type | Conversion |
|---|---|
| Integer | `doubleValue()` |
| Float | `doubleValue()` |
| Double | `doubleValue()` |
| Long | `doubleValue()` |

For maximum operations, the comparison uses converted values, but the original generic element is retained and returned.

**No Comparable. No compareTo(). Only Number and doubleValue().**

---

## 📂 06. PROJECT STRUCTURE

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

## ▶️ 07. EXECUTION

Clone the repository:

```bash
git clone https://github.com/Hansikamanikandan/GENOMATRIX.git
```

Example: Sum using Generic Class

```bash
cd GENOMATRIX/01_Sum_Generic_Class
javac SumGenericClass.java
java SumGenericClass
```

Use the corresponding folder and class name for the other experiments.

---

## 🎯 08. LEARNING OUTCOMES

- Generic classes
- Generic methods
- Bounded type parameters
- Number class
- Numeric conversion
- Array processing
- Reusable Java code

---

## 👩‍💻 DEVELOPER

**Hansika B. M**

Computer Science and Engineering

[![GitHub](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github)](https://github.com/Hansikamanikandan)

---

<p align="center">

### 🧬 ONE GENERIC FOUNDATION. FOUR PRACTICAL EXPERIMENTS.

![Animated Footer](https://capsule-render.vercel.app/api?type=waving&color=0:071D2B,50:126E75,100:42B883&height=130&section=footer&animation=twinkling)

</p>
