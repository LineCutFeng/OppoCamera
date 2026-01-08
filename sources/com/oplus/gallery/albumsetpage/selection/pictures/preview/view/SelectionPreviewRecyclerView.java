package com.oplus.gallery.albumsetpage.selection.pictures.preview.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.baidu.mapauto.auth.net.a;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewRecyclerView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/view/SelectionPreviewRecyclerView;", "Landroidx/recyclerview/widget/COUIRecyclerView;", "", a.b, "I", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "currentPosition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionPreviewRecyclerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewRecyclerView.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/view/SelectionPreviewRecyclerView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,156:1\n40#2:157\n56#2:158\n147#2,8:159\n147#2,8:167\n147#2,8:175\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewRecyclerView.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/view/SelectionPreviewRecyclerView\n*L\n57#1:157\n57#1:158\n147#1:159,8\n150#1:167,8\n153#1:175,8\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPreviewRecyclerView extends COUIRecyclerView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f13399a;
    public boolean b;
    public final int c;
    public float d;
    public float e;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectionPreviewRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ac A[LOOP:0: B:25:0x0052->B:42:0x00ac, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00af A[EDGE_INSN: B:48:0x00af->B:44:0x00af ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View b(float r14, float r15) {
        /*
            r13 = this;
            int r0 = r13.getChildCount()
            r1 = 0
            if (r0 > 0) goto L_0x0008
            return r1
        L_0x0008:
            r2 = 0
            int r3 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r3 < 0) goto L_0x0027
            int r3 = r13.getWidth()
            float r3 = (float) r3
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0027
            int r2 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0027
            int r2 = r13.getHeight()
            float r2 = (float) r2
            int r2 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0027
            r2 = r5
            goto L_0x0028
        L_0x0027:
            r2 = r4
        L_0x0028:
            int r3 = r13.getWidth()
            int r3 = r3 >> 2
            float r3 = (float) r3
            int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0038
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r4, r0)
            goto L_0x003d
        L_0x0038:
            int r0 = r0 - r5
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.downTo(r0, r4)
        L_0x003d:
            int r3 = r0.getFirst()
            int r4 = r0.getLast()
            int r0 = r0.getStep()
            if (r0 <= 0) goto L_0x004d
            if (r3 <= r4) goto L_0x0051
        L_0x004d:
            if (r0 >= 0) goto L_0x00ae
            if (r4 > r3) goto L_0x00ae
        L_0x0051:
            r6 = r1
        L_0x0052:
            android.view.View r7 = r13.getChildAt(r3)
            if (r7 != 0) goto L_0x0059
            return r1
        L_0x0059:
            int r8 = r7.getLeft()
            int r9 = r7.getRight()
            int r10 = r7.getTop()
            int r11 = r7.getBottom()
            if (r2 == 0) goto L_0x0075
            float r12 = (float) r10
            int r12 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r12 < 0) goto L_0x0075
            float r12 = (float) r11
            int r12 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r12 <= 0) goto L_0x0077
        L_0x0075:
            if (r2 != 0) goto L_0x00a7
        L_0x0077:
            int r8 = r8 + r9
            int r8 = r8 >> r5
            float r8 = (float) r8
            float r8 = r14 - r8
            double r8 = (double) r8
            int r10 = r10 + r11
            int r10 = r10 >> r5
            float r10 = (float) r10
            float r10 = r15 - r10
            double r10 = (double) r10
            double r8 = java.lang.Math.hypot(r8, r10)
            float r8 = (float) r8
            double r8 = (double) r8
            double r8 = java.lang.Math.sqrt(r8)
            float r8 = (float) r8
            if (r6 == 0) goto L_0x009e
            java.lang.Object r9 = r6.getSecond()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            int r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x00af
        L_0x009e:
            java.lang.Float r6 = java.lang.Float.valueOf(r8)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r7, r6)
            goto L_0x00aa
        L_0x00a7:
            if (r6 == 0) goto L_0x00aa
            goto L_0x00af
        L_0x00aa:
            if (r3 == r4) goto L_0x00af
            int r3 = r3 + r0
            goto L_0x0052
        L_0x00ae:
            r6 = r1
        L_0x00af:
            if (r6 == 0) goto L_0x00b8
            java.lang.Object r13 = r6.getFirst()
            r1 = r13
            android.view.View r1 = (android.view.View) r1
        L_0x00b8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView.b(float, float):android.view.View");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r0 != 3) goto L_0x0065;
     */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "motionEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getAction()
            if (r0 == 0) goto L_0x0059
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0051
            r3 = 2
            if (r0 == r3) goto L_0x0016
            r2 = 3
            if (r0 == r2) goto L_0x0051
            goto L_0x0065
        L_0x0016:
            float r0 = r7.getX()
            float r3 = r7.getY()
            int r4 = r6.getScrollState()
            if (r4 == r2) goto L_0x0065
            float r4 = r6.d
            float r0 = r0 - r4
            float r4 = r6.e
            float r3 = r3 - r4
            float r4 = java.lang.Math.abs(r0)
            int r5 = r6.c
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0049
            float r0 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x0049
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L_0x0065
        L_0x0049:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L_0x0065
        L_0x0051:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L_0x0065
        L_0x0059:
            float r0 = r7.getX()
            r6.d = r0
            float r0 = r7.getY()
            r6.e = r0
        L_0x0065:
            boolean r6 = super.dispatchTouchEvent(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final int getCurrentPosition() {
        return this.f13399a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth() / 2;
        if (this.b) {
            this.b = false;
            setPaddingRelative(measuredWidth, getPaddingTop(), measuredWidth, getPaddingBottom());
        }
        if (getPaddingStart() > measuredWidth) {
            setPaddingRelative(measuredWidth, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
        if (getPaddingEnd() > measuredWidth) {
            setPaddingRelative(getPaddingStart(), getPaddingTop(), measuredWidth, getPaddingBottom());
        }
    }

    public final void setCurrentPosition(int i) {
        this.f13399a = i;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectionPreviewRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SelectionPreviewRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectionPreviewRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13399a = -1;
        this.b = true;
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.auj
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = SelectionPreviewRecyclerView.f;
                SelectionPreviewRecyclerView selectionPreviewRecyclerView = SelectionPreviewRecyclerView.this;
                Intrinsics.checkNotNullParameter(selectionPreviewRecyclerView, "this$0");
                if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
                    selectionPreviewRecyclerView.getClass();
                    selectionPreviewRecyclerView.addOnLayoutChangeListener(new buj(selectionPreviewRecyclerView));
                }
            }
        });
    }
}
