package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.oplus.aiunit.vision.ebe;

/* loaded from: classes11.dex */
public class ZoomInOutScrollView extends ScrollView {

    /* renamed from: a  reason: collision with root package name */
    public ebe f15827a;
    public boolean b = false;

    public ZoomInOutScrollView(Context context) {
        super(context);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            motionEvent.getX();
            motionEvent.getY();
            this.b = false;
        } else if (action == 1 || action == 3) {
            this.b = false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ebe ebe;
        if (motionEvent.getAction() == 2) {
            if (!this.b && (ebe = this.f15827a) != null) {
                ebe.onBegin();
            }
            this.b = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnScrollingListener(ebe ebe) {
        this.f15827a = ebe;
    }

    public ZoomInOutScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZoomInOutScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
