use HospitalDB;

create table surgeries (
    surgery_id int primary key,
    base_cost decimal(10,2)
);

insert into surgeries values
(101, 5000000.00),
(102, 8000000.00);

DELIMITER //
create procedure GET_SURGERY_FEE(
    in p_surgery_id int,
    out total_cost decimal(10,2)
)
Begin
    select base_cost into total_cost
    from surgeries
    where surgery_id = p_surgery_id;
end //

DELIMITER ;