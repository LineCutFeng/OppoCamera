package com.oplus.aiunit.vision;

import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowIndicatorSection.kt */
/* loaded from: classes10.dex */
public final class rtk extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ stk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rtk(stk stk) {
        super(1);
        this.this$0 = stk;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        PhotoPagerIndicator photoPagerIndicator = this.this$0.d;
        if (photoPagerIndicator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            photoPagerIndicator = null;
        }
        PhotoPagerIndicator.a aVar = photoPagerIndicator.h;
        aVar.getClass();
        aVar.b = PhotoPagerIndicator.b.SCROLL_FROM_INDICATOR;
        aVar.f15232a.c(i);
    }
}
