-- apply changes
create table contract_level_type (
  min_ral                       decimal(12,2) not null,
  max_ral                       decimal(12,2),
  code                          varchar(255) not null,
  description                   varchar(255) not null,
  constraint pk_contract_level_type primary key (code)
);

create table contract_schedule_type (
  weekly_hours                  integer not null,
  code                          varchar(255) not null,
  description                   varchar(255) not null,
  shift_type                    varchar(30),
  constraint pk_contract_schedule_type primary key (code)
);

create table contract_type (
  notes                         TEXT,
  code                          varchar(255) not null,
  name                          varchar(255) not null,
  sector                        varchar(255) not null,
  constraint pk_contract_type primary key (code)
);

create table employment_contract (
  id                            uuid not null,
  employee_id                   uuid not null,
  start_date                    date not null,
  end_date                      date,
  note                          TEXT,
  _version                      bigint not null,
  _created_at                   timestamptz not null,
  _updated_at                   timestamptz not null,
  ral                           decimal(12,2) not null,
  employment_type_id            varchar(255),
  contract_type_id              varchar(255),
  contract_level_id             varchar(255),
  contract_schedule_id          varchar(255),
  stability                     varchar(14) not null,
  _created_by                   varchar(255) not null,
  _updated_by                   varchar(255) not null,
  constraint ck_employment_contract_stability check ( stability in ('PERMANENT','TEMPORARY','NOT_APPLICABLE')),
  constraint pk_employment_contract primary key (id)
);

create table employee_position (
  id                            uuid not null,
  employee_profile_id           uuid not null,
  note                          TEXT,
  _version                      bigint not null,
  _created_at                   timestamptz not null,
  _updated_at                   timestamptz not null,
  status                        varchar(10) not null,
  _created_by                   varchar(255) not null,
  _updated_by                   varchar(255) not null,
  constraint ck_employee_position_status check ( status in ('ACTIVE','SUSPENDED','TERMINATED','RETIRED','ON_LEAVE')),
  constraint uq_employee_position_employee_profile_id unique (employee_profile_id),
  constraint pk_employee_position primary key (id)
);

create table employee_profile (
  id                            uuid not null,
  birth_date                    date not null,
  archived                      boolean default false not null,
  _version                      bigint not null,
  _created_at                   timestamptz not null,
  _updated_at                   timestamptz not null,
  firstname                     varchar(100) not null,
  lastname                      varchar(100) not null,
  fiscal_code                   varchar(16) not null,
  email                         varchar(255) not null,
  phone_number                  varchar(15) not null,
  employee_number               varchar(11) not null,
  _created_by                   varchar(255) not null,
  _updated_by                   varchar(255) not null,
  constraint uq_employee_profile_fiscal_code unique (fiscal_code),
  constraint uq_employee_profile_employee_number unique (employee_number),
  constraint fullname_with_fiscal_code unique (firstname,lastname,fiscal_code),
  constraint pk_employee_profile primary key (id)
);

create table employment_type (
  code                          varchar(255) not null,
  description                   varchar(255) not null,
  constraint pk_employment_type primary key (code)
);

-- foreign keys and indices
create index ix_employment_contract_employee_id on employment_contract (employee_id);
alter table employment_contract add constraint fk_employment_contract_employee_id foreign key (employee_id) references employee_profile (id) on delete restrict on update restrict;

create index ix_employment_contract_employment_type_id on employment_contract (employment_type_id);
alter table employment_contract add constraint fk_employment_contract_employment_type_id foreign key (employment_type_id) references employment_type (code) on delete restrict on update restrict;

create index ix_employment_contract_contract_type_id on employment_contract (contract_type_id);
alter table employment_contract add constraint fk_employment_contract_contract_type_id foreign key (contract_type_id) references contract_type (code) on delete restrict on update restrict;

create index ix_employment_contract_contract_level_id on employment_contract (contract_level_id);
alter table employment_contract add constraint fk_employment_contract_contract_level_id foreign key (contract_level_id) references contract_level_type (code) on delete restrict on update restrict;

create index ix_employment_contract_contract_schedule_id on employment_contract (contract_schedule_id);
alter table employment_contract add constraint fk_employment_contract_contract_schedule_id foreign key (contract_schedule_id) references contract_schedule_type (code) on delete restrict on update restrict;

alter table employee_position add constraint fk_employee_position_employee_profile_id foreign key (employee_profile_id) references employee_profile (id) on delete restrict on update restrict;

create index if not exists ix_employment_contract_start_date on employment_contract (start_date);
create index if not exists ix_employment_contract_end_date on employment_contract (end_date);
create index if not exists ix_employee_position_status on employee_position (status);
create index if not exists fullname on employee_profile (firstname,lastname);
create index if not exists ix_employee_profile_firstname on employee_profile (firstname);
create index if not exists ix_employee_profile_lastname on employee_profile (lastname);
create index if not exists ix_employee_profile_fiscal_code on employee_profile (fiscal_code);
create index if not exists ix_employee_profile_email on employee_profile (email);
create index if not exists ix_employee_profile_phone_number on employee_profile (phone_number);
create index if not exists ix_employee_profile_employee_number on employee_profile (employee_number);
