package com.oplus.aiunit.vision;

import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimerShaftConfig.kt */
/* loaded from: classes8.dex */
public final class tld {

    /* renamed from: a  reason: collision with root package name */
    public final String f10403a;
    public final int b;
    public final int c = 3;

    public tld(String str, int i) {
        Intrinsics.checkNotNullParameter(str, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        this.f10403a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tld)) {
            return false;
        }
        tld tld = (tld) obj;
        if (Intrinsics.areEqual(this.f10403a, tld.f10403a) && this.b == tld.b && this.c == tld.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, this.f10403a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(album=");
        sb.append(this.f10403a);
        sb.append(", firstApiLevel=");
        sb.append(this.b);
        sb.append(", mediaType=");
        return kj1.a(sb, this.c, ')');
    }
}
