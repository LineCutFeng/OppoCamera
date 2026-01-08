package com.oplus.supertext.core.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.dya;
import com.oplus.aiunit.vision.eya;
import com.oplus.aiunit.vision.ivd;
import com.oplus.aiunit.vision.til;
import com.oplus.aiunit.vision.xil;
import com.oplus.supertext.core.view.SuperTextLayout;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextLayout.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0019\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u001b\u0010\u000b\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/oplus/supertext/core/view/SuperTextLayout;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/dya;", "", "getSuperTextString", "Lcom/oplus/supertext/core/view/supertext/SuperTextView;", "getSuperTextView", "b", "Lkotlin/Lazy;", "getMSwipeView", "()Lcom/oplus/supertext/core/view/supertext/SuperTextView;", "mSwipeView", "Landroid/graphics/Matrix;", "f", "getMTempMatrix", "()Landroid/graphics/Matrix;", "mTempMatrix", "", "h", "Z", "isDebug", "()Z", "setDebug", "(Z)V", "Lcom/oplus/supertext/core/view/SuperTextLayout$a;", "onDataLoadedCallback", "Lcom/oplus/supertext/core/view/SuperTextLayout$a;", "getOnDataLoadedCallback", "()Lcom/oplus/supertext/core/view/SuperTextLayout$a;", "setOnDataLoadedCallback", "(Lcom/oplus/supertext/core/view/SuperTextLayout$a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "ostatic_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSuperTextLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextLayout.kt\ncom/oplus/supertext/core/view/SuperTextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes5.dex */
public final class SuperTextLayout extends FrameLayout implements dya {
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public View f16011a;
    public boolean c;
    public ivd g;
    public boolean h;
    public COUIToolTips i;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final float d = 1.0f;
    public final float[] e = new float[9];
    public final Lazy f = LazyKt.lazy(til.INSTANCE);

    /* compiled from: SuperTextLayout.kt */
    /* loaded from: classes5.dex */
    public interface a {
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0044 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Number, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SuperTextLayout(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = "attrs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            r3.<init>(r4, r5)
            com.oplus.supertext.core.view.a r4 = new com.oplus.supertext.core.view.a
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.b = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.d = r4
            r4 = 9
            float[] r4 = new float[r4]
            r3.e = r4
            com.oplus.aiunit.vision.til r4 = com.oplus.aiunit.vision.til.INSTANCE
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.f = r4
            android.content.Context r4 = r3.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r5 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            android.content.SharedPreferences r4 = android.preference.PreferenceManager.getDefaultSharedPreferences(r4)
            java.lang.String r1 = "getDefaultSharedPreferences(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            boolean r1 = r0 instanceof java.lang.Integer     // Catch: Exception -> 0x006c
            java.lang.String r2 = "sliding_selection_count"
            if (r1 == 0) goto L_0x0058
            int r1 = r0.intValue()     // Catch: Exception -> 0x006c
            int r4 = r4.getInt(r2, r1)     // Catch: Exception -> 0x006c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: Exception -> 0x006c
            goto L_0x0084
        L_0x0058:
            boolean r1 = r0 instanceof java.lang.Boolean     // Catch: Exception -> 0x006c
            if (r1 == 0) goto L_0x0084
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: Exception -> 0x006c
            boolean r1 = r1.booleanValue()     // Catch: Exception -> 0x006c
            boolean r4 = r4.getBoolean(r2, r1)     // Catch: Exception -> 0x006c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)     // Catch: Exception -> 0x006c
            goto L_0x0084
        L_0x006c:
            r4 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "err = "
            r1.<init>(r2)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "SuperTextPrefUtils"
            com.oplus.aiunit.vision.c0c.b(r1, r4)
        L_0x0084:
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            r0 = 2
            r1 = 1
            if (r4 >= r0) goto L_0x0090
            r4 = r1
            goto L_0x0091
        L_0x0090:
            r4 = r5
        L_0x0091:
            if (r4 != 0) goto L_0x0095
            r4 = 0
            goto L_0x00ba
        L_0x0095:
            com.coui.appcompat.tooltips.COUIToolTips r4 = new com.coui.appcompat.tooltips.COUIToolTips
            android.content.Context r0 = r3.getContext()
            r4.<init>(r0)
            r4.setDismissOnTouchOutside(r5)
            android.content.Context r5 = r3.getContext()
            android.content.res.Resources r5 = r5.getResources()
            int r0 = com.oplus.supertext.ostatic.R$string.long_press_and_swipe_to_select_text
            java.lang.String r5 = r5.getString(r0)
            r4.setContent(r5)
            com.oplus.aiunit.vision.ril r5 = new com.oplus.aiunit.vision.ril
            r5.<init>()
            r4.setOnDismissListener(r5)
        L_0x00ba:
            r3.i = r4
            r3.c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.supertext.core.view.SuperTextLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static void c(SuperTextLayout superTextLayout, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(superTextLayout, "this$0");
        SuperTextView mSwipeView = superTextLayout.getMSwipeView();
        mSwipeView.post(new Runnable(i3, i, i4, i2) { // from class: com.oplus.aiunit.vision.sil
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = SuperTextLayout.j;
                SuperTextView superTextView = SuperTextView.this;
                Intrinsics.checkNotNullParameter(superTextView, "$it");
                ViewGroup.LayoutParams layoutParams = superTextView.getLayoutParams();
                layoutParams.width = this.b - this.c;
                layoutParams.height = this.d - this.e;
                superTextView.requestLayout();
            }
        });
    }

    private final SuperTextView getMSwipeView() {
        return (SuperTextView) this.b.getValue();
    }

    private final Matrix getMTempMatrix() {
        return (Matrix) this.f.getValue();
    }

    @Override // com.oplus.aiunit.vision.dya
    public final void a(Matrix matrix) {
        boolean z;
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        SuperTextView mSwipeView = getMSwipeView();
        float f = this.d;
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Matrix mTempMatrix = getMTempMatrix();
            mTempMatrix.set(matrix);
            float[] fArr = this.e;
            mTempMatrix.getValues(fArr);
            float f2 = fArr[0] * f;
            fArr[0] = f2;
            fArr[4] = f2;
            mTempMatrix.setValues(fArr);
            matrix = mTempMatrix;
        }
        mSwipeView.setMatrix(matrix);
    }

    @Override // com.oplus.aiunit.vision.dya
    public final void b() {
        getMSwipeView().h();
    }

    public final a getOnDataLoadedCallback() {
        return null;
    }

    public final String getSuperTextString() {
        return getMSwipeView().getSuperTextString();
    }

    public final SuperTextView getSuperTextView() {
        return getMSwipeView();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.c) {
            View childAt = getChildAt(0);
            this.f16011a = childAt;
            if (childAt != null) {
                childAt.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.qil
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        SuperTextLayout.c(SuperTextLayout.this, i, i2, i3, i4);
                    }
                });
            }
            View view = this.f16011a;
            if (view != null && (view instanceof eya)) {
                ((eya) view).setImageStatusListener(this);
            }
            addView(getMSwipeView(), new FrameLayout.LayoutParams(-2, -2));
            this.c = false;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.g = new ivd(context, getMSwipeView(), this.f16011a);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIToolTips cOUIToolTips = this.i;
        if (cOUIToolTips != null) {
            cOUIToolTips.dismiss();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g != null) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View view;
        ivd ivd = this.g;
        if (ivd == null) {
            return super.onTouchEvent(motionEvent);
        }
        SuperTextView superTextView = ivd.f5648a;
        if (superTextView == null || (view = ivd.b) == null) {
            return true;
        }
        superTextView.f.getClass();
        if (motionEvent == null) {
            return true;
        }
        PointF pointF = ivd.g;
        pointF.set(motionEvent.getRawX(), motionEvent.getRawY());
        long uptimeMillis = SystemClock.uptimeMillis();
        int actionMasked = motionEvent.getActionMasked();
        PointF pointF2 = ivd.f;
        xil xil = superTextView.d;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 5) {
                        if (!ivd.i) {
                            view.onTouchEvent(MotionEvent.obtain(ivd.d));
                        }
                        if (Intrinsics.areEqual(ivd.c, superTextView)) {
                            superTextView.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, pointF2.x, pointF2.y, 0));
                            ivd.c = view;
                            view.onTouchEvent(MotionEvent.obtain(ivd.d));
                            ivd.i = true;
                        }
                    }
                } else if (ivd.h) {
                    Intrinsics.checkNotNullParameter(pointF2, "p1");
                    Intrinsics.checkNotNullParameter(pointF, "p2");
                    float f = pointF2.x;
                    float f2 = pointF2.y;
                    float f3 = f - pointF.x;
                    float f4 = f2 - pointF.y;
                    if (((float) Math.sqrt((double) Math.abs((f4 * f4) + (f3 * f3)))) > ((float) ivd.e)) {
                        ivd.h = false;
                        if (Intrinsics.areEqual(ivd.c, superTextView) && !superTextView.e.a() && ivd.j == xil.q()) {
                            superTextView.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, pointF.x, pointF.y, 0));
                            ivd.c = view;
                            view.onTouchEvent(MotionEvent.obtain(ivd.d));
                            ivd.i = true;
                        }
                    }
                }
            } else if (!superTextView.getDoubleClickEnable() && Intrinsics.areEqual(ivd.c, superTextView) && !xil.q()) {
                superTextView.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, pointF2.x, pointF2.y, 0));
                ivd.c = view;
                view.onTouchEvent(MotionEvent.obtain(ivd.d));
                ivd.i = true;
            }
            View view2 = ivd.c;
            if (view2 == null) {
                return true;
            }
            view2.onTouchEvent(motionEvent);
            return true;
        }
        ivd.d = MotionEvent.obtain(motionEvent);
        pointF2.set(pointF);
        ivd.h = true;
        ivd.j = xil.q();
        if (superTextView.onTouchEvent(ivd.d)) {
            ivd.c = superTextView;
            return true;
        }
        ivd.c = view;
        ivd.i = true;
        return view.onTouchEvent(ivd.d);
    }

    public final void setDebug(boolean z) {
        this.h = z;
    }

    public final void setOnDataLoadedCallback(a aVar) {
    }
}
