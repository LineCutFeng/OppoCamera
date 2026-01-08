package com.oplus.gallery.photopager.viewpager.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import androidx.annotation.Size;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mim;
import com.oplus.aiunit.vision.n6f;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: COUIPhotoViewPager.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u00040123B\u0011\b\u0016\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b)\u0010-B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010.\u001a\u00020\u001a¢\u0006\u0004\b)\u0010/J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager;", "Lcom/oplus/gallery/photopager/viewpager/widget/ViewPager;", "Lcom/oplus/gallery/photopager/viewpager/widget/ViewPager$i;", "transformer", "", "setPageTransformer", "Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;", "v", "Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;", "getSmoothScroller", "()Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;", "setSmoothScroller", "(Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;)V", "smoothScroller", "", "x", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getFastSlidingSpeedThreshold", "()F", "setFastSlidingSpeedThreshold", "(F)V", "fastSlidingSpeedThreshold", "y", "Lkotlin/Lazy;", "getFastSlidingNextPagerDistance", "fastSlidingNextPagerDistance", "", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getTouchSlop", "()I", "touchSlop", "Lcom/oplus/aiunit/vision/el2;", "O", "Lcom/oplus/aiunit/vision/el2;", "getScrollerParameter", "()Lcom/oplus/aiunit/vision/el2;", "setScrollerParameter", "(Lcom/oplus/aiunit/vision/el2;)V", "scrollerParameter", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
/* loaded from: classes10.dex */
public final class COUIPhotoViewPager extends ViewPager {
    public static final PathInterpolator P = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public final float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public VelocityTracker H;
    public el2 O;
    public RecyclerView.SmoothScroller v;
    public c w;
    public float x;
    public final Lazy y;
    public final Lazy z;

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public final class a extends COUILinearLayoutManager {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(iArr, "extraLayoutSpace");
            COUIPhotoViewPager cOUIPhotoViewPager = COUIPhotoViewPager.this;
            int offscreenPageLimit = cOUIPhotoViewPager.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int pageSize = cOUIPhotoViewPager.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            COUIPhotoViewPager.this.t.getClass();
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                super.onLayoutChildren(recycler, state);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("COUIPhotoViewPager", "onLayoutChildren: ", r1);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            COUIPhotoViewPager.this.t.getClass();
            return super.performAccessibilityAction(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(view, "child");
            Intrinsics.checkNotNullParameter(rect, "rect");
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            Unit unit;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(state, "state");
            RecyclerView.SmoothScroller smoothScroller = COUIPhotoViewPager.this.getSmoothScroller();
            if (smoothScroller != null) {
                smoothScroller.setTargetPosition(i);
                startSmoothScroll(smoothScroller);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                super.smoothScrollToPosition(recyclerView, state, i);
            }
        }
    }

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public final class b extends COUIPhotoPagerSnapHelper {
        public final /* synthetic */ COUIPhotoViewPager h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(COUIPhotoViewPager cOUIPhotoViewPager, COUIPhotoViewPager cOUIPhotoViewPager2) {
            super(cOUIPhotoViewPager2);
            Intrinsics.checkNotNullParameter(cOUIPhotoViewPager2, "pager");
            this.h = cOUIPhotoViewPager;
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
            if (this.h.n.f7695a.m) {
                return null;
            }
            return super.findSnapView(layoutManager);
        }
    }

    /* compiled from: COUIPhotoViewPager.kt */
    @SourceDebugExtension({"SMAP\nCOUIPhotoViewPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIPhotoViewPager.kt\ncom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager$COUIRecyclerViewImp\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,635:1\n17#2,6:636\n29#3:642\n81#4:643\n*S KotlinDebug\n*F\n+ 1 COUIPhotoViewPager.kt\ncom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager$COUIRecyclerViewImp\n*L\n510#1:636,6\n547#1:642\n547#1:643\n*E\n"})
    /* loaded from: classes10.dex */
    public final class c extends COUIPhotoPagerRecyclerView {
        public final /* synthetic */ COUIPhotoViewPager e;

