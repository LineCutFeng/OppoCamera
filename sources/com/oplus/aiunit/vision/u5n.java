package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpDetector.kt */
/* loaded from: classes9.dex */
public final class u5n implements gba {

    /* renamed from: a  reason: collision with root package name */
    public final a f10657a;

    /* compiled from: UpDetector.kt */
    /* loaded from: classes9.dex */
    public interface a {
        boolean a(MotionEvent motionEvent);
    }

    public u5n(kn4 kn4) {
        Intrinsics.checkNotNullParameter(kn4, "onUpListener");
        this.f10657a = kn4;
    }

    @Override // com.oplus.aiunit.vision.gba
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            return this.f10657a.a(motionEvent);
        }
        return false;
    }
}
