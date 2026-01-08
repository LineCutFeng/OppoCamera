package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISidePaneWithViewStateAdjust.kt */
/* loaded from: classes8.dex */
public final class epe extends Lambda implements Function0<Runnable> {
    final /* synthetic */ PageLayoutDisabledAdjust this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public epe(PageLayoutDisabledAdjust pageLayoutDisabledAdjust) {
        super(0);
        this.this$0 = pageLayoutDisabledAdjust;
    }

    public static final void invoke$lambda$0(PageLayoutDisabledAdjust pageLayoutDisabledAdjust) {
        Intrinsics.checkNotNullParameter(pageLayoutDisabledAdjust, "this$0");
        pageLayoutDisabledAdjust.c();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new oc8(this.this$0, 2);
    }
}
