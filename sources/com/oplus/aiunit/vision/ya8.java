package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.workflow.ExportMediaType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderInfo.kt */
/* loaded from: classes8.dex */
public final class ya8 {

    /* renamed from: a  reason: collision with root package name */
    public final ehm f12466a;
    public final ehm b;
    public final ehm c;
    public final kbh d;
    public final ExportMediaType e;
    public final int f;
    public final int g;

    public ya8(ghm ghm, ghm ghm2, ghm ghm3, kbh kbh, ExportMediaType exportMediaType, int i, int i2) {
        Intrinsics.checkNotNullParameter(ghm, "duration");
        Intrinsics.checkNotNullParameter(ghm2, "audioDuration");
        Intrinsics.checkNotNullParameter(ghm3, "videoDuration");
        Intrinsics.checkNotNullParameter(kbh, "playback");
        Intrinsics.checkNotNullParameter(exportMediaType, "mediaType");
        this.f12466a = ghm;
        this.b = ghm2;
        this.c = ghm3;
        this.d = kbh;
        this.e = exportMediaType;
        this.f = i;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya8)) {
            return false;
        }
        ya8 ya8 = (ya8) obj;
        if (Intrinsics.areEqual(this.f12466a, ya8.f12466a) && Intrinsics.areEqual(this.b, ya8.b) && Intrinsics.areEqual(this.c, ya8.c) && Intrinsics.areEqual(this.d, ya8.d) && this.e == ya8.e && this.f == ya8.f && this.g == ya8.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int hashCode4 = this.e.hashCode();
        return Integer.hashCode(this.g) + l65.a(this.f, (hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f12466a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameProviderInfo(duration=");
        sb.append(this.f12466a);
        sb.append(", audioDuration=");
        sb.append(this.b);
        sb.append(", videoDuration=");
        sb.append(this.c);
        sb.append(", playback=");
        sb.append(this.d);
        sb.append(", mediaType=");
        sb.append(this.e);
        sb.append(", assetIndex=");
        sb.append(this.f);
        sb.append(", assetHashCode=");
        return cic.a(sb, this.g, ")");
    }
}
