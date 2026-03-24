use HospitalDB;
create table Vitals (
    id int primary key auto_increment,
    p_id int not null,
    temperature double,
    heart_rate int
);
insert into Vitals (p_id, temperature, heart_rate)VALUES 
(1, 36.5, 80);