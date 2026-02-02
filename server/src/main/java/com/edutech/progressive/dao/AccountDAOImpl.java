package com.edutech.progressive.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Accounts;

public class AccountDAOImpl implements AccountDAO {
    private List<Accounts> accountsList = new ArrayList<>();
    @Override
    public int addAccount(Accounts accounts) {

        return -1;
    }

    @Override
    public Accounts getAccountById(int accountId) {
        return null;
        
    }

    @Override
    public void updateAccount(Accounts accounts) {

        return;
    }

    @Override
    public void deleteAccount(int accountId) {

        return;
    }

    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountsList;
    }

    public List<Accounts> getAllAccountsByCustomer(int customer_id) throws SQLException{
        accountsList.get(customer_id);
        return accountsList;
    }
}
