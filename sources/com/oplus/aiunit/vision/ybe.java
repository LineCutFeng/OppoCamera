package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareController.kt */
/* loaded from: classes8.dex */
public final class ybe extends Lambda implements Function1<mrj<fue>, Unit> {
    final /* synthetic */ LinkedHashSet<fue> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ybe(LinkedHashSet<fue> linkedHashSet) {
        super(1);
        this.$list = linkedHashSet;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mrj<fue> mrj) {
        invoke(mrj);
        return Unit.INSTANCE;
    }

    public final void invoke(mrj<fue> mrj) {
        Intrinsics.checkNotNullParameter(mrj, MapController.ITEM_LAYER_TAG);
        CollectionsKt__MutableCollectionsKt.addAll(this.$list, mrj.f7304a);
    }
}
