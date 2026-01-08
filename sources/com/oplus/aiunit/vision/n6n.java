package com.oplus.aiunit.vision;

import java.security.cert.X509Certificate;

/* compiled from: UpgradeCertResponse.java */
/* loaded from: classes.dex */
public final class n6n {
    public String b;
    public X509Certificate c;
    public X509Certificate d;

    /* renamed from: a  reason: collision with root package name */
    public final Object f7466a = new Object();
    public long e = 0;

    public final void a(n6n n6n) {
        synchronized (this.f7466a) {
            this.b = n6n.b;
            this.c = n6n.c;
            this.d = n6n.d;
            this.e = n6n.e;
        }
    }

    public final boolean b() {
        if (this.c == null || this.d == null) {
            return true;
        }
        return false;
    }

    public final n6n c() {
        n6n n6n;
        synchronized (this.f7466a) {
            n6n = new n6n();
            n6n.c = this.c;
            n6n.d = this.d;
            n6n.e = this.e;
        }
        return n6n;
    }
}
