package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageDataSource.kt */
/* loaded from: classes8.dex */
public final class eih implements vhh {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3701a;
    public final Uri b;
    public final int c;
    public final uih d;
    public final boolean e;
    public final Uri f;

    public eih(boolean z, Uri uri, int i, uih uih, boolean z2, Uri uri2) {
        Intrinsics.checkNotNullParameter(uri, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(uih, "popoutOutput");
        Intrinsics.checkNotNullParameter(uri2, "popoutSrc");
        this.f3701a = z;
        this.b = uri;
        this.c = i;
        this.d = uih;
        this.e = z2;
        this.f = uri2;
    }

    public static eih f(eih eih, boolean z, int i, boolean z2, int i2) {
        Uri uri;
        uih uih;
        Uri uri2;
        if ((i2 & 1) != 0) {
            z = eih.f3701a;
        }
        if ((i2 & 2) != 0) {
            uri = eih.b;
        } else {
            uri = null;
        }
        if ((i2 & 4) != 0) {
            i = eih.c;
        }
        if ((i2 & 8) != 0) {
            uih = eih.d;
        } else {
            uih = null;
        }
        if ((i2 & 16) != 0) {
            z2 = eih.e;
        }
        if ((i2 & 32) != 0) {
            uri2 = eih.f;
        } else {
            uri2 = null;
        }
        eih.getClass();
        Intrinsics.checkNotNullParameter(uri, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(uih, "popoutOutput");
        Intrinsics.checkNotNullParameter(uri2, "popoutSrc");
        return new eih(z, uri, i, uih, z2, uri2);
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
        return this.f3701a;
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
        eih eih;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eih) && this.f3701a == (eih = (eih) obj).f3701a && Intrinsics.areEqual(this.b, eih.b) && this.c == eih.c && Intrinsics.areEqual(this.d, eih.d) && this.e == eih.e && Intrinsics.areEqual(this.f, eih.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int a2 = l65.a(this.c, (hashCode + (Boolean.hashCode(this.f3701a) * 31)) * 31, 31);
        return this.f.hashCode() + rd5.a(this.e, (this.d.hashCode() + a2) * 31, 31);
    }

    public final String toString() {
        return "PopoutImageArtifact(isEnablePopout=" + this.f3701a + ", src=" + this.b + ", assetSlot=" + this.c + ", popoutOutput=" + this.d + ", isDisposed=" + this.e + ", popoutSrc=" + this.f + ')';
    }
}
