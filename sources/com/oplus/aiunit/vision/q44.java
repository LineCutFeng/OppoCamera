package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class q44 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r44 f8804a;
    public final /* synthetic */ hy8 b;

    public /* synthetic */ q44(r44 r44, hy8 hy8) {
        this.f8804a = r44;
        this.b = hy8;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        r44 r44 = this.f8804a;
        Intrinsics.checkNotNullParameter(r44, "this$0");
        hy8 hy8 = this.b;
        Intrinsics.checkNotNullParameter(hy8, "$recognizer");
        if (!r44.e.X()) {
            Matrix matrix = r44.f;
            g38 g38 = r44.e;
            float n = g38.n(0);
            float[] fArr = r44.g;
            fArr[0] = n;
            fArr[1] = g38.n(4);
            fArr[2] = g38.n(12);
            fArr[3] = g38.n(1);
            fArr[4] = g38.n(5);
            fArr[5] = g38.n(13);
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            motionEvent.transform(matrix);
        }
        r44.c.f(kml.INSTANCE);
        Intrinsics.checkNotNull(motionEvent);
        return hy8.f(motionEvent);
    }
}
