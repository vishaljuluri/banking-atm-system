
package com.bank.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.bank.model.Account;
import com.bank.model.AccountType;
import com.bank.model.AccountStatus;
import com.bank.util.DBConnection;

public class AccountDAO {

    // 1. Insert account
    public void insert(Account a) throws SQLException {

        String sql = "INSERT INTO accounts "
                + "(account_number, customer_id, account_type, balance, pin_hash) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, a.getAccountNumber());
            ps.setInt(2, a.getCustomerId());
            ps.setString(3, a.getAccountType().name());
            ps.setBigDecimal(4, a.getBalance());
            ps.setString(5, a.getPinHash());

            ps.executeUpdate();
        }
    }

    // 2. Find account by account number (own connection)
    public Optional<Account> findByAccountNumber(long accNo)
            throws SQLException {

        try (Connection con = DBConnection.getConnection()) {

            return findByAccountNumber(con, accNo);
        }
    }

    // 3. Find account by account number (existing connection)
    public Optional<Account> findByAccountNumber(
            Connection con, long accNo) throws SQLException {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accNo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    // 4. Find account with row locking
    public Optional<Account> findByAccountNumberForUpdate(
            Connection con, long accNo) throws SQLException {

        String sql = "SELECT * FROM accounts "
                + "WHERE account_number = ? FOR UPDATE";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accNo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    // 5. Update account balance (existing connection)
    public void updateBalance(
            Connection con, long accNo, BigDecimal newBalance)
            throws SQLException {

        String sql = "UPDATE accounts SET balance = ? "
                + "WHERE account_number = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, newBalance);
            ps.setLong(2, accNo);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException(
                        "Account not found: " + accNo);
            }
        }
    }

    // 6. Update PIN hash
    public void updatePinHash(long accNo, String newHash)
            throws SQLException {

        String sql = "UPDATE accounts SET pin_hash = ? "
                + "WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newHash);
            ps.setLong(2, accNo);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException(
                        "Account not found: " + accNo);
            }
        }
    }

    // 7. Update failed attempts
    public void updateFailedAttempts(long accNo, int attempts)
            throws SQLException {

        String sql = "UPDATE accounts SET failed_attempts = ? "
                + "WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, attempts);
            ps.setLong(2, accNo);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException(
                        "Account not found: " + accNo);
            }
        }
    }

    // 8. Update account status
    public void updateStatus(long accNo, AccountStatus status)
            throws SQLException {

        String sql = "UPDATE accounts SET status = ? "
                + "WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setLong(2, accNo);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException(
                        "Account not found: " + accNo);
            }
        }
    }

    // 9. Check whether account exists
    public boolean accountExists(long accNo) throws SQLException {

        return findByAccountNumber(accNo).isPresent();
    }

    // 10. Find all accounts belonging to a customer
    public List<Account> findByCustomerId(int customerId)
            throws SQLException {

        List<Account> accounts = new ArrayList<>();

        String sql = "SELECT * FROM accounts WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    accounts.add(mapRow(rs));
                }
            }
        }

        return accounts;
    }

    // Common mapping method
    private Account mapRow(ResultSet rs) throws SQLException {

        Account a = new Account();

        a.setAccountNumber(rs.getLong("account_number"));
        a.setCustomerId(rs.getInt("customer_id"));

        a.setAccountType(
                AccountType.valueOf(rs.getString("account_type")));

        a.setBalance(rs.getBigDecimal("balance"));
        a.setPinHash(rs.getString("pin_hash"));

        a.setStatus(
                AccountStatus.valueOf(rs.getString("status")));

        a.setFailedAttempts(rs.getInt("failed_attempts"));

        Timestamp timestamp = rs.getTimestamp("created_at");

        a.setCreatedAt(
                timestamp != null ? timestamp.toLocalDateTime() : null);

        return a;
    }
}
