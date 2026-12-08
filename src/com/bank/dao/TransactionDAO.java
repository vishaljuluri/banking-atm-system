
package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.util.DBConnection;

public class TransactionDAO {

    // Insert a transaction
    public void insert(Connection con, Transaction t) throws SQLException {

        String sql = "INSERT INTO transactions "
                + "(account_number, txn_type, amount, balance_after, related_account) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, t.getAccountNumber());
            ps.setString(2, t.getTxnType().name());
            ps.setBigDecimal(3, t.getAmount());
            ps.setBigDecimal(4, t.getBalanceAfter());

            if (t.getRelatedAccount() == null) {
                ps.setNull(5, java.sql.Types.BIGINT);
            } else {
                ps.setLong(5, t.getRelatedAccount());
            }

            ps.executeUpdate();
        }
    }

    // Find latest transactions of an account
    public List<Transaction> findByAccountNumber(long accNo, int limit)
            throws SQLException {

        String sql = "SELECT * FROM transactions "
                + "WHERE account_number = ? "
                + "ORDER BY txn_id DESC LIMIT ?";

        List<Transaction> transactions = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accNo);
            ps.setInt(2, limit);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    transactions.add(mapRow(rs));
                }
            }
        }

        return transactions;
    }

    // Convert ResultSet row into Transaction object
    private Transaction mapRow(ResultSet rs) throws SQLException {

        Transaction t = new Transaction();

        t.setTxnId(rs.getLong("txn_id"));
        t.setAccountNumber(rs.getLong("account_number"));
        t.setTxnType(TransactionType.valueOf(rs.getString("txn_type")));
        t.setAmount(rs.getBigDecimal("amount"));
        t.setBalanceAfter(rs.getBigDecimal("balance_after"));

        long relatedAccount = rs.getLong("related_account");

        if (rs.wasNull()) {
            t.setRelatedAccount(null);
        } else {
            t.setRelatedAccount(relatedAccount);
        }

        Timestamp timestamp = rs.getTimestamp("txn_time");

        LocalDateTime txnTime = (timestamp == null)
                ? null
                : timestamp.toLocalDateTime();

        t.setTxnTime(txnTime);

        return t;
    }
}
