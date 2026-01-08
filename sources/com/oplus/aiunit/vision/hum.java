package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class hum extends Lambda implements Function0<String> {
    final /* synthetic */ mth $gesstureProperty;
    final /* synthetic */ RectF $imageRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hum(RectF rectF, mth mth) {
        super(0);
        this.$imageRect = rectF;
        this.$gesstureProperty = mth;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[subPageStateRep] CONFIRM_EXIT , ");
        sb.append(this.$imageRect);
        sb.append(", ");
        mth mth = this.$gesstureProperty;
        sb.append(mth != null ? mth.i : null);
        return sb.toString();
    }
}
