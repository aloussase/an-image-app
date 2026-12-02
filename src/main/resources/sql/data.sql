insert into users (username, password, enabled)
values ('admin', 'password', true)
on conflict (username)
    do update
    set password = 'password';

insert into authorities (username, authority)
values ('admin', 'ROLE_ADMIN')
on conflict do nothing;