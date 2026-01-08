package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadData.kt */
/* loaded from: classes8.dex */
public final class rs5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9597a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final String j;
    public final boolean k;
    public DownloadSpec l;
    public final TransferPriority m;

    public rs5(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, long j, String str5, boolean z, DownloadSpec downloadSpec, TransferPriority transferPriority) {
        Intrinsics.checkNotNullParameter(str, "metadataId");
        Intrinsics.checkNotNullParameter(str2, "cloudFileId");
        Intrinsics.checkNotNullParameter(str3, "filePath");
        Intrinsics.checkNotNullParameter(str4, "fileMd5");
        Intrinsics.checkNotNullParameter(str5, "mimeType");
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        Intrinsics.checkNotNullParameter(transferPriority, "transferPriority");
        this.f9597a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = j;
        this.j = str5;
        this.k = z;
        this.l = downloadSpec;
        this.m = transferPriority;
    }

    public final boolean equals(Object obj) {
        rs5 rs5;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rs5) && this.f9597a == (rs5 = (rs5) obj).f9597a && Intrinsics.areEqual(this.b, rs5.b) && Intrinsics.areEqual(this.c, rs5.c) && Intrinsics.areEqual(this.d, rs5.d) && Intrinsics.areEqual(this.e, rs5.e) && this.f == rs5.f && this.g == rs5.g && this.h == rs5.h && this.i == rs5.i && Intrinsics.areEqual(this.j, rs5.j) && this.k == rs5.k && this.l == rs5.l && this.m == rs5.m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.k, nl.b(this.j, u8b.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, Integer.hashCode(this.f9597a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        return this.m.hashCode() + ((this.l.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "DownloadData(itemId=" + this.f9597a + ", metadataId=" + this.b + ", cloudFileId=" + this.c + ", filePath=" + this.d + ", fileMd5=" + this.e + ", width=" + this.f + ", height=" + this.g + ", mediaType=" + this.h + ", size=" + this.i + ", mimeType=" + this.j + ", isSupportCompressed=" + this.k + ", downloadSpec=" + this.l + ", transferPriority=" + this.m + ')';
    }
}
