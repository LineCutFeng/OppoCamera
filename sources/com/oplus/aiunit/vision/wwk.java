package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class wwk extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
    public static final wwk INSTANCE = new wwk();

    public wwk() {
        super(2);
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "<anonymous parameter 1>");
        return Boolean.FALSE;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }
}
