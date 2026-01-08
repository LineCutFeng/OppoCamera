package com.oplus.aiunit.vision;

import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: SeniorSelectTimeNode.kt */
/* loaded from: classes9.dex */
public final class cyj {
    public static final String[] d = {"day", "count(DISTINCT similar_group_id)"};
    public static final String[] e = {"day", "count(*)"};

    /* renamed from: a  reason: collision with root package name */
    public final String f3046a;
    public final IntRange b;
    public final int c;

    public cyj(String str, IntRange intRange, int i) {
        Intrinsics.checkNotNullParameter(str, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        this.f3046a = str;
        this.b = intRange;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cyj)) {
            return false;
        }
        cyj cyj = (cyj) obj;
        if (Intrinsics.areEqual(this.f3046a, cyj.f3046a) && Intrinsics.areEqual(this.b, cyj.b) && this.c == cyj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.c) + ((hashCode + (this.f3046a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[date='");
        sb.append(this.f3046a);
        sb.append("', itemRange=");
        sb.append(this.b);
        sb.append(", count=");
        return kj1.a(sb, this.c, ']');
    }
}
