package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.c;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class j extends r {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f823a;

    public j(BigInteger bigInteger) {
        this.f823a = bigInteger.toByteArray();
    }

    public static boolean b(byte[] bArr) {
        if (bArr.length > 1) {
            byte b = bArr[0];
            if (b == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (b == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f823a, 2);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f823a.length) + 1 + this.f823a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f823a;
            if (i == bArr.length) {
                return i2;
            }
            i2 ^= (bArr[i] & 255) << (i % 4);
            i++;
        }
    }

    public final BigInteger i() {
        return new BigInteger(1, this.f823a);
    }

    public final String toString() {
        return new BigInteger(this.f823a).toString();
    }

    public j(byte[] bArr) {
        if (c.a() || !b(bArr)) {
            this.f823a = bArr;
            return;
        }
        throw new IllegalArgumentException("malformed integer");
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof j)) {
            return false;
        }
        return a.a(this.f823a, ((j) rVar).f823a);
    }

    public static j a(Object obj) {
        if (obj == null || (obj instanceof j)) {
            return (j) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (j) r.a((byte[]) obj);
            } catch (Exception e) {
                StringBuilder a2 = b.a("encoding error in getInstance: ");
                a2.append(e.toString());
                throw new IllegalArgumentException(a2.toString());
            }
        } else {
            StringBuilder a3 = b.a("illegal object in getInstance: ");
            a3.append(obj.getClass().getName());
            throw new IllegalArgumentException(a3.toString());
        }
    }
}
