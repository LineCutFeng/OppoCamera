package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.tyk;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaDetailsExtractor.kt */
/* loaded from: classes10.dex */
public final class wjc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11720a;
    public final Uri b;
    public final ParcelFileDescriptor c;
    public final List<MediaFormat> d;
    public final tyk.a e;
    public int f;
    public int g;
    public int h;
    public final omc i;
    public final int j;
    public final int k;
    public long l;
    public final int m;
    public int n;
    public int o;
    public int p;
    public String q;
    public String r;

    public wjc() {
        throw null;
    }

    public wjc(Context context, Uri uri) {
        List<MediaFormat> emptyList = CollectionsKt.emptyList();
        omc omc = new omc();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(emptyList, "formats");
        Intrinsics.checkNotNullParameter(omc, "frameRate");
        Intrinsics.checkNotNullParameter(VideoUtils.VIDEO_UNSPECIFIED, "videoCodecType");
        Intrinsics.checkNotNullParameter(VideoUtils.AUDIO_UNSPECIFIED, "audioCodecType");
        this.f11720a = context;
        this.b = uri;
        this.c = null;
        this.d = emptyList;
        this.e = null;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = omc;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = VideoUtils.VIDEO_UNSPECIFIED;
        this.r = VideoUtils.AUDIO_UNSPECIFIED;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wjc)) {
            return false;
        }
        wjc wjc = (wjc) obj;
        if (Intrinsics.areEqual(this.f11720a, wjc.f11720a) && Intrinsics.areEqual(this.b, wjc.b) && Intrinsics.areEqual(this.c, wjc.c) && Intrinsics.areEqual(this.d, wjc.d) && Intrinsics.areEqual(this.e, wjc.e) && this.f == wjc.f && this.g == wjc.g && this.h == wjc.h && Intrinsics.areEqual(this.i, wjc.i) && this.j == wjc.j && this.k == wjc.k && this.l == wjc.l && this.m == wjc.m && this.n == wjc.n && this.o == wjc.o && this.p == wjc.p && Intrinsics.areEqual(this.q, wjc.q) && Intrinsics.areEqual(this.r, wjc.r)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f11720a.hashCode() * 31;
        int i3 = 0;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        ParcelFileDescriptor parcelFileDescriptor = this.c;
        if (parcelFileDescriptor == null) {
            i2 = 0;
        } else {
            i2 = parcelFileDescriptor.hashCode();
        }
        int a2 = ra3.a(this.d, (i4 + i2) * 31, 31);
        tyk.a aVar = this.e;
        if (aVar != null) {
            i3 = aVar.hashCode();
        }
        return this.r.hashCode() + nl.b(this.q, l65.a(this.p, l65.a(this.o, l65.a(this.n, l65.a(this.m, u8b.a(this.l, l65.a(this.k, l65.a(this.j, (this.i.hashCode() + l65.a(this.h, l65.a(this.g, l65.a(this.f, (a2 + i3) * 31, 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaDetails(context=");
        sb.append(this.f11720a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", fileDescriptor=");
        sb.append(this.c);
        sb.append(", formats=");
        sb.append(this.d);
        sb.append(", slowMotionInfo=");
        sb.append(this.e);
        sb.append(", videoWidth=");
        sb.append(this.f);
        sb.append(", videoHeight=");
        sb.append(this.g);
        sb.append(", videoOrientation=");
        sb.append(this.h);
        sb.append(", frameRate=");
        sb.append(this.i);
        sb.append(", audioChannel=");
        sb.append(this.j);
        sb.append(", sampleRate=");
        sb.append(this.k);
        sb.append(", duration=");
        sb.append(this.l);
        sb.append(", videoType=");
        sb.append(this.m);
        sb.append(", videoBitRate=");
        sb.append(this.n);
        sb.append(", audioBitRate=");
        sb.append(this.o);
        sb.append(", channel=");
        sb.append(this.p);
        sb.append(", videoCodecType=");
        sb.append(this.q);
        sb.append(", audioCodecType=");
        return q15.a(sb, this.r, ')');
    }
}
