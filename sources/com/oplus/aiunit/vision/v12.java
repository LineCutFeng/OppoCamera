package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class v12 extends Lambda implements Function0<String> {
    final /* synthetic */ int $faceCenterX;
    final /* synthetic */ boolean $isCenterAvailable;
    final /* synthetic */ boolean $isLeftSpaceAvailable;
    final /* synthetic */ boolean $isRightSpaceAvailable;
    final /* synthetic */ RectF $previewRect;
    final /* synthetic */ int $recyclerViewWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v12(boolean z, boolean z2, boolean z3, RectF rectF, int i, int i2) {
        super(0);
        this.$isLeftSpaceAvailable = z;
        this.$isRightSpaceAvailable = z2;
        this.$isCenterAvailable = z3;
        this.$previewRect = rectF;
        this.$recyclerViewWidth = i;
        this.$faceCenterX = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getPopupViewHorizontalPosition] isLeftSpaceAvailable: ");
        sb.append(this.$isLeftSpaceAvailable);
        sb.append(", isRightSpaceAvailable ");
        sb.append(this.$isRightSpaceAvailable);
        sb.append(" isCenterAvailable ");
        sb.append(this.$isCenterAvailable);
        sb.append(' ');
        sb.append(this.$previewRect.right);
        sb.append(' ');
        sb.append(this.$recyclerViewWidth / 2);
        sb.append(' ');
        sb.append(this.$faceCenterX);
        sb.append(' ');
        return tue.b(sb, this.$previewRect.left, ' ');
    }
}
