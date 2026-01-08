package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: classes5.dex */
public final class m35 implements heb {
    public final heb b;
    public final heb c;

    public m35(heb heb, heb heb2) {
        this.b = heb;
        this.c = heb2;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (!(obj instanceof m35)) {
            return false;
        }
        m35 m35 = (m35) obj;
        if (!this.b.equals(m35.b) || !this.c.equals(m35.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
