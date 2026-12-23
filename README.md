# Assignment 2. Playlist

## 1. What the program does

This project is the core of a small music app with three classes: `Artist`, `Song` and `Playlist`.
An artist never changes after creation. A song belongs to one artist and counts its plays and likes.
A playlist keeps songs in a fixed order in an array, and the same song can be in several playlists at once.
Bad input never crashes the program: it is stored as an unknown value, such as "Unknown artist" or 0.

![Class diagram](docs/classes.png)

## 2. How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

TODO: your own words

**Why is the link between Playlist and Song an aggregation?**

TODO: your own words

**One bug I met and how I fixed it**

TODO: a real bug you met

## 4. AI use

Tool: Claude (Anthropic). It wrote the first version of all classes in `src/`, the tests, the class diagram
and the draft of parts 1 and 2 of this README.
TODO: add what you changed or wrote yourself.
