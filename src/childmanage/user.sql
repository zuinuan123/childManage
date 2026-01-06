create table user
(
    uid    int auto_increment
        primary key,
    uname  varchar(255) not null,
    state  int          not null,
    course varchar(255) null
);

