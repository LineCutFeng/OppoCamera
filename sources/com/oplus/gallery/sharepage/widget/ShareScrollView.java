package com.oplus.gallery.sharepage.widget;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tgc;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareScrollView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/ShareScrollView;", "Landroidx/core/widget/NestedScrollView;", "Landroid/app/Dialog;", "dialog", "", "setSmartDrag", "", "e", "I", "getMeasureSpec", "()I", "setMeasureSpec", "(I)V", "measureSpec", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShareScrollView extends NestedScrollView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f15509a;
    public int b;
    public int c;
    public int d;
    public int e;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareScrollView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getMeasureSpec() {
        return this.e;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int paddingTop = getPaddingTop();
        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(i3) - ((((getPaddingBottom() + paddingTop) + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin) + i4)), this.e));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            z = true;
        } else {
            z = false;
        }
        if (actionMasked == 0) {
            this.b = motionEvent.getPointerId(0);
            this.c = tgc.x(motionEvent.getX());
            this.d = tgc.x(motionEvent.getY());
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.b);
            if (findPointerIndex < 0) {
                kg8.o("ShareScrollView", "Error processing scroll; pointer index for id " + this.b + " not found. Did any MotionEvents get skipped?", null);
                return false;
            }
            int x = tgc.x(motionEvent.getX(findPointerIndex));
            int x2 = tgc.x(motionEvent.getY(findPointerIndex));
            int i = x - this.c;
            int i2 = x2 - this.d;
            int abs = Math.abs(i);
            int i3 = this.f15509a;
            if (abs > i3 && Math.abs(i) > Math.abs(i2)) {
                return false;
            }
            if (z && Math.abs(i2) > i3 && Math.abs(i2) > Math.abs(i)) {
                return true;
            }
        } else if (actionMasked == 5) {
            this.b = motionEvent.getPointerId(actionIndex);
            this.c = tgc.x(motionEvent.getX());
            this.d = tgc.x(motionEvent.getY());
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setMeasureSpec(int i) {
        this.e = i;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setSmartDrag(Dialog dialog) {
        if (dialog instanceof BottomSheetDialog) {
            setOnTouchListener(new View.OnTouchListener(dialog, this) { // from class: com.oplus.aiunit.vision.n8k

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Dialog f7490a;
                public final /* synthetic */ ShareScrollView b;

                {
                    this.f7490a = r1;
                    this.b = r2;
                }

                /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
                    if (r4 != 3) goto L_0x0034;
                 */
                @Override // android.view.View.OnTouchListener
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
                    /*
                        r3 = this;
                        int r4 = com.oplus.gallery.sharepage.widget.ShareScrollView.f
                        java.lang.String r4 = "this$0"
                        com.oplus.gallery.sharepage.widget.ShareScrollView r0 = r3.b
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
                        int r4 = r5.getActionMasked()
                        r5 = 0
                        android.app.Dialog r3 = r3.f7490a
                        r1 = 1
                        if (r4 == r1) goto L_0x002b
                        r2 = 2
                        if (r4 == r2) goto L_0x001a
                        r0 = 3
                        if (r4 == r0) goto L_0x002b
                        goto L_0x0034
                    L_0x001a:
                        r4 = -1
                        boolean r4 = r0.canScrollVertically(r4)
                        if (r4 == 0) goto L_0x0034
                        com.google.android.material.bottomsheet.BottomSheetDialog r3 = (com.google.android.material.bottomsheet.BottomSheetDialog) r3
                        com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r3.getBehavior()
                        r3.setDraggable(r5)
                        goto L_0x0034
                    L_0x002b:
                        com.google.android.material.bottomsheet.BottomSheetDialog r3 = (com.google.android.material.bottomsheet.BottomSheetDialog) r3
                        com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r3.getBehavior()
                        r3.setDraggable(r1)
                    L_0x0034:
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n8k.onTouch(android.view.View, android.view.MotionEvent):boolean");
                }
            });
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ShareScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        this.f15509a = viewConfiguration.getScaledTouchSlop();
    }
}
