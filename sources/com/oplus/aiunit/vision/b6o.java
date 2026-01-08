package com.oplus.aiunit.vision;

/* compiled from: XMLFormat.java */
/* loaded from: classes4.dex */
public abstract class b6o<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<T> f2233a;

    public b6o(Class<T> cls) {
        this.f2233a = cls;
        wmi.f11764a.i(this, cls, b6o.class);
    }

    public final String toString() {
        Class<T> cls = this.f2233a;
        if (cls != null) {
            return "Default XMLFormat for ".concat(cls.getName());
        }
        return "Dynamic XMLtFormat (" + hashCode() + ")";
    }
}
