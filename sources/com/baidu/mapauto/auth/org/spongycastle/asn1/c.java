package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;

/* loaded from: classes.dex */
public final class c extends r {
    public static final byte[] b = {-1};
    public static final byte[] c = {0};
    public static final c d = new c(false);
    public static final c e = new c(true);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f807a;

    @Deprecated
    public c(boolean z) {
        this.f807a = z ? b : c;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f807a, 1);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return 3;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return this.f807a[0];
    }

    public final String toString() {
        if (this.f807a[0] != 0) {
            return "TRUE";
        }
        return "FALSE";
    }

    public c(byte[] bArr) {
        if (bArr.length == 1) {
            byte b2 = bArr[0];
            if (b2 == 0) {
                this.f807a = c;
            } else if ((b2 & 255) == 255) {
                this.f807a = b;
            } else {
                this.f807a = a.a(bArr);
            }
        } else {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        return (rVar instanceof c) && this.f807a[0] == ((c) rVar).f807a[0];
    }
}
