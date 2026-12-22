# Assignment 2. Playlist

## 1. What the program does (3 to 5 sentences) and the diagram.
This program is the core of a music app. It has artists, songs and playlists. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in order, and one song can be in several playlists. Wrong input doesn't crash the program.

![Class diagram](docs/screenshots/diagram.png)


## 2. How to compile and run; screenshots of the Main output and of all tests passing.
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main](docs/screenshots/main.png)

Tests:

![Tests](docs/screenshots/test1.png)


## 3. Questions
**Why may getArtist() return the object itself, while getSongs() must return a new array?**
Artist can't be changed, it has no setters. An array can be changed, so I return a copy to protect the playlist.


**Why is the link between Playlist and Song an aggregation?**
A song lives without the playlist. I removed "Egor" from p2, but it stayed in p1.

**One bug I met and how I fixed it.**

I forgot (double) in likeRate(), and it always returned 0.0 or 1.0.

I wrote i <= count in a loop, and the program crashed

I forgot count++ in add(), so every new song replaced the last one.

## 4. AI use
I used Claude to understand the topic and find bugs in my code. 
