package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AssetExt.kt */
@SourceDebugExtension({"SMAP\nAssetExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetExt.kt\ncom/oplus/gallery/cobox/assets/AssetExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
/* loaded from: classes8.dex */
public final class c71 {
    public static final alb a(b71 b71) {
        Intrinsics.checkNotNullParameter(b71, "<this>");
        if (b71 instanceof ks) {
            b71 f = ((ks) b71).f();
            if (Intrinsics.areEqual(b71, f)) {
                throw new IllegalStateException("Circular References, asLayeredAsset, asset=" + b71);
            } else if (f != null) {
                return a(f);
            } else {
                return null;
            }
        } else if (b71 instanceof alb) {
            return (alb) b71;
        } else {
            return null;
        }
    }

    public static final int b(b71 b71) {
        Integer num;
        Intrinsics.checkNotNullParameter(b71, "<this>");
        Object a2 = b71.getMetadata().a("height");
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final b71 c(b71 b71) {
        Intrinsics.checkNotNullParameter(b71, "<this>");
        if (b71 instanceof ks) {
            b71 f = ((ks) b71).f();
            if (Intrinsics.areEqual(b71, f)) {
                throw new IllegalStateException("Circular References, asset=" + b71);
            } else if (f != null) {
                return c(f);
            } else {
                return null;
            }
        } else if (b71 instanceof alb) {
            return c(((alb) b71).f1976a);
        } else {
            return b71;
        }
    }

    public static final int d(b71 b71) {
        Integer num;
        Intrinsics.checkNotNullParameter(b71, "<this>");
        Object a2 = b71.getMetadata().a("width");
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
