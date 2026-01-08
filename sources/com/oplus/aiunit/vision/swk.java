package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class swk extends Lambda implements Function2<RectF, Rect, Unit> {
    public static final swk INSTANCE = new swk();

    public swk() {
        super(2);
    }

    public final void invoke(RectF rectF, Rect rect) {
        Intrinsics.checkNotNullParameter(rectF, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(rect, "<anonymous parameter 1>");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Rect rect) {
        invoke(rectF, rect);
        return Unit.INSTANCE;
    }
}
