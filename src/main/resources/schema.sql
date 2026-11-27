drop table if exists `person`;

create table `person` (
    `id` bigint primary key auto_increment,
    `first_name` varchar(100),
    `last_name` varchar(100),
    `city` varchar(100),
    `country` varchar(100)
);