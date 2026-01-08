package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.if3;

/* loaded from: classes.dex */
public class CryptoExpiredException extends Exception {
    public CryptoExpiredException(String str) {
        super(if3.a("key for Scene(", str, ") is expired."));
    }
}
