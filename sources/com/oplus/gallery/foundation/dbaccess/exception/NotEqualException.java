package com.oplus.gallery.foundation.dbaccess.exception;

import com.oplus.aiunit.vision.cfi;

/* loaded from: classes9.dex */
public class NotEqualException extends RuntimeException {
    public NotEqualException(int i, int i2) {
        super(cfi.a("num1 : ", i, " is not equal num2 : ", i2));
    }
}
