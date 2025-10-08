create table if not exists restaurant(id int primary key auto_increment,
                                        name varchar(250),
                                        address varchar(250),
                                        cuisineType varchar(250),
                                        rating int);
create table if not exists chef(id int primary key auto_increment,
                                firstName varchar(250),
                                lastName varchar(250),
                                expertise varchar(200),
                                experienceYears int,
                                restaurantId int,
                                foreign key(restaurantId) references restaurant(id));