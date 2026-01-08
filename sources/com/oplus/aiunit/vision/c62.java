package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.framework.abilities.hardware.hdr.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BlendBitmapAnimation.kt */
/* loaded from: classes9.dex */
public final class c62 extends Lambda implements Function0<Unit> {
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c62(d dVar) {
        super(0);
        this.this$0 = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        d dVar = this.this$0;
        dVar.getClass();
        kg8.c("BlendBitmapAnimation", 3, d62.INSTANCE);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        Intrinsics.checkNotNull(ofInt);
        ofInt.addListener(new f62(dVar));
        ofInt.addUpdateListener(dVar.j);
        v9c v9c = dVar.f14154a;
        ofInt.setDuration(v9c.c);
        ofInt.setInterpolator(v9c.d);
        ofInt.start();
        dVar.h = ofInt;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new e62(dVar, null), 2, null);
    }
}
