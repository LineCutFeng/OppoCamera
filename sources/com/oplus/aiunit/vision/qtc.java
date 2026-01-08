package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MemoriesDetailViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class qtc extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ otc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qtc(otc otc) {
        super(1);
        this.this$0 = otc;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        otc otc = this.this$0;
        int i = otc.p;
        CoroutineScope coroutineScope = otc.j;
        if (coroutineScope != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, tfj.b(Dispatchers.INSTANCE), null, new ptc(otc, drawable, null), 2, null);
        }
    }
}
