package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoEnterHdrImageArgument.kt */
/* loaded from: classes8.dex */
public final class wrf {

    /* renamed from: a  reason: collision with root package name */
    public final int f11826a;
    public final rba b;
    public final Integer c;

    public wrf(int i, up9 up9, Integer num) {
        Intrinsics.checkNotNullParameter(up9, "hdrImageContent");
        this.f11826a = i;
        this.b = up9;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        wrf wrf;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wrf) && this.f11826a == (wrf = (wrf) obj).f11826a && Intrinsics.areEqual(this.b, wrf.b) && Intrinsics.areEqual(this.c, wrf.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (Integer.hashCode(this.f11826a) * 31)) * 31;
        Integer num = this.c;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoEnterHdrImageArgument(mediaId=");
        sb.append(this.f11826a);
        sb.append(", hdrImageContent=");
        sb.append(this.b);
        sb.append(", originRotation=");
        return wr3.b(sb, this.c, ')');
    }
}
