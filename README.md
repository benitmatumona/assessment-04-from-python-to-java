# Assessment 004 - Java Data Structures

## Learning Outcomes Assessed
- Data Structures
- Collections Framework
- Data Manipulation
- Loops and Iteration
- String Formatting
- Unit Testing with JUnit 5

---

# Assessment Structure

The following assessment has two sections:

- Fundamentals Coding Assessment
- Long Questions
- answers.txt

You may complete them in any order.

---

# Your Goal

Read the instructions below for each coding question, then complete each method in:

`src/main/java/za/co/wethinkcode/DataStructuresAssessment.java`

while ensuring that:

- The code compiles successfully
- Each method behaves according to the instructions
- All unit tests pass successfully

Read the instructions below for each long-format question, then answer them inside:

`answers.txt`

while ensuring that:

- You DO NOT remove the comments
- You DO NOT change the format
- You answer under the correct question heading

---

# How To Run Your Tests

Run all tests:

```bash
mvn test
```

Run a specific test class:

```bash
mvn -Dtest=DataStructuresAssessmentTest test
```

Run a single test method:

```bash
mvn -Dtest=DataStructuresAssessmentTest#testPairCoordinates test
```

---

# Scoring & Weighting

| Component | Weight |
|------------|---------|
| Coding Section (JUnit tests) | 50% |
| Long-format Questions | 50% |

---

# Fundamentals Coding Assessment

This assessment consists of six Java methods.

Each method has a partially written implementation.

Your task is to:

- Fix the bugs
- Complete the missing logic
- Ensure all tests pass

---

# Project Structure

```text
java-data-structures-assessment/
├── pom.xml
├── README.md
├── answers.txt
├── src/
│   ├── main/
│   │   └── java/
│   │       └── za/
│   │           └── co/
│   │               └── wethinkcode/
│   │                   └── DataStructuresAssessment.java
│   │
│   └── test/
│       └── java/
│           └── za/
│               └── co/
│                   └── wethinkcode/
│                       └── DataStructuresAssessmentTest.java
```

---

# Question 1 - pairCoordinates(xVals, yVals)

The Cape Town Cycle Tour organisers in the City Bowl have two separate data streams coming from their GPS tracking system — one list of x positions and one list of y positions for each checkpoint along the route.

To plot the route on their mapping software, the tech team needs these two streams merged back into a single list of coordinate pairs.

Apply your logic to the pairCoordinates() method.

You will receive two lists of equal length and must return a list of coordinate pairs.

## Input

```java
List<Integer> xVals = List.of(12, 15, 18);
List<Integer> yVals = List.of(45, 48, 51);
```

## Output

```java
[(12,45), (15,48), (18,51)]
```

---

# Question 2 - countOccurrences(items)

A Johannesburg-based social media startup is analysing trending hashtags posted during the FIFA World Cup qualifier matches at FNB Stadium.

Their analytics team needs to know how many times each unique hashtag appeared.

Apply your logic to the countOccurrences() method.

Return a Map where:
- the key is the hashtag
- the value is the number of times it appeared

## Input

```java
List<String> items = List.of(
        "Bafana",
        "Soccer",
        "Bafana",
        "Goals",
        "Soccer",
        "Bafana"
);
```

## Output

```java
{
Bafana=3,
Soccer=2,
Goals=1
        }
```

---

# Question 3 - findCommonSkills(applicants)

A tech recruitment agency in Sandton CBD is hosting a career fair.

Each applicant submitted a list of skills.

The hiring managers want to know which skills every applicant has in common.

Apply your logic to the findCommonSkills() method.

Return a Set containing only the shared skills.

## Input

```java
{
        "Lerato" -> ["Python", "SQL", "Git", "Docker"],
        "Thabo"  -> ["Python", "SQL", "Java", "Git"],
        "Nandi"  -> ["Python", "SQL", "Git", "React"]
        }
```

## Output

```java
["Python", "SQL", "Git"]
```

---

# Question 4 - flattenSchedule(schedule)

A high school in Soweto exported timetable data in a nested format.

The system now needs one flat list of all subjects in order.

Apply your logic to the flattenSchedule() method.

## Input

```java
[
        ["Maths", "English"],
        ["Science", "History"],
        ["Art", "PE", "Coding"]
        ]
```

## Output

```java
[
        "Maths",
        "English",
        "Science",
        "History",
        "Art",
        "PE",
        "Coding"
        ]
```

---

# Question 5 - slidingWindowSum(numbers, windowSize)

Eskom engineers are analysing electricity consumption data.

They use a sliding window technique to calculate totals across consecutive hours.

Apply your logic to the slidingWindowSum() method.

## Input

```java
numbers = [2, 4, 6, 8, 10]
windowSize = 3
```

## Output

```java
[12, 18, 24]
```

Constraint:

```text
Output size = numbers.size() - windowSize + 1
```

---=

# Question 6 - groupByProvince(cities)

StatsSA is preparing a national infrastructure report.

Their dataset contains city records and provinces.

They need the cities grouped by province.

Apply your logic to the groupByProvince() method.

## Input

```java
[
        {"city":"Durban", "province":"KwaZulu-Natal"},
        {"city":"Pietermaritzburg", "province":"KwaZulu-Natal"},
        {"city":"Bloemfontein", "province":"Free State"}
        ]
```

## Output

```java
{
        "KwaZulu-Natal" -> ["Durban", "Pietermaritzburg"],
        "Free State" -> ["Bloemfontein"]
        }
```

---

# Long-Format Questions

Answer these inside answers.txt

---

## Question 1 — Lists vs Arrays vs Sets

Explain:
- The difference between ArrayList and arrays
- When you would choose one over the other
- Why Sets are useful

---

## Question 2 — HashMap vs HashSet

Explain:
- The difference between a HashMap and HashSet
- A practical use case for each
- Why duplicate handling matters

---

## Question 3 — Choosing The Correct Data Structure

A clinic waiting room system must process patients in the order they arrive.

Explain:
- Which Java data structure you would use
- Why it is appropriate
- Why the other common collections are less suitable