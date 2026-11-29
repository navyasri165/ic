CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books (
    bookId INT PRIMARY KEY,
    bookName VARCHAR(100),
    author VARCHAR(100),
    availableCopies INT
);

CREATE TABLE members (
    memberId INT PRIMARY KEY,
    memberName VARCHAR(100),
    memberType VARCHAR(30)
);
CREATE TABLE issue_records (
    issueId INT PRIMARY KEY AUTO_INCREMENT,
    memberId INT,
    bookId INT,
    issueDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    returned BOOLEAN DEFAULT FALSE,

    FOREIGN KEY (memberId) REFERENCES members(memberId),
    FOREIGN KEY (bookId) REFERENCES books(bookId)
);