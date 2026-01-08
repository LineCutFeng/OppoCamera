package com.oplus.aiunit.vision;

import java.util.Arrays;

/* compiled from: SECryptoResult.java */
/* loaded from: classes.dex */
public final class n8j {

    /* renamed from: a  reason: collision with root package name */
    public final int f7489a;
    public final byte[] b;

    public n8j(byte[] bArr) {
        this.f7489a = 0;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n8j.class != obj.getClass()) {
            return false;
        }
        n8j n8j = (n8j) obj;
        if (this.f7489a != n8j.f7489a) {
            return false;
        }
        return Arrays.equals(this.b, n8j.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.f7489a * 31);
    }

    public final String toString() {
        return kj1.a(new StringBuilder("SECryptoResult{code="), this.f7489a, '}');
    }

    public n8j(int i) {
        this.f7489a = i;
        this.b = new byte[0];
    }
}
