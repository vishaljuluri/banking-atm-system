
package com.bank.main;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;
import com.bank.model.AccountType;
import com.bank.util.DBConnection;

public class DaoTest {

    public static void main(String[] args) {

        AccountDAO dao = new AccountDAO();

        try {

            // 1. Create account
            Account account = new Account();

            account.setAccountNumber(1000000001L);
            account.setCustomerId(1); // Replace with your actual customer_id
            account.setAccountType(AccountType.SAVINGS);
            account.setBalance(new BigDecimal("5000.00"));
            account.setPinHash("temp");

            dao.insert(account);

            System.out.println("Account inserted successfully!");


            // 2. Find account by account number
            Optional<Account> result =
                    dao.findByAccountNumber(1000000001L);

            System.out.println("\nAccount Details:");
            System.out.println(result.orElse(null));


            // 3. Test rollback
            try (Connection con = DBConnection.getConnection()) {

                con.setAutoCommit(false);

                dao.updateBalance(
                        con,
                        1000000001L,
                        new BigDecimal("1234.00")
                );

                con.rollback();

                System.out.println("\nTransaction rolled back!");
            }


            // 4. Check balance after rollback
            Optional<Account> afterRollback =
                    dao.findByAccountNumber(1000000001L);

            System.out.println("Balance after rollback: "
                    + afterRollback.get().getBalance());


            // 5. Test commit
            try (Connection con = DBConnection.getConnection()) {

                con.setAutoCommit(false);

                dao.updateBalance(
                        con,
                        1000000001L,
                        new BigDecimal("1234.00")
                );

                con.commit();

                System.out.println("\nTransaction committed!");
            }


            // 6. Check balance after commit
            Optional<Account> afterCommit =
                    dao.findByAccountNumber(1000000001L);

            System.out.println("Balance after commit: "
                    + afterCommit.get().getBalance());


            // 7. Test updating a non-existent account
            try (Connection con = DBConnection.getConnection()) {

                con.setAutoCommit(false);

                dao.updateBalance(
                        con,
                        9999999999L,
                        new BigDecimal("2000.00")
                );

                con.commit();
            }

        } catch (SQLException e) {

            System.out.println("\nDatabase Error: " + e.getMessage());
            e.printStackTrace();

        }
    }
}
