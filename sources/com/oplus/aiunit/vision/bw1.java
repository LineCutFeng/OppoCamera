package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseSlidingWindow.kt */
/* loaded from: classes8.dex */
public final class bw1 extends Lambda implements Function2<ExtraMap, qlc, Unit> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bw1(a aVar) {
        super(2);
        this.this$0 = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(ExtraMap extraMap, qlc qlc) {
        invoke(extraMap, qlc);
        return Unit.INSTANCE;
    }

    public final void invoke(ExtraMap extraMap, qlc qlc) {
        Intrinsics.checkNotNullParameter(extraMap, "supportedAbilities");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        this.this$0.N(extraMap, qlc);
    }
}
