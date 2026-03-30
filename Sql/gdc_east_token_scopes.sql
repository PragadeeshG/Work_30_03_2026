create table if not exists gdc_east_token_scopes(
east_token_scope_code Integer not null,
token_len varchar(255) null,
token_depth varchar(255) null,
stack_push char null,
stack_splice varchar(255) null,
skip_array_arguments char null,
has_whitespace varchar(255) null,
ident_type Integer null,
preprocessor varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint gdc_east_token_scopes_pk primary key(east_token_scope_code));