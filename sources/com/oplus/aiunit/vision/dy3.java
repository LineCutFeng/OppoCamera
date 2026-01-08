package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: ContentDraggingManager.kt */
/* loaded from: classes8.dex */
public final class dy3 extends Lambda implements Function1<pv5, Unit> {
    final /* synthetic */ ra7 $srcEntity;
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;

    /* compiled from: ContentDraggingManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $srcEntity;
        final /* synthetic */ pv5 $this_setupDraggingStrategy;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ra7 ra7, pv5 pv5) {
            super(0);
            this.$srcEntity = ra7;
            this.$this_setupDraggingStrategy = pv5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return k73.b("[startDragEntity] '", this.$srcEntity.getName(), "' is dragging with ", Reflection.getOrCreateKotlinClass(this.$this_setupDraggingStrategy.getClass()).getSimpleName(), " strategy");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dy3(ra7 ra7, float f, float f2) {
        super(1);
        this.$srcEntity = ra7;
        this.$x = f;
        this.$y = f2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pv5 pv5) {
        invoke(pv5);
        return Unit.INSTANCE;
    }

    public final void invoke(pv5 pv5) {
        Intrinsics.checkNotNullParameter(pv5, "$this$setupDraggingStrategy");
        cj.a("CoBoxContentDraggingManager", new a(this.$srcEntity, pv5));
        pv5.g(this.$srcEntity, this.$x, this.$y);
    }
}
