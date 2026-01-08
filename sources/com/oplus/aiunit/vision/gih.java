package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageDataSource.kt */
/* loaded from: classes8.dex */
public final class gih implements vhh {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4595a;
    public final Uri b;
    public final int c;
    public final uih d;
    public final boolean e;
    public final Uri f;
    public final Uri g;
    public final Uri h;
    public final Uri i;

    public gih(boolean z, Uri uri, int i, uih uih, boolean z2, Uri uri2, Uri uri3, Uri uri4, Uri uri5) {
        Intrinsics.checkNotNullParameter(uri, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(uih, "popoutOutput");
        Intrinsics.checkNotNullParameter(uri2, "extractCover");
        Intrinsics.checkNotNullParameter(uri3, "extractContent");
        Intrinsics.checkNotNullParameter(uri4, "popoutCover");
        Intrinsics.checkNotNullParameter(uri5, "popoutContent");
        this.f4595a = z;
        this.b = uri;
        this.c = i;
        this.d = uih;
        this.e = z2;
        this.f = uri2;
        this.g = uri3;
        this.h = uri4;
        this.i = uri5;
    }

    public static gih f(gih gih, boolean z, int i, boolean z2, int i2) {
        Uri uri;
        uih uih;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        Uri uri5;
        if ((i2 & 1) != 0) {
            z = gih.f4595a;
        }
        if ((i2 & 2) != 0) {
            uri = gih.b;
        } else {
            uri = null;
        }
        if ((i2 & 4) != 0) {
            i = gih.c;
        }
        if ((i2 & 8) != 0) {
            uih = gih.d;
        } else {
            uih = null;
        }
        if ((i2 & 16) != 0) {
            z2 = gih.e;
        }
        if ((i2 & 32) != 0) {
            uri2 = gih.f;
        } else {
            uri2 = null;
        }
        if ((i2 & 64) != 0) {
            uri3 = gih.g;
        } else {
            uri3 = null;
        }
        if ((i2 & 128) != 0) {
            uri4 = gih.h;
        } else {
            uri4 = null;
        }
        if ((i2 & 256) != 0) {
            uri5 = gih.i;
        } else {
            uri5 = null;
        }
        gih.getClass();
        Intrinsics.checkNotNullParameter(uri, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(uih, "popoutOutput");
        Intrinsics.checkNotNullParameter(uri2, "extractCover");
        Intrinsics.checkNotNullParameter(uri3, "extractContent");
        Intrinsics.checkNotNullParameter(uri4, "popoutCover");
        Intrinsics.checkNotNullParameter(uri5, "popoutContent");
        return new gih(z, uri, i, uih, z2, uri2, uri3, uri4, uri5);
    }

    @Override // com.oplus.aiunit.vision.vhh
    public final Uri a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.vhh
    public final boolean b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.vhh
    public final boolean c() {
        return this.f4595a;
    }

    @Override // com.oplus.aiunit.vision.vhh
    public final uih d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.vhh
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        gih gih;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof gih) && this.f4595a == (gih = (gih) obj).f4595a && Intrinsics.areEqual(this.b, gih.b) && this.c == gih.c && Intrinsics.areEqual(this.d, gih.d) && this.e == gih.e && Intrinsics.areEqual(this.f, gih.f) && Intrinsics.areEqual(this.g, gih.g) && Intrinsics.areEqual(this.h, gih.h) && Intrinsics.areEqual(this.i, gih.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int a2 = l65.a(this.c, (hashCode + (Boolean.hashCode(this.f4595a) * 31)) * 31, 31);
        int a3 = rd5.a(this.e, (this.d.hashCode() + a2) * 31, 31);
        int hashCode2 = this.g.hashCode();
        int hashCode3 = this.h.hashCode();
        return this.i.hashCode() + ((hashCode3 + ((hashCode2 + ((this.f.hashCode() + a3) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PopoutLivePhotoArtifact(isEnablePopout=" + this.f4595a + ", src=" + this.b + ", assetSlot=" + this.c + ", popoutOutput=" + this.d + ", isDisposed=" + this.e + ", extractCover=" + this.f + ", extractContent=" + this.g + ", popoutCover=" + this.h + ", popoutContent=" + this.i + ')';
    }
}
