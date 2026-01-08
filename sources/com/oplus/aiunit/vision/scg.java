package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuRenameFileActionRule.kt */
/* loaded from: classes8.dex */
public final class scg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ tcg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public scg(tcg tcg) {
        super(2);
        this.this$0 = tcg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        tcg tcg = this.this$0;
        synchronized (tcg.n) {
            try {
                Function0<Unit> function0 = tcg.m;
                if (function0 != null) {
                    function0.invoke();
                }
                tcg.l = null;
                tcg.m = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
