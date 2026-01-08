package com.oplus.aiunit.vision;

/* compiled from: Dictionary.java */
/* loaded from: classes8.dex */
public final class gi5 {
    public static volatile gi5 b;

    /* renamed from: a  reason: collision with root package name */
    public fi5 f4593a = new fi5(0);

    public static gi5 a() {
        if (b == null) {
            synchronized (gi5.class) {
                if (b == null) {
                    b = new gi5();
                }
            }
        }
        return b;
    }
}
