package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureRecognizer.kt */
/* loaded from: classes9.dex */
public final class iy8 implements gba {

    /* renamed from: a  reason: collision with root package name */
    public final gba[] f5678a;

    /* compiled from: GestureRecognizer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends GestureDetector implements gba {
        public a(Context context, kn4 kn4) {
            super(context, kn4);
        }
    }

    public iy8(Context context, jn4 jn4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jn4, "complexGestureListener");
        kn4 kn4 = new kn4(jn4);
        u5n u5n = new u5n(kn4);
        g0a g0a = new g0a(kn4);
        this.f5678a = new gba[]{u5n, new ndj(kn4), new a(context, kn4), g0a};
    }

    @Override // com.oplus.aiunit.vision.gba
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        motionEvent.getPointerCount();
        boolean z = false;
        for (gba gba : this.f5678a) {
            z |= gba.onTouchEvent(motionEvent);
        }
        return z;
    }
}
