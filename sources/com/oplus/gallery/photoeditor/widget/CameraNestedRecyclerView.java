package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraNestedRecyclerView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/CameraNestedRecyclerView;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CameraNestedRecyclerView extends EditorLinearListView {
    public float F;
    public float G;
    public final CameraListNestedScrollView H;
    public final boolean O;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraNestedRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView, androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        CameraListNestedScrollView cameraListNestedScrollView = this.H;
        if (action == 0) {
            stopNestedScroll(0);
            stopNestedScroll(1);
            if (cameraListNestedScrollView != null) {
                cameraListNestedScrollView.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 2) {
            if (Math.abs(x - this.F) > Math.abs(y - this.G)) {
                if (cameraListNestedScrollView != null) {
                    cameraListNestedScrollView.requestDisallowInterceptTouchEvent(true);
                }
            } else if (cameraListNestedScrollView != null) {
                cameraListNestedScrollView.requestDisallowInterceptTouchEvent(false);
            }
        }
        this.F = motionEvent.getX();
        this.G = motionEvent.getY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.O && getChildCount() > 0) {
            int width = getWidth();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getWidth() > width) {
                    float width2 = ((float) width) / ((float) childAt.getWidth());
                    childAt.setScaleX(width2);
                    childAt.setScaleY(width2);
                }
            }
            int right = (width - (getChildAt(getChildCount() - 1).getRight() - getChildAt(0).getLeft())) / 2;
            if (right > 0) {
                offsetChildrenHorizontal(right);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraNestedRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CameraNestedRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.AutoCloseable, android.content.res.TypedArray] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CameraNestedRecyclerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>(r3, r4, r5)
            r5 = 1
            r2.setNestedScrollingEnabled(r5)
            android.view.ViewParent r5 = r2.getParent()
        L_0x0010:
            if (r5 == 0) goto L_0x001b
            boolean r0 = r5 instanceof com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView
            if (r0 != 0) goto L_0x001b
            android.view.ViewParent r5 = r5.getParent()
            goto L_0x0010
        L_0x001b:
            boolean r0 = r5 instanceof com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView
            r1 = 0
            if (r0 == 0) goto L_0x0023
            com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView r5 = (com.oplus.gallery.photoeditor.widget.CameraListNestedScrollView) r5
            goto L_0x0024
        L_0x0023:
            r5 = r1
        L_0x0024:
            r2.H = r5
            int[] r5 = com.oplus.gallery.photoeditor.R$styleable.CameraNestedRecyclerView
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r5)
            int r4 = com.oplus.gallery.photoeditor.R$styleable.CameraNestedRecyclerView_centerItems     // Catch: all -> 0x003b
            r5 = 0
            boolean r4 = r3.getBoolean(r4, r5)     // Catch: all -> 0x003b
            r2.O = r4     // Catch: all -> 0x003b
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003b
            kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r1)
            return
        L_0x003b:
            r2 = move-exception
            throw r2     // Catch: all -> 0x003d
        L_0x003d:
            r4 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r2)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.CameraNestedRecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
