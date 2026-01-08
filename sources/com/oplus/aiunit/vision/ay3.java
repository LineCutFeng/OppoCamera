package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: ContentDraggingManager.kt */
/* loaded from: classes8.dex */
public final class ay3 extends Lambda implements Function1<pv5, Unit> {
    final /* synthetic */ ra7 $draggingEntity;
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;

    /* compiled from: ContentDraggingManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ pv5 $this_setupDraggingStrategy;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pv5 pv5, float f, float f2) {
            super(0);
            this.$this_setupDraggingStrategy = pv5;
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ra7 ra7 = this.$this_setupDraggingStrategy.f8701a;
            String name = ra7 != null ? ra7.getName() : null;
            float f = this.$x;
            float f2 = this.$y;
            String simpleName = Reflection.getOrCreateKotlinClass(this.$this_setupDraggingStrategy.getClass()).getSimpleName();
            return "[draggingEntity] '" + name + "' is dragging to (" + f + ", " + f2 + ") with " + simpleName + " strategy";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ay3(ra7 ra7, float f, float f2) {
        super(1);
        this.$draggingEntity = ra7;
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
        cj.a("CoBoxContentDraggingManager", new a(pv5, this.$x, this.$y));
        pv5.d(this.$draggingEntity, this.$x, this.$y);
    }
}
