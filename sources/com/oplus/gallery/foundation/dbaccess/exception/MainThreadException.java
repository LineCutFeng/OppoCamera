package com.oplus.gallery.foundation.dbaccess.exception;

/* loaded from: classes9.dex */
public class MainThreadException extends RuntimeException {
    public MainThreadException() {
        super(" method must not run on main thread");
    }
}
