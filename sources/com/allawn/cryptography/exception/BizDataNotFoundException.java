package com.allawn.cryptography.exception;

import com.oplus.aiunit.vision.lda;

/* loaded from: classes.dex */
public class BizDataNotFoundException extends Exception {
    public BizDataNotFoundException(String str) {
        super(lda.b("Biz data query failed, ", str));
    }

    public BizDataNotFoundException(Throwable th) {
        super(th);
    }
}
