package com.oplus.gallery.business_lib.template.editor.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.rga;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VerticalWrapperLayout.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/widget/VerticalWrapperLayout;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/rga;", "", "orientation", "", "setOrientation", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class VerticalWrapperLayout extends FrameLayout implements rga {

    /* renamed from: a  reason: collision with root package name */
    public int f13623a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalWrapperLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View, android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        if (this.f13623a != 1) {
            z = false;
        }
        if (z && motionEvent != null) {
            if (ResourceUtils.e(getContext())) {
                motionEvent.setLocation(motionEvent.getY(), motionEvent.getX());
            } else {
                motionEvent.setLocation(((float) getHeight()) - motionEvent.getY(), motionEvent.getX());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z = true;
        if (this.f13623a != 1) {
            z = false;
        }
        if (z) {
            boolean e = ResourceUtils.e(getContext());
            if (e) {
                f = 90.0f;
            } else {
                f = -90.0f;
            }
            canvas.rotate(f);
            if (e) {
                canvas.translate(0.0f, -((float) canvas.getWidth()));
            } else {
                canvas.translate(-((float) canvas.getHeight()), 0.0f);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.f13623a != 1) {
            z2 = false;
        }
        if (z2) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                getChildAt(i5).layout(0, 0, getHeight(), getWidth());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rga
    public void setOrientation(int i) {
        if (this.f13623a != i) {
            this.f13623a = i;
            requestLayout();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalWrapperLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalWrapperLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }
}
