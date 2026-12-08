package com.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
	
	public Account() {
		super();
	}
	public Account(long accountNumber, int customerId, AccountType accountType, BigDecimal balance, String pinHash,
			int failedAttempts, AccountStatus status, LocalDateTime createdAt) {
		super();
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.accountType = accountType;
		this.balance = balance;
		this.pinHash = pinHash;
		this.failedAttempts = failedAttempts;
		this.status = status;
		this.createdAt = createdAt;
	}
	private long accountNumber;
	private int customerId;
	private AccountType accountType;
	private BigDecimal balance;
	private String pinHash;
	private int failedAttempts;
	private AccountStatus status;
	private LocalDateTime createdAt;
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public AccountType getAccountType() {
		return accountType;
	}
	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}
	public BigDecimal getBalance() {
		return balance;
	}
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
	public String getPinHash() {
		return pinHash;
	}
	public void setPinHash(String pinHash) {
		this.pinHash = pinHash;
	}
	public int getFailedAttempts() {
		return failedAttempts;
	}
	public void setFailedAttempts(int failedAttempts) {
		this.failedAttempts = failedAttempts;
	}
	public AccountStatus getStatus() {
		return status;
	}
	public void setStatus(AccountStatus status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", customerId=" + customerId + ", accountType=" + accountType
				+ ", balance=" + balance + ", failedAttempts=" + failedAttempts + ", status=" + status + ", createdAt="
				+ createdAt + "]";
	}
	
	
}
