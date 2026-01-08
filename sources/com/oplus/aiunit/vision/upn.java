package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class upn {

    /* renamed from: a  reason: collision with root package name */
    public final Size f10934a;
    public final WatermarkPattern b;
    public final String c;

    public /* synthetic */ upn() {
        throw null;
    }

    public upn(Size size, WatermarkPattern watermarkPattern, String str) {
        Intrinsics.checkNotNullParameter(size, "previewSize");
        Intrinsics.checkNotNullParameter(watermarkPattern, "pattern");
        this.f10934a = size;
        this.b = watermarkPattern;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upn)) {
            return false;
        }
        upn upn = (upn) obj;
        if (Intrinsics.areEqual(this.f10934a, upn.f10934a) && this.b == upn.b && Intrinsics.areEqual(this.c, upn.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (this.f10934a.hashCode() * 31)) * 31;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDisplayRectArg(previewSize=");
        sb.append(this.f10934a);
        sb.append(", pattern=");
        sb.append(this.b);
        sb.append(", styleId=");
        return q15.a(sb, this.c, ')');
    }
}
