package com.oplus.gallery.photoeditor.widget.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class ControlledRelativeLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15172a;

    public ControlledRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f15172a) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setMenuClickable(boolean z) {
        this.f15172a = z;
    }

    public ControlledRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15172a = true;
    }
}
