package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TrackUploadWithTrackBeanTask.kt */
/* loaded from: classes11.dex */
public final class hom extends Lambda implements Function2<Long, Integer, Unit> {
    final /* synthetic */ Ref.LongRef $postTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hom(Ref.LongRef longRef) {
        super(2);
        this.$postTime = longRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
        invoke(l.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, int i) {
        this.$postTime.element = j;
    }
}
