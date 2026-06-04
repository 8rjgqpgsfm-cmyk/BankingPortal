package com.webapp.bankingportal.service;

import java.math.BigDecimal;

import com.webapp.bankingportal.entity.Account;
import com.webapp.bankingportal.entity.User;

public interface AccountService {

	Account createAccount(User user);
	boolean isPinCreated(String accountNumber);
	void createPin(String accountNumber, String password, String pin);
	void updatePin(String accountNumber, String oldPIN, String password, String newPIN);
	void cashDeposit(String accountNumber, String pin, BigDecimal amount);
	void cashWithdrawal(String accountNumber, String pin, BigDecimal amount);
	void fundTransfer(String sourceAccountNumber, String targetAccountNumber, String pin, BigDecimal amount);

}
