# City Route Finder 🗺️

A Java program that reads a map of cities and travel times from a text file and finds the **fastest route** between two cities.
One of my first Java projects (first year, Izmir University of Economics).

## ✨ Features

- Parses a custom **map file** (cities, routes with travel times, and a start → end query)
- Finds the **fastest path** with a recursive **backtracking search** that explores every possible path and keeps the best one
- **Input validation** with line-numbered error messages (wrong city count, unknown city, invalid route format...)
- Writes the result to `output.txt`

## 📄 Input format

```
5            ← number of cities
A B C D E    ← city names
6            ← number of routes
A B 30       ← from  to  time (minutes)
A C 10
B D 20
C D 50
C E 40
D E 10
A E          ← start city, end city
```

Output (`output.txt`):

```
Fastest Way: A -> C -> E
Total Time: 50 min
```

## 🗂 Project structure

| File | Responsibility |
|---|---|
| `Main.java` | Reads and validates the map file, writes the result |
| `CountryMap.java` | Stores cities and routes |
| `City.java`, `Route.java` | Data classes |
| `WayFinder.java` | Backtracking search for the fastest route |

## ▶️ Running it

Requires **Java 17+**. The program looks for the map file inside `src/`.

```bash
javac -d out src/*.java
java -cp out Main map1.txt
```

## 🔭 What I'd improve next

- Replace the brute-force search with **Dijkstra's algorithm** so it scales to big maps
- Use `BufferedReader` and collections (`ArrayList`, `HashMap`) instead of manual parsing and fixed arrays
