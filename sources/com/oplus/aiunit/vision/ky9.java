package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeyOafCast.kt */
/* loaded from: classes9.dex */
public final class ky9 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ z5n $action;
    final /* synthetic */ Function3<Integer, r5a, String, Unit> $actionStateCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ky9(Function3<? super Integer, ? super r5a, ? super String, Unit> function3, z5n z5n) {
        super(2);
        this.$actionStateCallback = function3;
        this.$action = z5n;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        Function3<Integer, r5a, String, Unit> function3 = this.$actionStateCallback;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(i), this.$action, str);
        }
    }
}
