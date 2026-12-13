# Railway network support system

A textual railway-network manager written in Java, built on hand-written data
structures rather than the standard collections API. Lines, stations, trains
and timetables are kept in AVL trees, separate-chaining hash tables and doubly
linked lists, so every lookup and ordered traversal is under explicit control.

Each command is read from standard input; each result is printed in the format
required by the assignment.

## Commands

| Command | Meaning |
| --- | --- |
| `IL <line>` | Insert a line, followed by its stations (one per line, empty line ends the list) |
| `RL <line>` | Remove a line |
| `IH <line>` | Insert a timetable: train number, then `station HH:MM` stops |
| `RH <line>` | Remove a timetable, identified by departure station and time |
| `CH <line>` | List the trains of a line departing from a terminal station |
| `MH <line>` | Best train from a station to another arriving no later than a given time |
| `CL <line>` | List the stations of a line |
| `CE <station>` | List the lines that serve a station |
| `LC <station>` | List the trains that stop at a station |
| `TA` | Terminate |

## Design

| Component | Representation | Why |
| --- | --- | --- |
| `RailwayNetwork` | Two separate-chaining hash tables: lines by name, stations by name | Expected `O(1)` lookup regardless of network size |
| `Line` | Doubly linked list of stations; two AVL trees of trains, one per direction | Station order is preserved; timetables stay sorted by departure time |
| `Station` | AVL tree of stops, plus a hash table from line name to that line's stops | Fast per-station queries in both directions |
| `Train` | Doubly linked list of `(station, time)` stops | Insertion order is the route order |
| `Time` | Hours and minutes with a total-order comparison | Timetables sort naturally in the AVL trees |

The best-train query walks the departure-time-ordered tree of the relevant
direction and keeps the train that reaches the destination latest while still
arriving before the requested time. Because the iterator is ordered, the search
stops as soon as a departure time passes the deadline.

## Complexity

| Operation | Cost |
| --- | --- |
| Find/insert/remove a line or station | `O(1)` expected (hash table) |
| Insert/remove a timetable | `O(s log t)` for `s` stops and `t` trains on the line |
| List trains of a line | `O(t)` |
| Best train | `O(t · s)` worst case, with early exit on departure time |
| List a station's lines or trains | `O(1)` expected lookup, then `O(k)` traversal |

## Build and run

```bash
mvn -q compile
java -cp target/classes Main
```

The program keeps its state in `stored_network.dat` in the working directory
and reloads it on the next start.

## Tests

```bash
mvn test
```

`Test/` holds fifteen input/output scenarios from the course. They are
deliberately stateful: later scenarios operate on the network built by earlier
ones, and the harness runs them in numeric order against the persisted
`stored_network.dat`. `Tests.deleteFile` runs first and clears any previous
state.

## Layout

```
src/Main.java          command interpreter
src/railway/           domain model: network, line, station, train, stop, time
src/dataStructures/    AVL tree, binary search tree, hash table, lists, stacks, queues
test/Tests.java        JUnit 4 driver for the scenario files
Test/                  fifteen input/output scenarios
```

## Coursework

Developed for *Algoritmos e Estruturas de Dados* (AED), NOVA FCT, 2024/25, by
Sara Martins (68283) and Márcio Paiva (68232).
