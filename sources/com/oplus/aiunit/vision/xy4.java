package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropRectFParams.kt */
/* loaded from: classes9.dex */
public final class xy4 extends sy4 {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f12319a;

    public xy4(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "cropRectInPercent");
        this.f12319a = rectF;
    }

    @Override // com.oplus.aiunit.vision.sy4
    public final Object a() {
        return this.f12319a;
    }

    public final String toString() {
        return ou8.a(new StringBuilder("CropRectFParams(cropContent="), this.f12319a, ')');
    }
}
