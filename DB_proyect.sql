CREATE DATABASE LetsTalk;

--TABLES
CREATE TABLE Users(
Username VARCHAR(100) PRIMARY KEY,
Email VARCHAR(100) NOT NULL UNIQUE,
Password VARCHAR(100) NOT NULL UNIQUE,
CONSTRAINT longPassword CHECK (LEN(Password) >= 8)
);

CREATE TABLE Song(
SongID INT PRIMARY KEY,
Singer VARCHAR(100) NOT NULL,
Album VARCHAR(100) NOT NULL,
NameSong VARCHAR(100) NOT NULL,
Duration INT NOT NULL
);

CREATE TABLE ComentOfSong(
NameUser VARCHAR(100) NOT NULL,
Coment VARCHAR(500) NOT NULL,
NameSong INT NOT NULL,
FOREIGN KEY (NameUser) REFERENCES Users(Username),
FOREIGN KEY (NameSong) REFERENCES Song(SongID)
);

--INSERT SONGS
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(1, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Stupid song', 210);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(2, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Drop dead', 225);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(3, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Honeybee', 223);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(4, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Maggots for brains', 240);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(5, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'u + me = <3', 247);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(6, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'My way', 181);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(7, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Purple', 240);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(8, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'The cure', 297);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(9, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Begged', 218);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(10, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'What is wrong with me', 225);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(11, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Less', 194);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(12, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Expectations', 222);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(13, 'Olivia Rodrigo', 'You seem pretty sad for a girl so in love', 'Cigarette smoke', 341);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(14, 'Olivia Rodrigo', 'GUTS', 'get him back', 212);
INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) 
VALUES(15, 'Taylor Swift', 'Lover', 'Lover', 222);

--INSERT USER
INSERT INTO Users(Username, Email, Password) VALUES('lolag14', 'lgm@gmail.com', 12345678);
INSERT INTO Users(Username, Email, Password) VALUES('pablofm', 'pfm@gmail.com', 56781234);
INSERT INTO Users(Username, Email, Password) VALUES('manuelCT56', 'manuelCon@gmail.com', 34125678);

--INSERT COMENTS
INSERT INTO ComentOfSong(NameUser, Coment, NameSong) VALUES('lolag14', 'BEST SONG EVER, it represents the exact state that I am right now in my life', 13);
INSERT INTO ComentOfSong(NameUser, Coment, NameSong) VALUES('pablofm', 'I just wanted to say that Olivia Rodrigo did it again, AMAZING SONG! Please give here song of the year for this one', 14);
INSERT INTO ComentOfSong(NameUser, Coment, NameSong) VALUES('manuelCT56', 'Compare to all her discographic this song is very bad, and I am a profesionar song producer', 15);