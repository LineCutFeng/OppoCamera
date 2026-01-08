package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorErrorTrackHelper.kt */
/* loaded from: classes10.dex */
public final class z26 {
    @SerializedName("wh")

    /* renamed from: a  reason: collision with root package name */
    private String f12815a;
    @SerializedName("format")
    private String b;
    @SerializedName("path")
    private String c;
    @SerializedName("datataken")
    private String d;
    @SerializedName(FFmpegMediaMetadataRetriever.METADATA_KEY_FILESIZE)
    private String e;

    public z26() {
        this(0);
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f12815a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z26)) {
            return false;
        }
        z26 z26 = (z26) obj;
        if (Intrinsics.areEqual(this.f12815a, z26.f12815a) && Intrinsics.areEqual(this.b, z26.b) && Intrinsics.areEqual(this.c, z26.c) && Intrinsics.areEqual(this.d, z26.d) && Intrinsics.areEqual(this.e, z26.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f12815a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditPhoneInfo(wh=");
        sb.append(this.f12815a);
        sb.append(", format=");
        sb.append(this.b);
        sb.append(", path=");
        sb.append(this.c);
        sb.append(", datataken=");
        sb.append(this.d);
        sb.append(", filesize=");
        return q15.a(sb, this.e, ')');
    }

    public z26(int i) {
        Intrinsics.checkNotNullParameter("", "wh");
        Intrinsics.checkNotNullParameter("", "format");
        Intrinsics.checkNotNullParameter("", "path");
        Intrinsics.checkNotNullParameter("", "datataken");
        Intrinsics.checkNotNullParameter("", FFmpegMediaMetadataRetriever.METADATA_KEY_FILESIZE);
        this.f12815a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
    }
}
