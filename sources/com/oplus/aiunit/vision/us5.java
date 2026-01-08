package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadFileInfo.kt */
/* loaded from: classes9.dex */
public final class us5 {

    /* renamed from: a  reason: collision with root package name */
    public DownloadSpec f10956a;
    public final String b;
    public long c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final cu5 h;
    public int i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;
    public final a n;

    public us5() {
        this(null, null, 0, null, null, 0, 0, 0, 0, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return false;
        }
        us5 us5 = (us5) obj;
        if (this.f10956a == us5.f10956a && Intrinsics.areEqual(this.b, us5.b) && this.c == us5.c && Intrinsics.areEqual(this.d, us5.d) && Intrinsics.areEqual(this.e, us5.e) && this.f == us5.f && this.g == us5.g && Intrinsics.areEqual(this.h, us5.h) && this.i == us5.i && this.j == us5.j && this.k == us5.k && this.l == us5.l && this.m == us5.m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f10956a.hashCode() * 31;
        int i3 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = u8b.a(this.c, (hashCode + i) * 31, 31);
        String str2 = this.d;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        String str3 = this.e;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return Integer.hashCode(this.m) + l65.a(this.l, l65.a(this.k, u8b.a(this.j, l65.a(this.i, (this.h.hashCode() + l65.a(this.g, l65.a(this.f, (i4 + i3) * 31, 31), 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadFileInfo(downloadSpec=");
        sb.append(this.f10956a);
        sb.append(", filePath=");
        sb.append(this.b);
        sb.append(", cloudSize=");
        sb.append(this.c);
        sb.append(", fileId=");
        sb.append(this.d);
        sb.append(", fileMD5=");
        sb.append(this.e);
        sb.append(", localId=");
        sb.append(this.f);
        sb.append(", mediaType=");
        sb.append(this.g);
        sb.append(", downloadedFileInfo=");
        sb.append(this.h);
        sb.append(", result=");
        sb.append(this.i);
        sb.append(", fileSyncTime=");
        sb.append(this.j);
        sb.append(", fileSyncCount=");
        sb.append(this.k);
        sb.append(", width=");
        sb.append(this.l);
        sb.append(", height=");
        return kj1.a(sb, this.m, ')');
    }

    public us5(DownloadSpec downloadSpec, String str, long j, String str2, String str3, int i, int i2, int i3, int i4, int i5) {
        DownloadSpec downloadSpec2 = (i5 & 1) != 0 ? DownloadSpec.ORIGIN : downloadSpec;
        cu5 cu5 = null;
        String str4 = (i5 & 2) != 0 ? null : str;
        long j2 = (i5 & 4) != 0 ? 0 : j;
        String str5 = (i5 & 8) != 0 ? null : str2;
        String str6 = (i5 & 16) != 0 ? null : str3;
        int i6 = (i5 & 32) != 0 ? 0 : i;
        int i7 = (i5 & 64) != 0 ? 1 : i2;
        cu5 = (i5 & 128) != 0 ? new cu5(0) : cu5;
        int i8 = (i5 & 2048) != 0 ? 0 : i3;
        int i9 = (i5 & 4096) != 0 ? 0 : i4;
        Intrinsics.checkNotNullParameter(downloadSpec2, "downloadSpec");
        Intrinsics.checkNotNullParameter(cu5, "downloadedFileInfo");
        this.f10956a = downloadSpec2;
        this.b = str4;
        this.c = j2;
        this.d = str5;
        this.e = str6;
        this.f = i6;
        this.g = i7;
        this.h = cu5;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = i8;
        this.m = i9;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public us5(a aVar, DownloadSpec downloadSpec) {
        this(downloadSpec, aVar.F, aVar.i(), aVar.k, aVar.s, aVar.D, aVar.t, aVar.j(), aVar.g(), VideoUtils.VIDEO_RESOLUTION_1920);
        Intrinsics.checkNotNullParameter(aVar, "imageFile");
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        this.n = aVar;
    }
}
