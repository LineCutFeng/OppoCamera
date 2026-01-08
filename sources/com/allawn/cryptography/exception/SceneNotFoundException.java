package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.if3;

/* loaded from: classes.dex */
public class SceneNotFoundException extends Exception {
    public SceneNotFoundException(String str) {
        super(if3.a("Scene(", str, ") not found."));
    }

    public SceneNotFoundException(Throwable th) {
        super(th);
    }
}
