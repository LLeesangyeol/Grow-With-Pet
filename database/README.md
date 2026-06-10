# Database

The application uses MariaDB through Spring Data JPA. Docker creates the `gwpdb` database, and the backend updates the schema with Hibernate using `spring.jpa.hibernate.ddl-auto=update`.

The SQL files in `sql/` are kept as historical notes/reference material and are not automatically executed by Docker Compose.