        /* compiled from: COUIPhotoViewPager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isHandled;
            final /* synthetic */ COUIPhotoViewPager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(COUIPhotoViewPager cOUIPhotoViewPager, boolean z) {
                super(0);
                this.this$0 = cOUIPhotoViewPager;
                this.$isHandled = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onInterceptTouchEvent isUserInputEnabled=" + this.this$0.r + " isHandled=" + this.$isHandled;
            }
        }

        /* compiled from: COUIPhotoViewPager.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isHandled;
            final /* synthetic */ COUIPhotoViewPager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(COUIPhotoViewPager cOUIPhotoViewPager, boolean z) {
                super(0);
                this.this$0 = cOUIPhotoViewPager;
                this.$isHandled = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onTouchEvent isUserInputEnabled=" + this.this$0.r + " isHandled=" + this.$isHandled;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(COUIPhotoViewPager cOUIPhotoViewPager, COUIPhotoViewPager cOUIPhotoViewPager2, Context context) {
            super(cOUIPhotoViewPager2, context);
            Intrinsics.checkNotNullParameter(cOUIPhotoViewPager2, "viewPager");
            Intrinsics.checkNotNullParameter(context, "context");
            this.e = cOUIPhotoViewPager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final CharSequence getAccessibilityClassName() {
            this.e.t.getClass();
            CharSequence accessibilityClassName = super.getAccessibilityClassName();
            Intrinsics.checkNotNullExpressionValue(accessibilityClassName, "getAccessibilityClassName(...)");
            return accessibilityClassName;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(accessibilityEvent, NotificationCompat.CATEGORY_EVENT);
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            COUIPhotoViewPager cOUIPhotoViewPager = this.e;
            accessibilityEvent.setFromIndex(cOUIPhotoViewPager.d);
            accessibilityEvent.setToIndex(cOUIPhotoViewPager.d);
            accessibilityEvent.setSource(ViewPager.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, "ev");
            COUIPhotoViewPager cOUIPhotoViewPager = this.e;
            if (!cOUIPhotoViewPager.r || !super.onInterceptTouchEvent(motionEvent)) {
                z = false;
            } else {
                z = true;
            }
            if (bi8.O()) {
                kg8.c("COUIPhotoViewPager", 5, new a(cOUIPhotoViewPager, z));
            }
            return z;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            COUIPhotoViewPager cOUIPhotoViewPager = this.e;
            if (!cOUIPhotoViewPager.r || !super.onTouchEvent(motionEvent)) {
                z = false;
            } else {
                z = true;
            }
            if (bi8.O()) {
                kg8.c("COUIPhotoViewPager", 5, new b(cOUIPhotoViewPager, z));
            }
            return z;
        }
    }

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchTouchEvent action=" + MotionEvent.actionToString(this.$event.getAction());
        }
    }

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ COUIPhotoViewPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(COUIPhotoViewPager cOUIPhotoViewPager) {
            super(0);
            this.this$0 = cOUIPhotoViewPager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.getContext().getResources().getDimension(R$dimen.photopage_coui_fast_sliding_next_pager_distance_threshold));
        }
    }

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ COUIPhotoViewPager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(COUIPhotoViewPager cOUIPhotoViewPager) {
            super(0);
            this.this$0 = cOUIPhotoViewPager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.this$0.getContext().getResources().getDimension(R$dimen.photopage_coui_recycle_touch_slop_threshold));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIPhotoViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = 3800.0f;
        this.y = LazyKt.lazy(new f(this));
        this.z = LazyKt.lazy(new g(this));
        this.A = 2.0f;
        COUIRecyclerView cOUIRecyclerView = null;
        this.O = new el2(null, 350, P, 500);
        RecyclerView recyclerView = this.j;
        cOUIRecyclerView = recyclerView instanceof COUIRecyclerView ? (COUIRecyclerView) recyclerView : cOUIRecyclerView;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setCustomTouchSlop(getTouchSlop());
        }
    }

    private final float getFastSlidingNextPagerDistance() {
        return ((Number) this.y.getValue()).floatValue();
    }

    private final int getTouchSlop() {
        return ((Number) this.z.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
    public final LinearLayoutManager c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new a(context);
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
    public final PagerSnapHelper d(ViewPager viewPager) {
        return new b(this, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null) {
            if (bi8.O()) {
                kg8.c("COUIPhotoViewPager", 3, new e(motionEvent));
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.B = motionEvent.getX();
                this.C = motionEvent.getY();
            } else if (action == 1 || action == 3) {
                this.D = motionEvent.getX() - this.B;
                this.E = motionEvent.getY() - this.C;
                VelocityTracker velocityTracker2 = this.H;
                if (velocityTracker2 != null) {
                    velocityTracker2.computeCurrentVelocity(1000);
                    this.F = velocityTracker2.getXVelocity();
                    this.G = velocityTracker2.getYVelocity();
                    velocityTracker2.recycle();
                }
                this.H = null;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.VelocityTracker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.reflect.AccessibleObject, java.lang.Object, java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.recyclerview.widget.RecyclerView e(android.content.Context r11) {
        /*
        // Method dump skipped, instructions count: 388
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.viewpager.widget.COUIPhotoViewPager.e(android.content.Context):androidx.recyclerview.widget.RecyclerView");
    }

    public final float getFastSlidingSpeedThreshold() {
        return this.x;
    }

    public final el2 getScrollerParameter() {
        return this.O;
    }

    public final RecyclerView.SmoothScroller getSmoothScroller() {
        return this.v;
    }

    public final int j(int i, int i2, int i3, boolean z) {
        boolean z2;
        float f2;
        int i4;
        if (i3 <= 0) {
            return 0;
        }
        float[] fArr = new float[2];
        if (z) {
            k(fArr);
            fArr[0] = ((float) getWidth()) - fArr[0];
            fArr[1] = ((float) getHeight()) - fArr[1];
        } else {
            l(fArr);
        }
        RecyclerView.LayoutManager layoutManager = this.j.getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i4 = Math.abs(i);
            f2 = fArr[0];
        } else {
            i4 = Math.abs(i2);
            f2 = fArr[1];
        }
        return RangesKt.coerceAtMost((int) ((((float) i4) / f2) * ((float) i3)), i3);
    }

    public final void k(@Size(2) float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "fastDistanceArray");
        fArr[0] = getFastSlidingNextPagerDistance();
        fArr[1] = getFastSlidingNextPagerDistance();
    }

    public final void l(@Size(2) float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "slowDistanceArray");
        float f2 = this.A;
        if (f2 <= 0.0f) {
            f2 = 2.0f;
        }
        fArr[0] = ((float) getWidth()) / f2;
        fArr[1] = ((float) getHeight()) / f2;
    }

    public final void setFastSlidingSpeedThreshold(float f2) {
        this.x = f2;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager
    public void setPageTransformer(ViewPager.i iVar) {
        RecyclerView.ItemAnimator itemAnimator;
        c cVar = this.w;
        if (cVar != null) {
            itemAnimator = cVar.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        super.setPageTransformer(iVar);
        c cVar2 = this.w;
        if (cVar2 != null) {
            cVar2.setItemAnimator(itemAnimator);
        }
    }

    public final void setScrollerParameter(el2 el2) {
        Intrinsics.checkNotNullParameter(el2, "<set-?>");
        this.O = el2;
    }

    public final void setSmoothScroller(RecyclerView.SmoothScroller smoothScroller) {
        this.v = smoothScroller;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public COUIPhotoViewPager(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public COUIPhotoViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* compiled from: COUIPhotoViewPager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends PhotoRecyclerItemAnimator {
        public static final COUISpringInterpolator l = n6f.f7458a;

        static {
            COUISpringInterpolator cOUISpringInterpolator = n6f.f7458a;
        }

        public d() {
            setSupportsChangeAnimations(false);
            setMoveDuration(400);
            setRemoveDuration(200);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
        public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            viewHolder.itemView.animate().setInterpolator(l);
            return super.animateMove(viewHolder, i, i2, i3, i4);
        }

        @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
        public final boolean animatePersistence(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(itemHolderInfo, "preInfo");
            Intrinsics.checkNotNullParameter(itemHolderInfo2, "postInfo");
            ViewParent parent = viewHolder.itemView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            if (itemHolderInfo2.right <= 0 || itemHolderInfo2.left >= view.getWidth()) {
                dispatchAnimationFinished(viewHolder);
                return false;
            } else if (itemHolderInfo2.bottom > 0 && itemHolderInfo2.top < view.getHeight()) {
                return super.animatePersistence(viewHolder, itemHolderInfo, itemHolderInfo2);
            } else {
                dispatchAnimationFinished(viewHolder);
                return false;
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator
        public final void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.0f);
            cOUISpringForce.setResponse(0.25f);
            cOUISpringForce.setFinalPosition(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.ALPHA).setStartVelocity(0.0f).setSpring(cOUISpringForce);
            COUISpringForce cOUISpringForce2 = new COUISpringForce();
            cOUISpringForce2.setBounce(0.0f);
            cOUISpringForce2.setResponse(0.25f);
            cOUISpringForce2.setFinalPosition(0.6f);
            COUISpringAnimation spring2 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_X).setStartVelocity(0.0f).setSpring(cOUISpringForce2);
            COUISpringAnimation spring3 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_Y).setStartVelocity(0.0f).setSpring(cOUISpringForce2);
            PhotoRecyclerItemAnimator.e eVar = new PhotoRecyclerItemAnimator.e(this, viewHolder);
            this.j.add(viewHolder);
            mim mim = new mim();
            Intrinsics.checkNotNull(spring2);
            mim.b("scaleAnimationX", spring2);
            Intrinsics.checkNotNull(spring3);
            mim.b("scaleAnimationY", spring3);
            Intrinsics.checkNotNull(spring);
            mim.b("alphaAnimation", spring);
            mim.a(new a(this, viewHolder, eVar));
            mim.c();
            eVar.b.dispatchRemoveStarting(eVar.f14490a);
        }

        @Override // androidx.recyclerview.widget.SimpleItemAnimator
        public final void onRemoveFinished(RecyclerView.ViewHolder viewHolder) {
            super.onRemoveFinished(viewHolder);
            if (viewHolder != null) {
                boolean z = OplusJankWrapper.f13292a;
                Context context = viewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                OplusJankWrapper.c(context, 16, "DELETE_PHOTO_ANIMATION", OplusJankWrapper.ScrollState.Idle);
            }
        }

        @Override // androidx.recyclerview.widget.SimpleItemAnimator
        public final void onRemoveStarting(RecyclerView.ViewHolder viewHolder) {
            super.onRemoveStarting(viewHolder);
            if (viewHolder != null) {
                boolean z = OplusJankWrapper.f13292a;
                Context context = viewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                OplusJankWrapper.c(context, 16, "DELETE_PHOTO_ANIMATION", OplusJankWrapper.ScrollState.Drag);
            }
        }

        /* compiled from: COUIPhotoViewPager.kt */
        /* loaded from: classes10.dex */
        public static final class a implements mim.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ d f15207a;
            public final /* synthetic */ RecyclerView.ViewHolder b;
            public final /* synthetic */ PhotoRecyclerItemAnimator.e c;

            public a(d dVar, RecyclerView.ViewHolder viewHolder, PhotoRecyclerItemAnimator.e eVar) {
                this.f15207a = dVar;
                this.b = viewHolder;
                this.c = eVar;
            }

            @Override // com.oplus.aiunit.vision.mim.a
            public final void a() {
                this.f15207a.j.remove(this.b);
                PhotoRecyclerItemAnimator.e eVar = this.c;
                RecyclerView.ViewHolder viewHolder = eVar.f14490a;
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                PhotoRecyclerItemAnimator photoRecyclerItemAnimator = eVar.b;
                photoRecyclerItemAnimator.getClass();
                PhotoRecyclerItemAnimator.a(view);
                photoRecyclerItemAnimator.dispatchRemoveFinished(viewHolder);
                photoRecyclerItemAnimator.j.remove(viewHolder);
                photoRecyclerItemAnimator.dispatchFinishedWhenDone();
            }

            @Override // com.oplus.aiunit.vision.mim.a
            public final void b() {
            }
        }
    }
}
