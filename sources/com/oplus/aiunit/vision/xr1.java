package com.oplus.aiunit.vision;

/* compiled from: BaseMatcher.java */
/* loaded from: classes3.dex */
public abstract class xr1<T> implements ybc<T> {
    public void describeMismatch(Object obj, pd5 pd5) {
        cel cel = (cel) pd5;
        cel.b("was ");
        cel.c(obj);
    }

    public String toString() {
        return cel.f(this);
    }

    @Deprecated
    public final void _dont_implement_Matcher___instead_extend_BaseMatcher_() {
    }
}
