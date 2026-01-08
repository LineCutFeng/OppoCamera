package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.eq;

/* loaded from: classes.dex */
public class InvalidArgumentException extends Exception {
    public InvalidArgumentException(String str) {
        super(eq.a(str, ", please check."));
    }
}
