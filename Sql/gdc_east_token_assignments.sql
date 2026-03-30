create table if not exists gdc_east_token_assignments(
east_token_assignments varchar(255) not null,
ignored_keywords varchar(255) null,
declaration varchar(255) null,
skip_whitespace varchar(255) null,
datatype_declaration varchar(255) null,
datatype_data Integer null,
skip_array_dimensions varchar(255) null,
skip_patterns Integer null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint gdc_east_token_assignments_pk primary key(east_token_assignments));