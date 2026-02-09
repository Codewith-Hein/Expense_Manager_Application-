CREATE TABLE accounts (
    accointID int primary key,
    accountName varchar(50) not null ,
    accountNo varchar(50) not null ,
    balance int ,
    createdDateTime timestamp,
    updatedDateTime timestamp,
    deletedDateTime timestamp

)


CREATE TABLE income(
    id int primary key auto_increat
)