package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.lpf;
import com.oplus.aiunit.vision.yd5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailGestureDetector.kt */
/* loaded from: classes9.dex */
public final class ud5 {

    /* renamed from: a  reason: collision with root package name */
    public final GestureDetector.OnGestureListener f10762a;
    public MotionEvent d;
    public float e;
    public VelocityTracker f;
    public final Lazy b = LazyKt.lazy(wd5.INSTANCE);
    public final Lazy c = LazyKt.lazy(vd5.INSTANCE);
    public final Lazy g = LazyKt.lazy(new yd5(this));

    /* compiled from: DetailGestureDetector.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<MotionEvent, Unit> f10763a;
        public boolean b;
        public MotionEvent c;

        public a(yd5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "onTouchEvent");
            this.f10763a = aVar;
        }
    }

    public ud5(lpf.f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "gestureListener");
        this.f10762a = aVar;
    }

    public final void a(MotionEvent motionEvent, MotionEvent motionEvent2) {
        Intrinsics.checkNotNullParameter(motionEvent, "downEvent");
        Intrinsics.checkNotNullParameter(motionEvent2, NotificationCompat.CATEGORY_EVENT);
        a aVar = (a) this.g.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(motionEvent, "downEvent");
        Intrinsics.checkNotNullParameter(motionEvent2, NotificationCompat.CATEGORY_EVENT);
        boolean z = aVar.b;
        Function1<MotionEvent, Unit> function1 = aVar.f10763a;
        if (z) {
            aVar.b = false;
            motionEvent.setAction(0);
            function1.invoke(motionEvent);
        }
        MotionEvent motionEvent3 = aVar.c;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
        }
        aVar.c = MotionEvent.obtain(motionEvent2);
        function1.invoke(motionEvent2);
    }
}
