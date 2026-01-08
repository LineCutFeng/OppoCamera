package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.if3;

/* loaded from: classes.dex */
public class InvalidMethodException extends Exception {
    public InvalidMethodException(String str) {
        super(if3.a("Method(", str, ") not supported in current scene."));
    }
}
