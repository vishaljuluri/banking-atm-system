package com.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
	
	public Transaction() {
		super();
	}
	public Transaction(long txnId, long accountNumber, TransactionType txnType, BigDecimal amount,
			BigDecimal balanceAfter, Long relatedAccount, LocalDateTime txnTime) {
		super();
		this.txnId = txnId;
		this.accountNumber = accountNumber;
		this.txnType = txnType;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
		this.relatedAccount = relatedAccount;
		this.txnTime = txnTime;
	}
	private long txnId;
	private long accountNumber;
	private TransactionType txnType;
	private BigDecimal amount;
	private BigDecimal balanceAfter;
	private Long relatedAccount;
	private LocalDateTime txnTime;
	public long getTxnId() {
		return txnId;
	}
	public void setTxnId(long txnId) {
		this.txnId = txnId;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public TransactionType getTxnType() {
		return txnType;
	}
	public void setTxnType(TransactionType txnType) {
		this.txnType = txnType;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getBalanceAfter() {
		return balanceAfter;
	}
	public void setBalanceAfter(BigDecimal balanceAfter) {
		this.balanceAfter = balanceAfter;
	}
	public Long getRelatedAccount() {
		return relatedAccount;
	}
	public void setRelatedAccount(Long relatedAccount) {
		this.relatedAccount = relatedAccount;
	}
	public LocalDateTime getTxnTime() {
		return txnTime;
	}
	public void setTxnTime(LocalDateTime txnTime) {
		this.txnTime = txnTime;
	}
	@Override
	public String toString() {
		return "Transaction [txnId=" + txnId + ", accountNumber=" + accountNumber + ", txnType=" + txnType + ", amount="
				+ amount + ", balanceAfter=" + balanceAfter + ", relatedAccount=" + relatedAccount + ", txnTime="
				+ txnTime + "]";
	}
	
}
