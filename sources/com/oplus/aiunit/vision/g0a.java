package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HoverDetector.kt */
/* loaded from: classes9.dex */
public final class g0a implements gba {

    /* renamed from: a  reason: collision with root package name */
    public final a f4357a;

    /* compiled from: HoverDetector.kt */
    /* loaded from: classes9.dex */
    public interface a {
        boolean b(float f, float f2);

        boolean f(float f, float f2);
    }

    public g0a(kn4 kn4) {
        Intrinsics.checkNotNullParameter(kn4, "onHoverListener");
        this.f4357a = kn4;
    }

    @Override // com.oplus.aiunit.vision.gba
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        a aVar = this.f4357a;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (!(action == 3 || action == 4)) {
                        return false;
                    }
                }
            }
            return aVar.b(motionEvent.getX(), motionEvent.getY());
        }
        return aVar.f(motionEvent.getX(), motionEvent.getY());
    }
}
