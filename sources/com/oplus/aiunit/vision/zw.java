package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionCropInfo.kt */
/* loaded from: classes10.dex */
public final class zw {

    /* renamed from: a  reason: collision with root package name */
    public final String f13160a;
    public final RectF b;
    public final AiCompositionRule c;

    public zw(String str, RectF rectF, AiCompositionRule aiCompositionRule) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(rectF, "cropRatio");
        this.f13160a = str;
        this.b = rectF;
        this.c = aiCompositionRule;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw)) {
            return false;
        }
        zw zwVar = (zw) obj;
        if (Intrinsics.areEqual(this.f13160a, zwVar.f13160a) && Intrinsics.areEqual(this.b, zwVar.b) && this.c == zwVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (this.f13160a.hashCode() * 31)) * 31;
        AiCompositionRule aiCompositionRule = this.c;
        if (aiCompositionRule == null) {
            i = 0;
        } else {
            i = aiCompositionRule.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "[type:" + this.f13160a + ", crop:" + this.b + ", rule:" + this.c + ']';
    }
}
