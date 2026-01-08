package com.oplus.gallery.albumsetpage.allalbum.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.oplus.gallery.basebiz.widget.ExceptionRecycleView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainAlbumTabHorizontalRecyclerView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/view/MainAlbumTabHorizontalRecyclerView;", "Lcom/oplus/gallery/basebiz/widget/ExceptionRecycleView;", "", "d", "Lkotlin/Lazy;", "getTouchSlop", "()I", "touchSlop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MainAlbumTabHorizontalRecyclerView extends ExceptionRecycleView {
    public float b;
    public float c;
    public final Lazy d;
    public boolean e;

    /* compiled from: MainAlbumTabHorizontalRecyclerView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ViewConfiguration.get(this.$context).getScaledTouchSlop());
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabHorizontalRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getTouchSlop() {
        return ((Number) this.d.getValue()).intValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0086, code lost:
        if (getScrollState() != 2) goto L_0x0059;
     */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 0
            boolean r0 = com.oplus.aiunit.vision.zln.a(r5, r1, r0)
            r2 = 2
            if (r0 != 0) goto L_0x0022
            r0 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = com.oplus.aiunit.vision.zln.a(r5, r1, r0)
            if (r0 != 0) goto L_0x0022
            int r0 = r5.getScrollState()
            if (r0 == r2) goto L_0x0022
            boolean r5 = super.onInterceptTouchEvent(r6)
            return r5
        L_0x0022:
            int r0 = r6.getAction()
            r3 = 1
            if (r0 == 0) goto L_0x0065
            if (r0 == r2) goto L_0x002d
        L_0x002b:
            r0 = r3
            goto L_0x0089
        L_0x002d:
            float r0 = r6.getX()
            float r2 = r5.b
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r2 = r6.getY()
            float r4 = r5.c
            float r2 = r2 - r4
            float r2 = java.lang.Math.abs(r2)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x005b
            int r0 = r5.getTouchSlop()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x005b
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L_0x0059
            r0.requestDisallowInterceptTouchEvent(r1)
        L_0x0059:
            r0 = r1
            goto L_0x0089
        L_0x005b:
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L_0x002b
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L_0x002b
        L_0x0065:
            r5.e = r1
            float r0 = r6.getX()
            r5.b = r0
            float r0 = r6.getY()
            r5.c = r0
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L_0x007c
            r0.requestDisallowInterceptTouchEvent(r3)
        L_0x007c:
            int r0 = r5.getScrollState()
            if (r0 == 0) goto L_0x002b
            int r0 = r5.getScrollState()
            if (r0 != r2) goto L_0x0059
            goto L_0x002b
        L_0x0089:
            if (r0 == 0) goto L_0x0092
            boolean r5 = super.onInterceptTouchEvent(r6)
            if (r5 == 0) goto L_0x0092
            r1 = r3
        L_0x0092:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.view.MainAlbumTabHorizontalRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.basebiz.widget.ExceptionRecycleView, androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float abs;
        ViewParent parent;
        boolean z2 = false;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = false;
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
            if (getScrollState() == 2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 2) {
            float abs2 = Math.abs(motionEvent.getX() - this.b);
            float abs3 = Math.abs(motionEvent.getY() - this.c);
            if (this.e) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
            } else if (abs3 < abs2 || abs3 < ((float) getTouchSlop())) {
                ViewParent parent3 = getParent();
                if (parent3 != null) {
                    parent3.requestDisallowInterceptTouchEvent(true);
                }
            } else {
                ViewParent parent4 = getParent();
                if (parent4 != null) {
                    parent4.requestDisallowInterceptTouchEvent(false);
                }
                z = false;
                if (z && super.onTouchEvent(motionEvent)) {
                    z2 = true;
                }
                if (z2 && !this.e && 2 == motionEvent.getAction()) {
                    abs = Math.abs(motionEvent.getX() - this.b);
                    if (abs >= Math.abs(motionEvent.getY() - this.c) && abs >= ((float) getTouchSlop())) {
                        this.e = true;
                    }
                }
                return z2;
            }
        }
        z = true;
        if (z) {
            z2 = true;
        }
        if (z2) {
            abs = Math.abs(motionEvent.getX() - this.b);
            if (abs >= Math.abs(motionEvent.getY() - this.c)) {
                this.e = true;
            }
        }
        return z2;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabHorizontalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MainAlbumTabHorizontalRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabHorizontalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt.lazy(new a(context));
    }
}
