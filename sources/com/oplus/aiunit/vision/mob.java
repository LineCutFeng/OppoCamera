package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiveDataExt.kt */
/* loaded from: classes9.dex */
public final class mob extends Lambda implements Function1<Object, Boolean> {
    final /* synthetic */ Function0<Boolean> $action;
    final /* synthetic */ Object $expect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mob(Object obj, Function0<Boolean> function0) {
        super(1);
        this.$expect = obj;
        this.$action = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(this.$expect, obj) && this.$action.invoke().booleanValue());
    }
}
