create database employee_app;

use employee_app;

create table employee(
                         id bigint primary key auto_increment,
                         first_name varchar(30),
                         last_name varchar(30),
                         position enum('INTERN', 'JUNIOR_DEV', 'MID_DEV', 'SENIOR_DEV', 'LEAD_DEV'),
                         salary double,
                         is_fired boolean
)

select * from employee;


truncate employee;