package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class pm8 extends Lambda implements Function3<Long, Long, Integer, Unit> {
    final /* synthetic */ Ref.ObjectRef<String> $nextPageToken;
    final /* synthetic */ int $pageSize;
    final /* synthetic */ lm8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pm8(Ref.ObjectRef<String> objectRef, lm8 lm8, int i) {
        super(3);
        this.$nextPageToken = objectRef;
        this.this$0 = lm8;
        this.$pageSize = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num) {
        invoke(l.longValue(), l2.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
    public final void invoke(long j, long j2, int i) {
        this.$nextPageToken.element = lm8.f(this.this$0, this.$pageSize, j, j2, i);
    }
}
