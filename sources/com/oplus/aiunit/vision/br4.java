package com.oplus.aiunit.vision;

import javolution.context.LogContext;

/* compiled from: Configurable.java */
/* loaded from: classes4.dex */
public class br4<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f2475a;
    public final T b;

    public br4(T t) {
        if (t != null) {
            this.b = t;
            this.f2475a = t;
            try {
                String className = new Throwable().getStackTrace()[2].getClassName();
                int indexOf = className.indexOf("$");
                Class.forName(indexOf >= 0 ? className.substring(0, indexOf) : className);
            } catch (Throwable th) {
                LogContext.error(th);
            }
        } else {
            throw new IllegalArgumentException("Default value cannot be null");
        }
    }

    public final String toString() {
        return String.valueOf(this.f2475a);
    }
}
