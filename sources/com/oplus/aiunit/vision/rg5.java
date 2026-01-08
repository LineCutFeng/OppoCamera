package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class rg5 extends Lambda implements Function1<List<? extends Rect>, Unit> {
    final /* synthetic */ lg5 $arg;
    final /* synthetic */ vg5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rg5(vg5 vg5, lg5 lg5) {
        super(1);
        this.this$0 = vg5;
        this.$arg = lg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
        invoke((List<Rect>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<Rect> list) {
        this.$arg.a(this.this$0.g, vg5.p(this.this$0, list));
    }
}
