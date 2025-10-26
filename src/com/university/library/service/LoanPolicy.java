package com.university.library.service;

import com.university.library.model.Member;

public interface LoanPolicy {
    boolean canBorrow(Member member);
}
