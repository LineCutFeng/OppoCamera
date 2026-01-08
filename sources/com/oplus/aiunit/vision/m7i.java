package com.oplus.aiunit.vision;

/* compiled from: PropertyKey.java */
/* loaded from: classes9.dex */
public final class m7i<TValue> {
    public static volatile int f = 1;

    /* renamed from: a  reason: collision with root package name */
    public final TValue f7073a;
    public final int b;
    public final int c;
    public final String d;
    public final Class<Object> e;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.lang.Boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public m7i(String str, int i, Class cls, Class cls2, Boolean bool) {
        int i2;
        if ((i & 2) != 0 && bool == 0) {
            throw new IllegalArgumentException("Default value cannot be null.");
        } else if ((i & 4) == 0 || (i & 1) == 0) {
            this.f7073a = bool;
            this.b = i;
            synchronized (m7i.class) {
                i2 = f;
                f = i2 + 1;
            }
            this.c = i2;
            this.d = str;
            this.e = cls2;
        } else {
            throw new IllegalArgumentException("Cannot set FLAG_ATTACHABLE and FLAG_READONLY at the same time");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d);
        sb.append("(id=");
        return cic.a(sb, this.c, ")");
    }
}
