package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ca2 extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function2<List<fue>, Integer, Unit> $actionCallback;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.util.List<com.oplus.aiunit.vision.fue>, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ca2(BottomMenuHelper bottomMenuHelper, Function2<? super List<fue>, ? super Integer, Unit> function2) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$actionCallback = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
            nrj.exitSelectionMode();
        }
        Function2<List<fue>, Integer, Unit> function2 = this.$actionCallback;
        if (function2 != null) {
            function2.invoke(null, 2);
        }
    }
}
