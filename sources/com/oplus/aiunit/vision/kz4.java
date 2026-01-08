package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropViewData.kt */
/* loaded from: classes10.dex */
public final class kz4 {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f6554a;
    public final h9m b;
    public final float c;
    public final float d;
    public final float e;
    public final RectF f;
    public final float g;
    public final AiCompositionRule h;
    public final RectF i;
    public final Pose j;

    public kz4(Integer num, h9m h9m, float f, float f2, float f3, RectF rectF, float f4, AiCompositionRule aiCompositionRule) {
        RectF rectF2 = new RectF();
        Pose pose = new Pose();
        Intrinsics.checkNotNullParameter(h9m, "drawable");
        Intrinsics.checkNotNullParameter(rectF, "cropRatio");
        Intrinsics.checkNotNullParameter(rectF2, "manualRect");
        Intrinsics.checkNotNullParameter(pose, "manualPose");
        this.f6554a = num;
        this.b = h9m;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = rectF;
        this.g = f4;
        this.h = aiCompositionRule;
        this.i = rectF2;
        this.j = pose;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz4)) {
            return false;
        }
        kz4 kz4 = (kz4) obj;
        if (Intrinsics.areEqual(this.f6554a, kz4.f6554a) && Intrinsics.areEqual(this.b, kz4.b) && Float.compare(this.c, kz4.c) == 0 && Float.compare(this.d, kz4.d) == 0 && Float.compare(this.e, kz4.e) == 0 && Intrinsics.areEqual(this.f, kz4.f) && Float.compare(this.g, kz4.g) == 0 && this.h == kz4.h && Intrinsics.areEqual(this.i, kz4.i) && Intrinsics.areEqual(this.j, kz4.j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        Integer num = this.f6554a;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int a2 = ym4.a(this.g, (this.f.hashCode() + ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, (this.b.hashCode() + (i * 31)) * 31, 31), 31), 31)) * 31, 31);
        AiCompositionRule aiCompositionRule = this.h;
        if (aiCompositionRule != null) {
            i2 = aiCompositionRule.hashCode();
        }
        return this.j.hashCode() + ((this.i.hashCode() + ((a2 + i2) * 31)) * 31);
    }

    public final String toString() {
        return "CropViewData(cropName=" + this.f6554a + ", drawable=" + this.b + ", tiltX=" + this.c + ", tiltY=" + this.d + ", rotation=" + this.e + ", cropRatio=" + this.f + ", aspectRatio=" + this.g + ", rule=" + this.h + ", manualRect=" + this.i + ", manualPose=" + this.j + ')';
    }
}
