package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;

/* compiled from: SerializeOptions.java */
/* loaded from: classes.dex */
public final class pyj extends vie {
    public int b = 2048;
    public String c = "\n";
    public String d = "  ";
    public int e = 0;

    public pyj() {
    }

    public final Object clone() {
        try {
            pyj pyj = new pyj(this.f11278a);
            pyj.e = this.e;
            pyj.d = this.d;
            pyj.c = this.c;
            pyj.b = this.b;
            return pyj;
        } catch (XMPException unused) {
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.vie
    public final int d() {
        return 14192;
    }

    public pyj(int i) {
        super(i);
    }
}
