package com.oplus.gallery.videoeditorpage.abilities.engine.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes11.dex */
public class BottomAlignmentFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15611a;

    public BottomAlignmentFrameLayout(Context context) {
        this(context, null);
    }

    public static void a(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setEnabled(z);
                if (childAt instanceof ViewGroup) {
                    a(childAt, z);
                }
            }
            return;
        }
        view.setEnabled(z);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f15611a) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth2 = (((getMeasuredWidth() - paddingLeft) - paddingRight) - measuredWidth) / 2;
            int i6 = ((i4 - i2) - paddingBottom) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
            childAt.layout(measuredWidth2, i6 - measuredHeight, measuredWidth + measuredWidth2, i6);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        a(this, z);
    }

    public void setMenuClickable(boolean z) {
        this.f15611a = z;
    }

    public BottomAlignmentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15611a = true;
    }
}
