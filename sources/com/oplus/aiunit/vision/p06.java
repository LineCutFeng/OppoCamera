package com.oplus.aiunit.vision;

import java.util.Date;

/* compiled from: EcKeyGenParameterSpec.java */
/* loaded from: classes.dex */
public final class p06 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8294a;
    public final int b;
    public final Date c;

    /* compiled from: EcKeyGenParameterSpec.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f8295a;
        public final int b;
        public Date c;

        public a(String str, int i) {
            if (str == null) {
                throw new NullPointerException("keystoreAlias == null");
            } else if (!str.isEmpty()) {
                this.f8295a = str;
                this.b = i;
                this.c = null;
            } else {
                throw new IllegalArgumentException("keystoreAlias must not be empty");
            }
        }
    }

    public p06(a aVar) {
        this.f8294a = aVar.f8295a;
        this.b = aVar.b;
        this.c = aVar.c;
    }
}
