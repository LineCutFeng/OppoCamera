package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.components.ExportType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportManager.kt */
/* loaded from: classes8.dex */
public final class xh7 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12120a;
    public final int b;
    public final oic c;
    public final ExportPixelFormat e;
    public final ExportPixelFormat f;
    public final int g;
    public final Configs.AudioChannelLayout h;
    public final Configs.AudioBitDepth i;
    public final h06 j;
    public final Uri k;
    public final ehm l;
    public final ExportType m;
    public final boolean o;
    public final boolean p;
    public final float q;
    public final qyc r;
    public final int d = 0;
    public final xi7 n = null;

    public xh7(int i, int i2, oic oic, ExportPixelFormat exportPixelFormat, ExportPixelFormat exportPixelFormat2, int i3, Configs.AudioChannelLayout audioChannelLayout, Configs.AudioBitDepth audioBitDepth, h06 h06, Uri uri, ehm ehm, ExportType exportType, boolean z, boolean z2, float f, qyc qyc) {
        Intrinsics.checkNotNullParameter(exportPixelFormat, "exportImageSdrPixelFormat");
        Intrinsics.checkNotNullParameter(exportPixelFormat2, "exportImageGainmapPixelFormat");
        Intrinsics.checkNotNullParameter(audioChannelLayout, "exportAudioChannelLayout");
        Intrinsics.checkNotNullParameter(audioBitDepth, "exportAudioBitDepth");
        Intrinsics.checkNotNullParameter(h06, "exportDynamicRangeTransformDataProvider");
        Intrinsics.checkNotNullParameter(uri, "exportDestination");
        Intrinsics.checkNotNullParameter(ehm, "exportDuration");
        Intrinsics.checkNotNullParameter(exportType, "exportType");
        Intrinsics.checkNotNullParameter(qyc, "exportMetadata");
        this.f12120a = i;
        this.b = i2;
        this.c = oic;
        this.e = exportPixelFormat;
        this.f = exportPixelFormat2;
        this.g = i3;
        this.h = audioChannelLayout;
        this.i = audioBitDepth;
        this.j = h06;
        this.k = uri;
        this.l = ehm;
        this.m = exportType;
        this.o = z;
        this.p = z2;
        this.q = f;
        this.r = qyc;
    }

    public final boolean equals(Object obj) {
        xh7 xh7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof xh7) && this.f12120a == (xh7 = (xh7) obj).f12120a && this.b == xh7.b && Intrinsics.areEqual(this.c, xh7.c) && this.d == xh7.d && this.e == xh7.e && this.f == xh7.f && this.g == xh7.g && this.h == xh7.h && this.i == xh7.i && Intrinsics.areEqual(this.j, xh7.j) && Intrinsics.areEqual(this.k, xh7.k) && Intrinsics.areEqual(this.l, xh7.l) && this.m == xh7.m && Intrinsics.areEqual(this.n, xh7.n) && this.o == xh7.o && this.p == xh7.p && Float.compare(this.q, xh7.q) == 0 && Intrinsics.areEqual(this.r, xh7.r)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f12120a) * 31, 31);
        int i2 = 0;
        oic oic = this.c;
        if (oic == null) {
            i = 0;
        } else {
            i = oic.hashCode();
        }
        int a3 = l65.a(this.d, (a2 + i) * 31, 31);
        int a4 = l65.a(this.g, (this.f.hashCode() + ((this.e.hashCode() + a3) * 31)) * 31, 31);
        int hashCode = this.i.hashCode();
        int hashCode2 = this.j.hashCode();
        int hashCode3 = this.k.hashCode();
        int hashCode4 = (this.m.hashCode() + ((this.l.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.h.hashCode() + a4) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        xi7 xi7 = this.n;
        if (xi7 != null) {
            i2 = xi7.hashCode();
        }
        return this.r.hashCode() + ym4.a(this.q, rd5.a(this.p, rd5.a(this.o, (hashCode4 + i2) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ExportConfigOptions(exportVideoFrameRate=" + this.f12120a + ", exportVideoBitrate=" + this.b + ", exportVideoEncoder=" + this.c + ", exportVideoRotate=" + this.d + ", exportImageSdrPixelFormat=" + this.e + ", exportImageGainmapPixelFormat=" + this.f + ", exportAudioSampleRate=" + this.g + ", exportAudioChannelLayout=" + this.h + ", exportAudioBitDepth=" + this.i + ", exportDynamicRangeTransformDataProvider=" + this.j + ", exportDestination=" + this.k + ", exportDuration=" + this.l + ", exportType=" + this.m + ", exportReply=" + this.n + ", exportEnableImageHdr=" + this.o + ", exportEnableVideoHdr=" + this.p + ", exportGainmapScale=" + this.q + ", exportMetadata=" + this.r + ")";
    }
}
