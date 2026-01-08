package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

/* compiled from: DiffTimeReloadTask.kt */
/* loaded from: classes8.dex */
public final class hj5 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $insertCount;
    final /* synthetic */ IntRange $newVisibleRange;
    final /* synthetic */ Ref.IntRef $removeCount;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hj5(Ref.IntRef intRef, Ref.IntRef intRef2, c cVar, IntRange intRange) {
        super(0);
        this.$removeCount = intRef;
        this.$insertCount = intRef2;
        this.this$0 = cVar;
        this.$newVisibleRange = intRange;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "canAllMoveToInsert true, removeCount: " + this.$removeCount.element + ", insertCount: " + this.$insertCount.element + " oldVisibleRange:" + this.this$0.u + " newVisibleRange:" + this.$newVisibleRange;
    }
}
