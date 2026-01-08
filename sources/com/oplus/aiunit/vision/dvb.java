package com.oplus.aiunit.vision;

import java.security.KeyPair;

/* compiled from: LocalBizKeyPairs.java */
/* loaded from: classes.dex */
public final class dvb {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3437a = new Object();
    public String b;
    public String c;
    public KeyPair d;
    public KeyPair e;

    public final dvb a() {
        dvb dvb;
        synchronized (this.f3437a) {
            dvb = new dvb();
            synchronized (dvb.f3437a) {
                dvb.b = this.b;
                dvb.e = this.e;
                dvb.d = this.d;
                dvb.c = this.c;
            }
        }
        return dvb;
    }
}
