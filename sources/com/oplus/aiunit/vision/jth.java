package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class jth implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rsh f6043a;

    public jth(rsh rsh) {
        this.f6043a = rsh;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        rsh rsh = this.f6043a;
        ((qth) rsh.v.getValue()).c = view;
        ((dy8) rsh.u.getValue()).onTouch(view, motionEvent);
        return Intrinsics.areEqual(rsh.c.getValue(), Boolean.TRUE);
    }
}
