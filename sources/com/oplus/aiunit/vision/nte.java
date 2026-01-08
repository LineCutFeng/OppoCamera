package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;

/* compiled from: ISO8601Converter.java */
/* loaded from: classes.dex */
public final class nte {

    /* renamed from: a  reason: collision with root package name */
    public final String f7762a;
    public int b = 0;

    public nte(String str) {
        this.f7762a = str;
    }

    public final char a() {
        int i = this.b;
        String str = this.f7762a;
        if (i < str.length()) {
            return str.charAt(this.b);
        }
        return 0;
    }

    public final char b(int i) {
        String str = this.f7762a;
        if (i < str.length()) {
            return str.charAt(i);
        }
        return 0;
    }

    public final int c(int i, String str) {
        char b = b(this.b);
        int i2 = 0;
        boolean z = false;
        while ('0' <= b && b <= '9') {
            i2 = (i2 * 10) + (b - '0');
            z = true;
            int i3 = this.b + 1;
            this.b = i3;
            b = b(i3);
        }
        if (!z) {
            throw new XMPException(str, 5);
        } else if (i2 > i) {
            return i;
        } else {
            if (i2 < 0) {
                return 0;
            }
            return i2;
        }
    }

    public final boolean d() {
        if (this.b < this.f7762a.length()) {
            return true;
        }
        return false;
    }

    public final void e() {
        this.b++;
    }
}
