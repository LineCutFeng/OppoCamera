package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class u12 extends Lambda implements Function0<Integer> {
    final /* synthetic */ BestTakeChoosePopView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u12(BestTakeChoosePopView bestTakeChoosePopView) {
        super(0);
        this.this$0 = bestTakeChoosePopView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_choose_pop_view_distance_to_focus_landscape_value));
    }
}
