package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.widget.NestedScrollView;
import com.oplus.aiunit.vision.tgc;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraListNestedScrollView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/CameraListNestedScrollView;", "Landroidx/core/widget/NestedScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CameraListNestedScrollView extends NestedScrollView {

    /* renamed from: a  reason: collision with root package name */
    public float f15148a;
    public float b;
    public final int c;
    public int d;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraListNestedScrollView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z2 = true;
        boolean z3 = false;
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.d = tgc.x(motionEvent.getY());
            stopNestedScroll(0);
            stopNestedScroll(1);
            super.onInterceptTouchEvent(motionEvent);
        } else if (action != 1 && action == 2) {
            float f = x - this.f15148a;
            float f2 = y - this.b;
            float f3 = y - ((float) this.d);
            if (!z || Math.abs(f3) <= ((float) this.c) || Math.abs(f) >= Math.abs(f2)) {
                z2 = false;
            }
            z3 = z2;
        }
        this.f15148a = x;
        this.b = y;
        return z3;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraListNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CameraListNestedScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraListNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        this.c = viewConfiguration.getScaledTouchSlop();
    }
}
