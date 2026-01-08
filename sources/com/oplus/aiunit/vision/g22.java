package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class g22 extends Lambda implements Function0<Integer> {
    final /* synthetic */ BestTakeChoosePopView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g22(BestTakeChoosePopView bestTakeChoosePopView) {
        super(0);
        this.this$0 = bestTakeChoosePopView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf((int) (((double) this.this$0.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_choose_view_shadow_size_value)) * 0.8d));
    }
}
