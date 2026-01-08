package com.oplus.aiunit.vision;

import android.widget.LinearLayout;
import com.oplus.gallery.photoeditor.widget.PopViewHorizontalPosition;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class e22 extends Lambda implements Function0<String> {
    final /* synthetic */ LinearLayout.LayoutParams $choosePopupLayout;
    final /* synthetic */ int $horizontalBoundaryDistance;
    final /* synthetic */ PopViewHorizontalPosition $horizontalPosition;
    final /* synthetic */ boolean $isPartialOutOfBound;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e22(LinearLayout.LayoutParams layoutParams, PopViewHorizontalPosition popViewHorizontalPosition, int i, boolean z) {
        super(0);
        this.$choosePopupLayout = layoutParams;
        this.$horizontalPosition = popViewHorizontalPosition;
        this.$horizontalBoundaryDistance = i;
        this.$isPartialOutOfBound = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setChoosePopViewPosition topMargin " + this.$choosePopupLayout.topMargin + "  marginStart " + this.$choosePopupLayout.getMarginStart() + " horizontalPosition " + this.$horizontalPosition + " horizontalBoundaryDistance " + this.$horizontalBoundaryDistance + " isPartialOutOfBound " + this.$isPartialOutOfBound;
    }
}
