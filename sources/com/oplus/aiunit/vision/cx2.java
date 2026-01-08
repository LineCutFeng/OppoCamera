package com.oplus.aiunit.vision;

/* compiled from: CallbackException.java */
/* loaded from: classes5.dex */
public final class cx2 extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    public cx2(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
