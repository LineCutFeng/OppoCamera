package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class opd {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f8155a;
    public final wod b;
    public final npd c;
    public final Uri d;
    public final wod e;
    public final npd f;
    public final boolean g;
    public final boolean h;

    public opd(Uri uri, wod wod, npd npd, Uri uri2, xod xod, npd npd2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uri2, "oliveUri");
        Intrinsics.checkNotNullParameter(xod, "oLiveDecode");
        Intrinsics.checkNotNullParameter(npd2, "oLivePhoto");
        this.f8155a = uri;
        this.b = wod;
        this.c = npd;
        this.d = uri2;
        this.e = xod;
        this.f = npd2;
        this.g = z;
        this.h = z2;
    }

    public final boolean a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opd)) {
            return false;
        }
        opd opd = (opd) obj;
        if (Intrinsics.areEqual(this.f8155a, opd.f8155a) && Intrinsics.areEqual(this.b, opd.b) && Intrinsics.areEqual(this.c, opd.c) && Intrinsics.areEqual(this.d, opd.d) && Intrinsics.areEqual(this.e, opd.e) && Intrinsics.areEqual(this.f, opd.f) && this.g == opd.g && this.h == opd.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Uri uri = this.f8155a;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int i4 = i * 31;
        wod wod = this.b;
        if (wod == null) {
            i2 = 0;
        } else {
            i2 = wod.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        npd npd = this.c;
        if (npd != null) {
            i3 = npd.hashCode();
        }
        int hashCode = this.d.hashCode();
        int hashCode2 = this.e.hashCode();
        return Boolean.hashCode(this.h) + rd5.a(this.g, (this.f.hashCode() + ((hashCode2 + ((hashCode + ((i5 + i3) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OLivePhotoDataSource(originalOliveUri=");
        sb.append(this.f8155a);
        sb.append(", originalOLiveDecode=");
        sb.append(this.b);
        sb.append(", originalOLivePhoto=");
        sb.append(this.c);
        sb.append(", oliveUri=");
        sb.append(this.d);
        sb.append(", oLiveDecode=");
        sb.append(this.e);
        sb.append(", oLivePhoto=");
        sb.append(this.f);
        sb.append(", hasSupportRestoreOriginalExt=");
        sb.append(this.g);
        sb.append(", isSlowVideo=");
        return lg2.c(sb, this.h, ')');
    }
}
