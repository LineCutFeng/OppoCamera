package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpDetector.kt */
/* loaded from: classes8.dex */
public final class s5n {

    /* renamed from: a  reason: collision with root package name */
    public final a f9769a;

    /* compiled from: UpDetector.kt */
    /* loaded from: classes8.dex */
    public interface a {
        boolean a(MotionEvent motionEvent);
    }

    public s5n(Context context, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "onUpListener");
        this.f9769a = aVar;
    }
}
