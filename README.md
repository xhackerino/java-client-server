# Java client-server app

A console client and a multithreaded server that manage a shared collection of study groups over UDP. University coursework, first year, June 2022.

## What is inside

- **Network:** serialized Java objects over UDP with `DatagramChannel`
- **Server:** thread pools read and handle requests, and each reply is sent from its own thread
- **Database:** PostgreSQL through JDBC prepared statements and a connection pool (Apache DBCP)
- **Users:** registration and login; passwords are hashed with SHA-512 on the client
- **Commands:** each command is its own class, shared by client and server, and scripts can run several in a row

```
common/   commands, data types, console input
client/   reads commands, checks the input, talks to the server
server/   handles requests and works with the database
```

## Run it

You need Java 8 or later, Maven and PostgreSQL.

1. Create a database and load [schema.sql](schema.sql).
2. Copy `common/src/main/resources/db.properties.example` to `db.properties` in the same folder and fill it in.
3. Build with `mvn package`.
4. Start the server, then the client on the same computer:

```bash
java -jar server/target/server-1.0-SNAPSHOT-jar-with-dependencies.jar
java -jar client/target/client-1.0-SNAPSHOT-jar-with-dependencies.jar
```

Type `help` to see the commands. `register` and `login` come first. [examples/add-group.txt](examples/add-group.txt) is a script for `execute_script`.

## What I would do differently today

- Hash passwords on the server with a salt and a slow algorithm such as bcrypt
- Send JSON instead of serialized Java objects
- Close connections with try-with-resources, because some error paths leave them open
- Check the owner in every command: `clear` removes everybody's groups
- Add automated tests

The code is as I wrote it in 2022. In 2026 I translated the comments into English, renamed a variable, reworded a few messages and fixed a listing that skipped its first row.
