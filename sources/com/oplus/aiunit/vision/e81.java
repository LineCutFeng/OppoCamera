package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IWatermarkStyleLoader.kt */
/* loaded from: classes9.dex */
public final class e81 implements szn {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3573a;
    public final String b;

    public e81(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "assetName");
        this.f3573a = context;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.szn
    public final InputStream a() {
        InputStream open = this.f3573a.getAssets().open(this.b);
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        return open;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(e81.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.watermark.AssetStyleFileSource");
        return Intrinsics.areEqual(this.b, ((e81) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return vdo.a(new StringBuilder("AssetStyleFileSource(assetName='"), this.b, "')");
    }
}
