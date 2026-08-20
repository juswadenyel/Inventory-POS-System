# Backend

1. Create a Supabase project and copy the **Session pooler** PostgreSQL connection string.
2. Set `SUPABASE_DB_URL`, `SUPABASE_DB_USER`, and `SUPABASE_DB_PASSWORD` (do not commit them).
3. Run `mvn spring-boot:run`.

The API is at `http://localhost:8080/api`. Hibernate creates `products`, `sales`, and `sale_items` on first run. For production, replace `ddl-auto: update` with database migrations.
