package net.javaG.banking_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// this is the table name for when we are looking up the table in the terminal
@Table(name="accounts")
// this means class becomes a sql table, spring see this and says "Oh, I need to make a database table"

// turns java c;ass into a sql table
@Entity
public class Account {
    // defining the fields for a bank account

    // making id a primary key in our databse
    @Id

    // this will automatically incriment the primary ket
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // these are the columns in the mysql database
    @Column(name = "account_holder_name")
    private String accountHolderName;
    private double balance;

}
