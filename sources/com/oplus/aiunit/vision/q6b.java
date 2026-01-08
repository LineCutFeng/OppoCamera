package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: IntentRouter.kt */
/* loaded from: classes9.dex */
public final class q6b extends Lambda implements Function2<Integer, List<l6b>, Boolean> {
    final /* synthetic */ l6b $intentFilter;
    final /* synthetic */ Ref.BooleanRef $isAdded;
    final /* synthetic */ Ref.BooleanRef $isDeleted;
    final /* synthetic */ int $newOrder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q6b(l6b l6b, Ref.BooleanRef booleanRef, int i, Ref.BooleanRef booleanRef2) {
        super(2);
        this.$intentFilter = l6b;
        this.$isDeleted = booleanRef;
        this.$newOrder = i;
        this.$isAdded = booleanRef2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, List<l6b> list) {
        return invoke(num.intValue(), list);
    }

    public final Boolean invoke(int i, List<l6b> list) {
        Intrinsics.checkNotNullParameter(list, "filterList");
        boolean z = true;
        if (list.contains(this.$intentFilter)) {
            list.remove(this.$intentFilter);
            this.$isDeleted.element = true;
        }
        if (this.$newOrder == i) {
            list.add(this.$intentFilter);
            this.$isAdded.element = true;
        }
        if (!this.$isDeleted.element || !this.$isAdded.element) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
