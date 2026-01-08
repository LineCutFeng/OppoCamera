package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class kd2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BrightenCompareComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kd2(BrightenCompareComponent brightenCompareComponent) {
        super(1);
        this.this$0 = brightenCompareComponent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        BrightenCompareComponent brightenCompareComponent = this.this$0;
        Intrinsics.checkNotNull(bool);
        BrightenCompareComponent.a(brightenCompareComponent, bool.booleanValue() ? DynamicVisibility.SHOW : DynamicVisibility.HIDE);
    }
}
