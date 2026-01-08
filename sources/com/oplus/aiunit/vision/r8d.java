package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoveDetector.kt */
/* loaded from: classes8.dex */
public final class r8d {

    /* renamed from: a  reason: collision with root package name */
    public final a f9329a;

    /* compiled from: MoveDetector.kt */
    /* loaded from: classes8.dex */
    public interface a {
        boolean b(MotionEvent motionEvent);
    }

    public r8d(Context context, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "onMoveListener");
        this.f9329a = aVar;
    }
}
