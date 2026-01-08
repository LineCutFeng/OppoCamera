package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class md2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BrightenCompareComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public md2(BrightenCompareComponent brightenCompareComponent) {
        super(0);
        this.this$0 = brightenCompareComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BrightenCompareComponent brightenCompareComponent = this.this$0;
        View view = brightenCompareComponent.c;
        if (view != null) {
            brightenCompareComponent.b(view);
        }
    }
}
