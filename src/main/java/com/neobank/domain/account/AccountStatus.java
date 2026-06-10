package com.neobank.domain.account;

public enum AccountStatus {
    ACTIVE,
    FROZEN,
    CLOSED;

    public boolean canTransact() {
        return this == ACTIVE;
    }
}
