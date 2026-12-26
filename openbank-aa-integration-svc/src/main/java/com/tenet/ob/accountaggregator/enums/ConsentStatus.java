package com.tenet.ob.accountaggregator.enums;

import lombok.Getter;

@Getter
public enum ConsentStatus {

    REQUESTED,
    PENDING,
    APPROVED,
    REJECTED,
    REVOKED,
    EXPIRED
}
