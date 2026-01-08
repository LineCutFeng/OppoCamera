package com.oplus.gallery.explorepage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.g36;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: SingleLineLayout.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0004R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR0\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0005\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\tR0\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/explorepage/view/SingleLineLayout;", "Landroid/view/ViewGroup;", "", "value", com.baidu.mapauto.auth.net.a.b, "I", "getGap", "()I", "setGap", "(I)V", "gap", "b", "getMaxCount", "setMaxCount", "maxCount", "c", "getOrientation", "setOrientation", "getOrientation$annotations", "()V", "orientation", "Lkotlin/Function1;", "", "d", "Lkotlin/jvm/functions/Function1;", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "setOnItemClick", "(Lkotlin/jvm/functions/Function1;)V", "onItemClick", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSingleLineLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleLineLayout.kt\ncom/oplus/gallery/explorepage/view/SingleLineLayout\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,188:1\n62#2,4:189\n55#2,4:193\n*S KotlinDebug\n*F\n+ 1 SingleLineLayout.kt\ncom/oplus/gallery/explorepage/view/SingleLineLayout\n*L\n126#1:189,4\n153#1:193,4\n*E\n"})
/* loaded from: classes8.dex */
public final class SingleLineLayout extends ViewGroup {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f13943a;
    public int b;
    public int c;
    public Function1<? super Integer, Unit> d;
    public final g36 e;

    /* compiled from: SingleLineLayout.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ViewGroup.MarginLayoutParams {
        public a() {
            super(-2, -2);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleLineLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public final int getGap() {
        return this.f13943a;
    }

    public final int getMaxCount() {
        return this.b;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> */
    public final Function1<Integer, Unit> getOnItemClick() {
        return this.d;
    }

    public final int getOrientation() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (this.b > 0) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (getLayoutDirection() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.c == 0) {
                int paddingStart = (i9 - getPaddingStart()) - getPaddingEnd();
                int i11 = this.b;
                int roundToInt = MathKt.roundToInt((((float) (paddingStart - ((i11 - 1) * this.f13943a))) * 1.0f) / ((float) i11));
                if (z2) {
                    i5 = i9 - getPaddingRight();
                } else {
                    i5 = getPaddingLeft();
                }
                int childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (z2) {
                        int i13 = i5 - roundToInt;
                        if (i12 != this.b - 1 || i5 == 0) {
                            i8 = i5;
                        } else {
                            i13 = 0;
                            i8 = roundToInt;
                        }
                        childAt.layout(i13, 0, i8, 0 + i10);
                        i5 -= this.f13943a + roundToInt;
                    } else {
                        int i14 = i5 + roundToInt;
                        if (i12 != this.b - 1 || i14 == i9) {
                            i6 = i14;
                            i7 = i5;
                        } else {
                            i7 = i9 - roundToInt;
                            i6 = i9;
                        }
                        childAt.layout(i7, 0, i6, 0 + i10);
                        i5 = this.f13943a + roundToInt + i5;
                    }
                }
                return;
            }
            int paddingStart2 = getPaddingStart();
            int paddingEnd = (i9 - paddingStart2) - getPaddingEnd();
            int childCount2 = getChildCount();
            float f2 = 0.0f;
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                int measuredHeight = childAt2.getMeasuredHeight();
                childAt2.layout(paddingStart2, (int) f2, paddingEnd, (int) (((float) measuredHeight) + f2));
                f2 += (float) (measuredHeight + this.f13943a);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (getChildCount() <= 0) {
            setMeasuredDimension(size, getPaddingBottom() + getPaddingTop());
            return;
        }
        int i3 = 0;
        if (this.c == 0) {
            int size2 = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i4 = this.b;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - ((i4 - 1) * this.f13943a)) / i4, 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, mode2);
            int min = Math.min(getChildCount(), this.b);
            int i5 = 0;
            while (i3 < min) {
                View childAt = getChildAt(i3);
                measureChildWithMargins(childAt, makeMeasureSpec, getPaddingEnd() + getPaddingStart(), makeMeasureSpec2, getPaddingBottom() + getPaddingTop());
                i5 = RangesKt.coerceAtLeast(i5, childAt.getMeasuredHeight());
                i3++;
            }
            setMeasuredDimension(size, i5);
            return;
        }
        int childCount = ((getChildCount() - 1) * this.f13943a) + getPaddingBottom() + getPaddingTop();
        int min2 = Math.min(getChildCount(), this.b);
        while (i3 < min2) {
            View childAt2 = getChildAt(i3);
            measureChildWithMargins(childAt2, View.MeasureSpec.makeMeasureSpec(size, mode), getPaddingEnd() + getPaddingStart(), i2, getPaddingBottom() + getPaddingTop());
            childCount += childAt2.getMeasuredHeight();
            i3++;
        }
        setMeasuredDimension(size, childCount);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view != null) {
            view.setOnClickListener(this.e);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public final void setGap(int i) {
        if (this.f13943a != i) {
            this.f13943a = i;
            requestLayout();
        }
    }

    public final void setMaxCount(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    public final void setOnItemClick(Function1<? super Integer, Unit> function1) {
        this.d = function1;
    }

    public final void setOrientation(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleLineLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleLineLayout(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SingleLineLayout(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            com.oplus.aiunit.vision.g36 r2 = new com.oplus.aiunit.vision.g36
            r3 = 2
            r2.<init>(r1, r3)
            r1.e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.view.SingleLineLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }
}
