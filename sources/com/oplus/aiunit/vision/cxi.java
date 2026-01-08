package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ResourceCacheKey.java */
/* loaded from: classes5.dex */
public final class cxi implements heb {
    public static final f2c<Class<?>, byte[]> j = new f2c<>(50);
    public final k61 b;
    public final heb c;
    public final heb d;
    public final int e;
    public final int f;
    public final Class<?> g;
    public final uie h;
    public final mum<?> i;

    public cxi(k61 k61, heb heb, heb heb2, int i, int i2, mum<?> mum, Class<?> cls, uie uie) {
        this.b = k61;
        this.c = heb;
        this.d = heb2;
        this.e = i;
        this.f = i2;
        this.i = mum;
        this.g = cls;
        this.h = uie;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        k61 k61 = this.b;
        byte[] bArr = (byte[]) k61.f();
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        mum<?> mum = this.i;
        if (mum != null) {
            mum.b(messageDigest);
        }
        this.h.b(messageDigest);
        f2c<Class<?>, byte[]> f2c = j;
        Class<?> cls = this.g;
        byte[] a2 = f2c.a(cls);
        if (a2 == null) {
            a2 = cls.getName().getBytes(heb.f5032a);
            f2c.d(cls, a2);
        }
        messageDigest.update(a2);
        k61.put(bArr);
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        cxi cxi;
        if (!(obj instanceof cxi) || this.f != (cxi = (cxi) obj).f || this.e != cxi.e || !l9n.b(this.i, cxi.i) || !this.g.equals(cxi.g) || !this.c.equals(cxi.c) || !this.d.equals(cxi.d) || !this.h.equals(cxi.h)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        int hashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        mum<?> mum = this.i;
        if (mum != null) {
            hashCode = (hashCode * 31) + mum.hashCode();
        }
        int hashCode2 = this.g.hashCode();
        return this.h.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
