package com.oplus.aiunit.vision;

import java.util.ArrayDeque;

/* compiled from: PropertyChangeEventArgs.java */
/* loaded from: classes9.dex */
public final class h7i<TValue> extends ic7 {
    public static final ArrayDeque<h7i<?>> d = new ArrayDeque<>(32);

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f4946a;
    public volatile TValue b;
    public volatile TValue c;

    public h7i(TValue tvalue, TValue tvalue2) {
        this.c = tvalue;
        this.b = tvalue2;
    }
}
