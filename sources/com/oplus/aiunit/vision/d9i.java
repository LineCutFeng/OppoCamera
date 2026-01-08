package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PushAwayDraggingStrategy.kt */
/* loaded from: classes8.dex */
public final class d9i extends Lambda implements Function1<tii, Unit> {
    final /* synthetic */ Ref.FloatRef $cursor;
    final /* synthetic */ v8i.a $positionedEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d9i(v8i.a aVar, Ref.FloatRef floatRef) {
        super(1);
        this.$positionedEntity = aVar;
        this.$cursor = floatRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
        invoke(tii);
        return Unit.INSTANCE;
    }

    public final void invoke(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
        tii.O3(this.$positionedEntity.c.c);
        tii.L4(this.$cursor.element);
        tii.V3(this.$positionedEntity.c.e);
        tii.M3(this.$positionedEntity.b.L1() + this.$cursor.element);
    }
}
