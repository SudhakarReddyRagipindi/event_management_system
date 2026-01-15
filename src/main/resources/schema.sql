create table if not exists sponsor(
    ID int PRIMARY KEY AUTO_INCREMENT,
    NAME varchar(220),
    INDUSTRY varchar(220)
);


create table if not exists event(
    ID int PRIMARY KEY AUTO_INCREMENT,
    NAME varchar(220),
    DATE varchar(220)
);

create table if not exists event_sponsor(
    event_id int,
     sponsor_id int,
     PRIMARY KEY(event_id,sponsor_id),
     FOREIGN KEY(sponsor_id) REFERENCES sponsor(ID),
     FOREIGN KEY(event_id) REFERENCES event(ID)
 );