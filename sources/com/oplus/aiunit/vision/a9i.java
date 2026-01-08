package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PushAwayDraggingStrategy.kt */
/* loaded from: classes8.dex */
public final class a9i extends Lambda implements Function1<tii, Unit> {
    final /* synthetic */ Ref.FloatRef $cursor;
    final /* synthetic */ v8i.a $positionedEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9i(Ref.FloatRef floatRef, v8i.a aVar) {
        super(1);
        this.$cursor = floatRef;
        this.$positionedEntity = aVar;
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
        tii.O3(this.$cursor.element);
        tii.L4(this.$positionedEntity.c.d);
        tii.V3(this.$positionedEntity.b.m2() + this.$cursor.element);
        tii.M3(this.$positionedEntity.c.f);
    }
}
