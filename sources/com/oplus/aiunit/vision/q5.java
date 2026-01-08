package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class q5 extends Lambda implements Function0<String> {
    final /* synthetic */ long $delayWhenAnimating;
    final /* synthetic */ boolean $isSelectChanged;
    final /* synthetic */ AIBestTakeSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q5(AIBestTakeSection aIBestTakeSection, boolean z, long j) {
        super(0);
        this.this$0 = aIBestTakeSection;
        this.$isSelectChanged = z;
        this.$delayWhenAnimating = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("showOrHidePopView isShow: ");
        BestTakeChoosePopView bestTakeChoosePopView = this.this$0.U;
        sb.append(bestTakeChoosePopView != null ? Boolean.valueOf(bestTakeChoosePopView.v) : null);
        sb.append(" isSelectChanged: ");
        sb.append(this.$isSelectChanged);
        sb.append(" , isZoomingOrScrolling = ");
        sb.append(this.this$0.S);
        sb.append(" , delayWhenAnimating = ");
        sb.append(this.$delayWhenAnimating);
        return sb.toString();
    }
}
