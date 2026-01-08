package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MateriaDownloadLoader.kt */
/* loaded from: classes9.dex */
public final class ecc extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Iterator<zbc> $iterator;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Iterator<? extends com.oplus.aiunit.vision.zbc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ecc(Iterator<? extends zbc> it) {
        super(1);
        this.$iterator = it;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            this.$iterator.remove();
        }
    }
}
