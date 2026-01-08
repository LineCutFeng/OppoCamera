package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Objects;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesMediaIdEntry.kt */
/* loaded from: classes7.dex */
public final class xt0 implements Comparable<xt0> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f12256a;
    @JvmField
    public int b;
    @JvmField
    public int c;
    @JvmField
    public long d;
    @JvmField
    public int e;
    @JvmField
    public String f;
    @JvmField
    public String g;
    @JvmField
    public float h;
    @JvmField
    public float i;
    @JvmField
    public float j;
    @JvmField
    public int k;
    @JvmField
    public int l;

    public xt0() {
        this(0, 0, 0.0f, 0.0f, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
    }

    /* renamed from: a */
    public final int compareTo(xt0 xt0) {
        boolean z;
        float f;
        Intrinsics.checkNotNullParameter(xt0, "other");
        float f2 = this.i;
        float f3 = xt0.i;
        if (f2 == f3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            long j = this.d;
            long j2 = xt0.d;
            if (j != j2) {
                f = Math.signum((float) (j - j2));
            } else {
                f = Math.signum((float) (this.b - xt0.b));
            }
            return -((int) f);
        } else if (f2 > f3) {
            return -1;
        } else {
            return 1;
        }
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (!(obj instanceof xt0) || this.f12256a != ((xt0) obj).f12256a) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f12256a), Long.valueOf(this.d));
    }

    @Override // java.lang.Object
    @NonNull
    public final String toString() {
        int i = this.f12256a;
        int i2 = this.b;
        int i3 = this.c;
        long j = this.d;
        String str = this.f;
        String str2 = this.g;
        float f = this.h;
        float f2 = this.i;
        int i4 = this.k;
        StringBuilder a2 = bl2.a("AndesMediaIdEntry{galleryId=", i, ", mediaId=", i2, ", mediaType=");
        a2.append(i3);
        a2.append(", dateTaken=");
        a2.append(j);
        ydo.a(a2, ", year='", str, "', month='", str2);
        a2.append("', searchScore=");
        a2.append(f);
        a2.append(", relevanceScore=");
        a2.append(f2);
        a2.append(", groupId='");
        a2.append(i4);
        a2.append("'}");
        return a2.toString();
    }

    public xt0(int i, int i2, float f, float f2, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        int i4 = (i3 & 16) != 0 ? -1 : 0;
        f = (i3 & 128) != 0 ? 0.0f : f;
        f2 = (i3 & 256) != 0 ? 0.0f : f2;
        int i5 = (i3 & 2048) != 0 ? 1 : 0;
        this.f12256a = i;
        this.b = 0;
        this.c = i2;
        this.d = 0;
        this.e = i4;
        this.f = null;
        this.g = null;
        this.h = f;
        this.i = f2;
        this.j = 0.0f;
        this.k = 0;
        this.l = i5;
    }
}
