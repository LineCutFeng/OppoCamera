package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.sg2;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportOptions.kt */
/* loaded from: classes8.dex */
public final class qi7 {
    public static final h3b l = new h3b(3840, 2160);
    public static final h3b m = new h3b(7680, 4320);

    /* renamed from: a  reason: collision with root package name */
    public final ExportMediaType f9001a;
    public final ehm b;
    public final Uri c;
    public final float d;
    public final int e;
    public final h3b f;
    public final h3b g;
    public final ExportPixelFormat h;
    public final ExportPixelFormat i;
    public final j73 j;
    public final om7 k;

    public qi7(ExportMediaType exportMediaType, Uri uri, h3b h3b, h3b h3b2, ExportPixelFormat exportPixelFormat, ExportPixelFormat exportPixelFormat2, a94 a94, e94 e94, int i) {
        ehm.c cVar;
        exportMediaType = (i & 1) != 0 ? ExportMediaType.AUTO : exportMediaType;
        if ((i & 2) != 0) {
            cVar = ehm.c.f3696a;
        } else {
            cVar = null;
        }
        exportPixelFormat = (i & 128) != 0 ? ExportPixelFormat.ARGB_8888 : exportPixelFormat;
        exportPixelFormat2 = (i & 256) != 0 ? ExportPixelFormat.ARGB_8888 : exportPixelFormat2;
        j73 j73 = (i & 512) != 0 ? qg2.f8978a : a94;
        om7 om7 = (i & 1024) != 0 ? sg2.a.f9916a : e94;
        Intrinsics.checkNotNullParameter(exportMediaType, "exportMediaType");
        Intrinsics.checkNotNullParameter(cVar, "exportDuration");
        Intrinsics.checkNotNullParameter(uri, "exportDestination");
        Intrinsics.checkNotNullParameter(h3b, "exportVideoResolution");
        Intrinsics.checkNotNullParameter(h3b2, "exportImageResolution");
        Intrinsics.checkNotNullParameter(exportPixelFormat, "exportImageSdrPixelFormat");
        Intrinsics.checkNotNullParameter(exportPixelFormat2, "exportImageGainmapPixelFormat");
        Intrinsics.checkNotNullParameter(j73, "exportCascadeSpecificationStrategy");
        Intrinsics.checkNotNullParameter(om7, "exportExtremeRatioStrategy");
        this.f9001a = exportMediaType;
        this.b = cVar;
        this.c = uri;
        this.d = 0.5f;
        this.e = 30;
        this.f = h3b;
        this.g = h3b2;
        this.h = exportPixelFormat;
        this.i = exportPixelFormat2;
        this.j = j73;
        this.k = om7;
    }

    public final boolean equals(Object obj) {
        qi7 qi7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qi7) && this.f9001a == (qi7 = (qi7) obj).f9001a && Intrinsics.areEqual(this.b, qi7.b) && Intrinsics.areEqual(this.c, qi7.c) && Float.compare(this.d, qi7.d) == 0 && this.e == qi7.e && Intrinsics.areEqual(this.f, qi7.f) && Intrinsics.areEqual(this.g, qi7.g) && this.h == qi7.h && this.i == qi7.i && Intrinsics.areEqual(this.j, qi7.j) && Intrinsics.areEqual(this.k, qi7.k)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int a2 = l65.a(this.e, ym4.a(this.d, (hashCode2 + ((hashCode + (this.f9001a.hashCode() * 31)) * 31)) * 31, 31), 31);
        int hashCode3 = this.g.hashCode();
        int hashCode4 = this.h.hashCode();
        int hashCode5 = this.i.hashCode();
        int hashCode6 = this.j.hashCode();
        return this.k.hashCode() + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((this.f.hashCode() + a2) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExportOptions(exportMediaType=" + this.f9001a + ", exportDuration=" + this.b + ", exportDestination=" + this.c + ", exportGainmapScale=" + this.d + ", exportVideoFrameRate=" + this.e + ", exportVideoResolution=" + this.f + ", exportImageResolution=" + this.g + ", exportImageSdrPixelFormat=" + this.h + ", exportImageGainmapPixelFormat=" + this.i + ", exportCascadeSpecificationStrategy=" + this.j + ", exportExtremeRatioStrategy=" + this.k + ")";
    }
}
