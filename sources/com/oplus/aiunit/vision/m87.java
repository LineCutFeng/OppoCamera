package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: EngineKey.java */
/* loaded from: classes5.dex */
public final class m87 implements heb {
    public final Object b;
    public final int c;
    public final int d;
    public final Class<?> e;
    public final Class<?> f;
    public final heb g;
    public final Map<Class<?>, mum<?>> h;
    public final uie i;
    public int j;

    public m87(Object obj, heb heb, int i, int i2, CachedHashCodeArrayMap cachedHashCodeArrayMap, Class cls, Class cls2, uie uie) {
        im5.b(obj);
        this.b = obj;
        if (heb != null) {
            this.g = heb;
            this.c = i;
            this.d = i2;
            im5.b(cachedHashCodeArrayMap);
            this.h = cachedHashCodeArrayMap;
            if (cls != null) {
                this.e = cls;
                if (cls2 != null) {
                    this.f = cls2;
                    im5.b(uie);
                    this.i = uie;
                    return;
                }
                throw new NullPointerException("Transcode class must not be null");
            }
            throw new NullPointerException("Resource class must not be null");
        }
        throw new NullPointerException("Signature must not be null");
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (!(obj instanceof m87)) {
            return false;
        }
        m87 m87 = (m87) obj;
        if (!this.b.equals(m87.b) || !this.g.equals(m87.g) || this.d != m87.d || this.c != m87.c || !this.h.equals(m87.h) || !this.e.equals(m87.e) || !this.f.equals(m87.f) || !this.i.equals(m87.i)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        if (this.j == 0) {
            int hashCode = this.b.hashCode();
            this.j = hashCode;
            int hashCode2 = ((((this.g.hashCode() + (hashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = hashCode2;
            int hashCode3 = this.h.hashCode() + (hashCode2 * 31);
            this.j = hashCode3;
            int hashCode4 = this.e.hashCode() + (hashCode3 * 31);
            this.j = hashCode4;
            int hashCode5 = this.f.hashCode() + (hashCode4 * 31);
            this.j = hashCode5;
            this.j = this.i.hashCode() + (hashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
