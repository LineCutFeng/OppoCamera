package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoLnSInterceptTouchEventListener.kt */
/* loaded from: classes9.dex */
public final class fxf implements Function1<MotionEvent, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<MotionEvent, Boolean> f4330a;

    public fxf(gxf gxf) {
        this.f4330a = gxf;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        Intrinsics.checkNotNullParameter(motionEvent2, "motionEvent");
        this.f4330a.invoke(motionEvent2);
        return Unit.INSTANCE;
    }
}
