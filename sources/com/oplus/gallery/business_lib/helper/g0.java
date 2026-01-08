package com.oplus.gallery.business_lib.helper;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class g0 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ f0 $dialogDelegate;
    final /* synthetic */ Function1<BottomMenuHelper.g, Unit> $showCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$g, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Function1<? super BottomMenuHelper.g, Unit> function1, f0 f0Var) {
        super(1);
        this.$showCallback = function1;
        this.$dialogDelegate = f0Var;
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
            Function1<BottomMenuHelper.g, Unit> function1 = this.$showCallback;
            if (function1 != null) {
                function1.invoke(this.$dialogDelegate);
                return;
            }
            return;
        }
        Function1<BottomMenuHelper.g, Unit> function12 = this.$showCallback;
        if (function12 != null) {
            function12.invoke(null);
        }
    }
}
