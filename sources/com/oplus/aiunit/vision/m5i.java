package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class m5i extends Lambda implements Function1<RectF, Unit> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m5i(b bVar) {
        super(1);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
        invoke(rectF);
        return Unit.INSTANCE;
    }

    public final void invoke(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "it");
        AiCompositionMaskView aiCompositionMaskView = this.this$0.b;
        if (aiCompositionMaskView != null) {
            aiCompositionMaskView.setHollowRect(rectF);
        }
    }
}
