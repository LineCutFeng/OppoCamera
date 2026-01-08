package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.c;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.e;
import com.oplus.aiunit.vision.mz4;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class n extends r implements o {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f828a;

    public n(byte[] bArr) {
        if (bArr != null) {
            this.f828a = bArr;
            return;
        }
        throw new NullPointerException("string cannot be null");
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return this;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.o
    public final InputStream b() {
        return new ByteArrayInputStream(this.f828a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        return new v0(this.f828a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        return new v0(this.f828a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(i());
    }

    public byte[] i() {
        return this.f828a;
    }

    public final String toString() {
        StringBuilder a2 = b.a("#");
        byte[] bArr = this.f828a;
        e eVar = d.f860a;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            eVar.getClass();
            for (int i = 0; i < 0 + length; i++) {
                int i2 = bArr[i] & 255;
                byteArrayOutputStream.write(eVar.f861a[i2 >>> 4]);
                byteArrayOutputStream.write(eVar.f861a[i2 & 15]);
            }
            a2.append(com.baidu.mapauto.auth.org.spongycastle.util.d.a(byteArrayOutputStream.toByteArray()));
            return a2.toString();
        } catch (Exception e) {
            throw new c(mz4.b(e, b.a("exception encoding Hex string: ")), e);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof n)) {
            return false;
        }
        return a.a(this.f828a, ((n) rVar).f828a);
    }
}
