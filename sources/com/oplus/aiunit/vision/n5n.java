package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotHolder.kt */
@SourceDebugExtension({"SMAP\nSlotHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotHolder.kt\ncom/oplus/gallery/photopager/UnlimitedFrameLayout\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,237:1\n1295#2,2:238\n1295#2,2:240\n*S KotlinDebug\n*F\n+ 1 SlotHolder.kt\ncom/oplus/gallery/photopager/UnlimitedFrameLayout\n*L\n191#1:238,2\n215#1:240,2\n*E\n"})
/* loaded from: classes10.dex */
public final class n5n extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public Size f7443a = new Size(-1, -1);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n5n(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view.getVisibility() != 8) {
                int i7 = view.getLayoutParams().width;
                boolean z3 = true;
                if (i7 == -1 || i7 == -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i5 = i3 - i;
                } else {
                    i5 = view.getMeasuredWidth();
                }
                int i8 = view.getLayoutParams().height;
                if (!(i8 == -1 || i8 == -1)) {
                    z3 = false;
                }
                if (z3) {
                    i6 = i4 - i2;
                } else {
                    i6 = view.getMeasuredHeight();
                }
                view.layout(0, 0, i5, i6);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (getMeasuredWidth() == this.f7443a.getWidth() && getMeasuredHeight() == this.f7443a.getHeight()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.f7443a = new Size(getMeasuredWidth(), getMeasuredHeight());
        }
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view.getVisibility() != 8) {
                if (z) {
                    view.forceLayout();
                }
                int i5 = view.getLayoutParams().width;
                if (i5 == -2) {
                    i3 = ViewGroup.getChildMeasureSpec(0, 0, -1);
                } else if (i5 != -1) {
                    i3 = ViewGroup.getChildMeasureSpec(0, 0, view.getLayoutParams().width);
                } else {
                    i3 = ViewGroup.getChildMeasureSpec(1073741824, 0, size);
                }
                int i6 = view.getLayoutParams().height;
                if (i6 == -2) {
                    i4 = ViewGroup.getChildMeasureSpec(0, 0, -1);
                } else if (i6 != -1) {
                    i4 = ViewGroup.getChildMeasureSpec(0, 0, view.getLayoutParams().height);
                } else {
                    i4 = ViewGroup.getChildMeasureSpec(1073741824, 0, size2);
                }
                view.measure(i3, i4);
            }
        }
    }
}
