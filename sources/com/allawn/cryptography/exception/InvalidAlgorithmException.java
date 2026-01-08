package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.if3;

/* loaded from: classes.dex */
public class InvalidAlgorithmException extends Exception {
    public InvalidAlgorithmException(String str) {
        super(if3.a("Algorithm(", str, ") not supported in current scene."));
    }
}
