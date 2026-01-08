package com.oplus.aiunit.vision;

import com.support.appcompat.R$anim;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuToPdfActionRule.kt */
/* loaded from: classes8.dex */
public final class cfg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ dfg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cfg(dfg dfg) {
        super(2);
        this.this$0 = dfg;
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
        dfg dfg = this.this$0;
        synchronized (dfg.n) {
            try {
                Function0<Unit> function0 = dfg.m;
                if (function0 != null) {
                    function0.invoke();
                }
                dfg.k.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_exit_no_alpha);
                dfg.l = null;
                dfg.m = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
