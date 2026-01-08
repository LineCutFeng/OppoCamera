package com.oplus.aiunit.vision;

import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IWatermarkStyleLoader.kt */
/* loaded from: classes9.dex */
public final class iw7 implements szn {

    /* renamed from: a  reason: collision with root package name */
    public final String f5656a;

    public iw7(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f5656a = str;
    }

    @Override // com.oplus.aiunit.vision.szn
    public final InputStream a() {
        return new FileInputStream(this.f5656a);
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
        if (!Intrinsics.areEqual(iw7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.watermark.FileStyleSource");
        return Intrinsics.areEqual(this.f5656a, ((iw7) obj).f5656a);
    }

    public final int hashCode() {
        return this.f5656a.hashCode();
    }

    public final String toString() {
        return vdo.a(new StringBuilder("FileStyleSource(filePath='"), this.f5656a, "')");
    }
}
