# FOODIES'HUB

Responsive restaurant ordering and management coursework project built with Java Servlets, JSP, JDBC, and MySQL.

## Live interactive prototype

**GitHub Pages:** https://narbi19.github.io/food-ordering-system-foodies-hub/

The standalone prototype in [`docs/`](docs/) follows the existing JSP screens and navigation, with a responsive layout for phones and tablets. Start from the existing log-in/sign-up flow, then use the sample account buttons to enter:

- **Member:** view restaurants and menus, add items to a sample order, and try booking and feedback forms.
- **Restaurant owner:** confirm orders and bookings, manage menu items and promotions, and view sales.
- **Admin:** view restaurants and members, add restaurants and ads, and view messages.

The prototype preserves the project's original teal-and-Georgia visual style and page flow. It is a static front-end demonstration: sample actions do not connect to MySQL or submit real orders.

## Java application

The Eclipse web project is under `src/main/`. It targets Java 15 and Apache Tomcat 9 and includes JSP/JSTL, Servlet controllers, DAO classes, and a MySQL JDBC driver.

1. Import this folder as an existing Eclipse Dynamic Web Project.
2. Configure MySQL and create the `FDH` schema and tables expected by the DAO classes.
3. Set database connection environment variables before starting Tomcat:

   ```text
   FDH_DB_URL=jdbc:mysql://localhost:3306/FDH
   FDH_DB_USER=<your database user>
   FDH_DB_PASSWORD=<your database password>
   ```

4. Run the project on Tomcat 9.

Database credentials are intentionally not stored in the repository. The web application and GitHub Pages prototype are separate: the prototype is publicly viewable, while the Java app requires a configured servlet container and database.

## Repository layout

```text
.
├── docs/                 # GitHub Pages prototype
├── src/main/java/        # Servlet controllers, DAOs, models, DB connection
└── src/main/webapp/      # JSP views, shared responsive styles, WEB-INF
```

## Important limitations

- The interactive GitHub Pages prototype uses mock data and browser-memory state only.
- The Java application's public customer ordering and menu routes are still incomplete.
- Review authentication, password storage, request authorization, and database setup before using the Java application with real users or data.
