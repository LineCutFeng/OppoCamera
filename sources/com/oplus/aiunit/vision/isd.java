package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: ObjectKey.java */
/* loaded from: classes5.dex */
public final class isd implements heb {
    public final Object b;

    public isd(@NonNull Object obj) {
        im5.b(obj);
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(heb.f5032a));
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (obj instanceof isd) {
            return this.b.equals(((isd) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return hsd.a(new StringBuilder("ObjectKey{object="), this.b, '}');
    }
}
