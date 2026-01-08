package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Asset.kt */
/* loaded from: classes8.dex */
public final class alb implements b71 {

    /* renamed from: a  reason: collision with root package name */
    public final b71 f1976a;
    public final b71 b;

    public alb(zhc zhc, zhc zhc2) {
        Intrinsics.checkNotNullParameter(zhc, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(zhc2, "overlay");
        this.f1976a = zhc;
        this.b = zhc2;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final void destroy() {
        this.f1976a.destroy();
        this.b.destroy();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof alb)) {
            return false;
        }
        alb alb = (alb) obj;
        if (Intrinsics.areEqual(this.f1976a, alb.f1976a) && Intrinsics.areEqual(this.b, alb.b)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final qyc getMetadata() {
        return this.f1976a.getMetadata();
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1976a.hashCode() * 31);
    }

    public final String toString() {
        return "LayeredAsset(src=" + this.f1976a + ", overlay=" + this.b + ")";
    }
}
