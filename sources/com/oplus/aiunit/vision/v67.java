package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BasePresentation.kt */
/* loaded from: classes8.dex */
public final class v67 extends jt1<BaseLayouter> {
    public v67() {
        super(0);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        return new f77();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        return new s67(new glb(), Dispatchers.getDefault());
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void A() {
    }
}
