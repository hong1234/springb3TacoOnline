
-- delete from taco_ingredient;
-- delete from ingredient;
-- delete from taco;
-- delete from order; 

-- insert into cart (uuid, placed_at) 
-- values ('510a0d7e-8e83-4193-b483-e27e09ddc34d', '2026-02-04 20:00:44'); 

-- insert into orders (delivery_name, delivery_street, delivery_city, cc_number, placed_at) 
-- values ('Hong Le', 'Green Str.5', '81737 Munich', 'RAA556677', '2026-02-04 20:00:44');
-- insert into orders (delivery_name, delivery_street, delivery_city, cc_number, placed_at) 
-- values ('Muster Man', 'Hansa Str.5', '80636 Munich', 'RA556677', '2026-01-30 10:00:56');

insert into ingredient (mark, name, ingredient_type) values ('FLTO', 'Flour Tortilla', 'WRAP');
insert into ingredient (mark, name, ingredient_type) values ('COTO', 'Corn Tortilla', 'WRAP');
insert into ingredient (mark, name, ingredient_type) values ('GRBF', 'Ground Beef', 'PROTEIN');
insert into ingredient (mark, name, ingredient_type) values ('CARN', 'Carnitas', 'PROTEIN');
insert into ingredient (mark, name, ingredient_type) values ('TMTO', 'Diced Tomatoes', 'VEGGIES');
insert into ingredient (mark, name, ingredient_type) values ('LETC', 'Lettuce', 'VEGGIES');
insert into ingredient (mark, name, ingredient_type) values ('CHED', 'Cheddar', 'CHEESE');
insert into ingredient (mark, name, ingredient_type) values ('JACK', 'Monterrey Jack', 'CHEESE');
insert into ingredient (mark, name, ingredient_type) values ('SLSA', 'Salsa', 'SAUCE');
insert into ingredient (mark, name, ingredient_type) values ('SRCR', 'Sour Cream', 'SAUCE'); 

-- insert into taco (id, name, created_at) values (1, 'My Taco', '2025-12-31 10:00:56');

-- insert into taco_ingredient (taco_id, ingredient_id) values (1, 1); 
-- insert into taco_ingredient (taco_id, ingredient_id) values (1, 2);
-- insert into taco_ingredient (taco_id, ingredient_id) values (1, 3);
