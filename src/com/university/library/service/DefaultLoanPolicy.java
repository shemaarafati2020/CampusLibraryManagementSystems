package com.university.library.service;

import com.university.library.model.Member;

public class DefaultLoanPolicy implements LoanPolicy {
    @Override
    public boolean canBorrow(Member member) {
        return member.getBorrowedBookIsbns().size() < member.getMaxLoans();
    }
}
