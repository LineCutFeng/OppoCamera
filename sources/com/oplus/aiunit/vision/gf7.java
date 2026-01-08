package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandableViewHolder.kt */
/* loaded from: classes11.dex */
public final class gf7 extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ int $pos;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gf7(int i) {
        super(1);
        this.$pos = i;
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(i == this.$pos);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
