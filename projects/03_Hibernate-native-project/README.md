# Hibernate Native Simple Project
- This module is to demonstrate the usage of Hibernate features **without integration with Spring boot**

## Important Notes
- Native hibernate does not auto integrate with `.yaml` files. Hence, `hibernate.cfg.xml` is used.
- Database mapping with entity classes must be explicitly declared on the hibernate config.

## Database
- The database used for this project is the `H2 Database`.
- To access the H2 Database file, the command below can be executed as long as the H2 dependency is installed.
```cmd
 java -cp "C:\Users\noel.l.pagatpat\.m2\repository\com\h2database\h2\2.5.252\h2-2.5.252.jar" org.h2.tools.Server -web -webPort <port_number> -tcp -tcpPort <port_number
```

## Dependencies

```xml
<dependencies>
    <dependency>
        <groupId>org.hibernate.orm</groupId>
        <artifactId>hibernate-core</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
    </dependency>
    
    <!-- Optional -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
    </dependency>
</dependencies>

```

## Files

### hibernate.config.xml
```xml
<?xml version="1.0" encoding="UTF-8"?>

<hibernate-configuration xmlns="http://www.hibernate.org/xsd/orm/cfg">
    <session-factory>
        <property name="hibernate.connection.url">jdbc:h2:./data/application_main_db</property>
        <property name="hibernate.connection.username"></property>
        <property name="hibernate.connection.password"></property>
        <property name="hibernate.connection.driver_class">org.h2.Driver</property>
        <property name="hibernate.hbm2ddl.auto">update</property>

        <!-- Database Table mapping with Java class Entity -->
        <mapping class="org.example.hibernatenativeproject.entities.TransactionItem"/>
    </session-factory>
</hibernate-configuration>
```

### Transaction Entity
```java
package org.example.hibernatenativeproject.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class TransactionItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @Column(nullable = false)
    private long amount;

    @Column(nullable = false)
    private String transactionType;

    private String cellphoneNumber;
}
```

### HibernateUtil.java
```java
package org.example.hibernatenativeproject;

import lombok.Getter;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    @Getter
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {

        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Throwable e) {
            System.err.println("Session Creation Failed: " + e);
            throw new ExceptionInInitializerError(e);
        }
    }

}

```

### BusinessService.java
```java
package org.example.hibernatenativeproject;

import org.example.hibernatenativeproject.entities.TransactionItem;
import org.hibernate.Transaction;
import org.hibernate.Session;


public class BusinessService {

    public static void recordTransaction(TransactionItem item) {

        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            transaction = session.beginTransaction();
            session.persist(item);
            transaction.commit();
            System.out.println("Record Successfully Recorded");

        } catch (Throwable e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println("Rolled back Successfully");
            }
            throw new RuntimeException("Error Encountered: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}

```