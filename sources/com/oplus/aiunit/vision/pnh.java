package com.oplus.aiunit.vision;

import android.view.Display;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PresentationCast.kt */
/* loaded from: classes9.dex */
public final class pnh extends Lambda implements Function1<s5a, Unit> {
    final /* synthetic */ t5a $castDevice;
    final /* synthetic */ Display $display;
    final /* synthetic */ lnh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pnh(lnh lnh, Display display, t5a t5a) {
        super(1);
        this.this$0 = lnh;
        this.$display = display;
        this.$castDevice = t5a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(s5a s5a) {
        invoke(s5a);
        return Unit.INSTANCE;
    }

    public final void invoke(s5a s5a) {
        Intrinsics.checkNotNullParameter(s5a, "content");
        lnh lnh = this.this$0;
        Display display = this.$display;
        t5a t5a = this.$castDevice;
        lnh.getClass();
        y41 y41 = y41.f12395a;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(dispatchers).getImmediate(), null, new knh(lnh, display, s5a, t5a, null), 2, null);
        lnh lnh2 = this.this$0;
        t5a t5a2 = this.$castDevice;
        lnh2.getClass();
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(dispatchers).getImmediate(), null, new onh(lnh2, t5a2, null), 2, null);
    }
}
