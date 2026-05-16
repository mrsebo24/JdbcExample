DROP TABLE IF EXISTS employee;

create table employee(
     id bigint primary key auto_increment,
     first_name varchar(30),
     last_name varchar(30),
     position enum('INTERN', 'JUNIOR_DEV', 'MID_DEV', 'SENIOR_DEV', 'LEAD_DEV'),
     salary double,
     is_fired boolean
);

INSERT INTO employee(first_name, last_name, position, salary, is_fired) values ('seba', 'w', 'INTERN', 4000.0, 0);