package com.oplus.aiunit.vision;

import java.util.Objects;

/* compiled from: UpdateHelper.java */
/* loaded from: classes8.dex */
public final class d6n {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3137a = false;

    public final <T> T a(T t, T t2) {
        if (Objects.equals(t, t2)) {
            return t;
        }
        this.f3137a = true;
        return t2;
    }
}
