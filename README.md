# Assignment 2. Playlist

## 1. What the program does

This is the core of a small music app with three classes: `Artist`, `Song` and `Playlist`.
An artist never changes, and a song counts its plays and likes.
A playlist keeps songs in a fixed order in an array, and one song can be in several playlists at once.
Bad input never crashes the program: a missing or impossible value is stored as unknown.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is needed.

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:


![Main output](docs/screenshots/main.png)

![Main output, part 2](docs/screenshots/main2.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

An Artist object can't change because all of its fields are final and it has no setters, so returning it directly is safe. An array is different—even though its length is fixed, outside code could still overwrite a cell, like replacing a song with null. So getSongs() returns a copy of the array to protect the real one inside the Playlist.

**Why is the link between `Playlist` and `Song` an aggregation?**

It's an aggregation because a Playlist holds Song objects, but it doesn't own them. A song can exist in more than one playlist—for example, "in the pool" is in both "Liked Songs" and "loop". If you delete one playlist, the song doesn't get deleted with it.

**One bug I met and how I fixed it**

My README pointed to main.png and tests.png, but the files weren't in docs/screenshots yet, so IntelliJ warned "Cannot resolve file". It wasn't a code bug, just missing image files. I fixed it by adding both screenshots into docs/screenshots so the links worked properly.

---


