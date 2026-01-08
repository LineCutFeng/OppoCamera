package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaIdEntry.kt */
/* loaded from: classes8.dex */
public class jlc implements Comparable<jlc> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f5943a;
    @JvmField
    public int b;
    @JvmField
    public int c;
    @JvmField
    public long d;
    @JvmField
    public long e;
    @JvmField
    public String f;
    @JvmField
    public String g;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(jlc jlc) {
        float f;
        jlc jlc2 = jlc;
        Intrinsics.checkNotNullParameter(jlc2, TrackHelper.KEY_ENTRY);
        long j = this.d;
        long j2 = jlc2.d;
        if (j != j2) {
            f = Math.signum((float) (j - j2));
        } else {
            f = Math.signum((float) (this.b - jlc2.b));
        }
        return -((int) f);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof jlc) || this.b != ((jlc) obj).b) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        long j = this.d;
        return ((this.b + 31) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("MediaIdEntry{mMediaId=");
        sb.append(this.f5943a);
        sb.append("mGalleryId=");
        sb.append(this.b);
        sb.append(", mMediaType=");
        sb.append(this.c);
        sb.append(", mDateTaken=");
        sb.append(this.d);
        sb.append(", mYear='");
        sb.append(this.f);
        sb.append("', mMonth='");
        return vdo.a(sb, this.g, "'}");
    }
}
