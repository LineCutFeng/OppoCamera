package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.basebiz.widget.GestureType;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSInterceptTouchEventListener.kt */
/* loaded from: classes9.dex */
public final class jxf {
    public static final long s = bq4.g("lns_short_long_press_time_out_in_ms", 0);

    /* renamed from: a  reason: collision with root package name */
    public final Context f6084a;
    public final tkb b;
    public final PhotoViewModel c;
    public final Function1<? super MotionEvent, Boolean> d;
    public final Function1<? super String, Unit> e;
    public final Function0<Unit> f;
    public final Function1<? super MotionEvent, Unit> g;
    public final Function0<Unit> h;
    public final Function1<? super PointF, Unit> i;
    public final j09 j;
    public boolean l;
    public boolean m;
    public Job p;
    public boolean k = true;
    public final PointF n = new PointF(0.0f, 0.0f);
    public final Lazy o = LazyKt.lazy(new ixf(this));
    public GestureType q = GestureType.NULL;
    public final PointF r = new PointF(0.0f, 0.0f);

    public jxf(Context context, tkb tkb, PhotoViewModel photoViewModel, hzf hzf, izf izf, jzf jzf, kzf kzf, lzf lzf, mzf mzf) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tkb, "launchParams");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(hzf, "onClickEventCallback");
        Intrinsics.checkNotNullParameter(izf, "onTouchOutSideCallback");
        Intrinsics.checkNotNullParameter(jzf, "onScrollCallback");
        Intrinsics.checkNotNullParameter(kzf, "onLongPressCallback");
        Intrinsics.checkNotNullParameter(lzf, "onLongPressHandUpCallback");
        Intrinsics.checkNotNullParameter(mzf, "onDragStartCallback");
        this.f6084a = context;
        this.b = tkb;
        this.c = photoViewModel;
        this.d = hzf;
        this.e = izf;
        this.f = jzf;
        this.g = kzf;
        this.h = lzf;
        this.i = mzf;
        this.j = new j09(context, null);
    }

    public final void a(MotionEvent motionEvent, PointF pointF) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(pointF, "downPos");
        if (motionEvent.getAction() == 1) {
            this.m = false;
            this.h.invoke();
        } else if (motionEvent.getAction() == 2) {
            PointF pointF2 = this.r;
            pointF2.x = motionEvent.getX();
            pointF2.y = motionEvent.getY();
            if (!this.m) {
                float a2 = rgc.a(pointF.x, pointF.y, motionEvent.getX(), motionEvent.getY());
                Object value = this.o.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (a2 >= ((float) ((ViewConfiguration) value).getScaledTouchSlop())) {
                    this.m = true;
                    this.i.invoke(pointF);
                }
            }
        }
    }
}
