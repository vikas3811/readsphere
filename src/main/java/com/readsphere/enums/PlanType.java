package com.readsphere.enums;

public enum PlanType {
    FREE,       // 0 books/month limit = 2, no download, 0% discount
    BASIC,      // 1 books/month limit = 5, no download, 5% discount
    PLUS,       // 2 books/month limit = 15, no download, 10% discount
    PRO,        // 3 unlimited, download allowed, 15% discount
    PREMIUM     // 4 unlimited, download allowed, 25% discount
}
