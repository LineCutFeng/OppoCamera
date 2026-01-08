package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrSuperTextLayoutEventDispatcher.kt */
/* loaded from: classes5.dex */
public final class ivd {

    /* renamed from: a  reason: collision with root package name */
    public final SuperTextView f5648a;
    public final View b;
    public View c;
    public MotionEvent d;
    public final int e;
    public final PointF f = new PointF();
    public final PointF g = new PointF();
    public boolean h = true;
    public boolean i;
    public boolean j;

    public ivd(Context context, SuperTextView superTextView, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5648a = superTextView;
        this.b = view;
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
