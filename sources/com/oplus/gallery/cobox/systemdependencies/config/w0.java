package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class w0 extends Lambda implements Function2<CoBoxView, CoBoxView, Unit> {
    final /* synthetic */ c.o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c.o oVar) {
        super(2);
        this.this$0 = oVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
        invoke(coBoxView, coBoxView2);
        return Unit.INSTANCE;
    }

    public final void invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
        this.this$0.f13802a.f().f10196a.invoke(coBoxView, coBoxView2);
    }
}
