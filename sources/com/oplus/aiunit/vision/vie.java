package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;

/* compiled from: Options.java */
/* loaded from: classes.dex */
public abstract class vie {

    /* renamed from: a  reason: collision with root package name */
    public int f11278a;

    public vie() {
        this.f11278a = 0;
    }

    public final void b(int i) {
        int i2 = (~d()) & i;
        if (i2 == 0) {
            a(i);
            return;
        }
        throw new XMPException("The option bit(s) 0x" + Integer.toHexString(i2) + " are invalid!", 103);
    }

    public final boolean c(int i) {
        if ((this.f11278a & i) != 0) {
            return true;
        }
        return false;
    }

    public abstract int d();

    public final void e(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.f11278a;
        } else {
            i2 = (~i) & this.f11278a;
        }
        this.f11278a = i2;
    }

    public final boolean equals(Object obj) {
        if (this.f11278a == ((vie) obj).f11278a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11278a;
    }

    public final String toString() {
        return p15.a(this.f11278a, new StringBuilder("0x"));
    }

    public vie(int i) {
        this.f11278a = 0;
        b(i);
        b(i);
        this.f11278a = i;
    }

    public void a(int i) {
    }
}
