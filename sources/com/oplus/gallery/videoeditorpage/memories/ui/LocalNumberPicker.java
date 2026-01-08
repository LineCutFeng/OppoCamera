package com.oplus.gallery.videoeditorpage.memories.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.coui.appcompat.picker.COUINumberPicker;

/* loaded from: classes11.dex */
public class LocalNumberPicker extends COUINumberPicker {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15685a = true;
    public a b;

    /* loaded from: classes11.dex */
    public interface a {
        void a(int i);
    }

    public LocalNumberPicker(Context context) {
        super(context);
    }

    @Override // com.coui.appcompat.picker.COUINumberPicker, android.view.View, android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f15685a = false;
        } else if (action == 1 || action == 3 || action == 4) {
            this.f15685a = true;
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(getValue());
            }
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setOnTouchEndListener(a aVar) {
        this.b = aVar;
    }

    public LocalNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LocalNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
