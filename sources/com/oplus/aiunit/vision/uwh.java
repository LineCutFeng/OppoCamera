package com.oplus.aiunit.vision;

import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyPersonalInfoHelper.kt */
/* loaded from: classes9.dex */
public final class uwh {

    /* renamed from: a  reason: collision with root package name */
    public final String f11007a;
    public final String b;
    public final String c;

    public uwh(String str, String str2, String str3) {
        cx7.a(str, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, str2, "time", str3, "value");
        this.f11007a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uwh)) {
            return false;
        }
        uwh uwh = (uwh) obj;
        if (Intrinsics.areEqual(this.f11007a, uwh.f11007a) && Intrinsics.areEqual(this.b, uwh.b) && Intrinsics.areEqual(this.c, uwh.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f11007a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyDetailData(date=");
        sb.append(this.f11007a);
        sb.append(", time=");
        sb.append(this.b);
        sb.append(", value=");
        return q15.a(sb, this.c, ')');
    }

    public uwh() {
        this("", "", "");
    }
}
