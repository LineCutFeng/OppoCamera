package com.oplus.gallery.photopager.viewpager.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.photopager.viewpager.PhotoPagerSnapHelper;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: COUIPhotoPagerSnapHelper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoPagerSnapHelper;", "Lcom/oplus/gallery/photopager/viewpager/PhotoPagerSnapHelper;", "PhotoPagerSnapHelperSmoothScroller", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class COUIPhotoPagerSnapHelper extends PhotoPagerSnapHelper {
    public final COUIPhotoViewPager b;
    public final float[] c = new float[2];
    public final float[] d = new float[2];
    public final float[] e = new float[2];
    public final float[] f = new float[2];
    public final Lazy g = LazyKt.lazy(a.INSTANCE);

    /* compiled from: COUIPhotoPagerSnapHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoPagerSnapHelper$PhotoPagerSnapHelperSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static class PhotoPagerSnapHelperSmoothScroller extends LinearSmoothScroller {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoPagerSnapHelperSmoothScroller(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return 100.0f / ((float) displayMetrics.densityDpi);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForScrolling(int i) {
            return RangesKt.coerceAtMost(100, super.calculateTimeForScrolling(i));
        }
    }

    /* compiled from: COUIPhotoPagerSnapHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ogj.a(36));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIPhotoPagerSnapHelper(COUIPhotoViewPager cOUIPhotoViewPager) {
        super(cOUIPhotoViewPager);
        Intrinsics.checkNotNullParameter(cOUIPhotoViewPager, "viewPager");
        this.b = cOUIPhotoViewPager;
    }

    public final int b(int i, float f, int i2, RecyclerView.LayoutManager layoutManager) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if ((((int) f) ^ i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs(f) > ((float) i2) / 2.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (((float) Math.abs(i)) < 1200.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z && (!z2 || !z3)) {
            z4 = false;
        }
        boolean a2 = PhotoPagerSnapHelper.a(layoutManager);
        int sign = MathKt.getSign(i);
        if (a2) {
            sign = -sign;
        }
        if (z) {
            sign = Math.negateExact(sign);
        }
        int i3 = (Math.abs(f) > ((float) ((Number) this.g.getValue()).intValue()) ? 1 : (Math.abs(f) == ((float) ((Number) this.g.getValue()).intValue()) ? 0 : -1));
        COUIPhotoViewPager cOUIPhotoViewPager = this.b;
        if (i3 < 0 || !z4) {
            return cOUIPhotoViewPager.getCurrentItem();
        }
        return cOUIPhotoViewPager.getCurrentItem() + sign;
    }

    public final boolean c(float f) {
        if (Math.abs(f) >= this.b.getFastSlidingSpeedThreshold()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        boolean z;
        RecyclerView.SmoothScroller smoothScroller;
        Interpolator interpolator;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        COUIPhotoViewPager cOUIPhotoViewPager = this.b;
        el2 scrollerParameter = cOUIPhotoViewPager.getScrollerParameter();
        float[] fArr = this.f;
        Intrinsics.checkNotNullParameter(fArr, "slidingDistanceArray");
        boolean z2 = false;
        fArr[0] = cOUIPhotoViewPager.D;
        fArr[1] = cOUIPhotoViewPager.E;
        float[] fArr2 = this.e;
        Intrinsics.checkNotNullParameter(fArr2, "speedArray");
        fArr2[0] = Math.abs(cOUIPhotoViewPager.F);
        fArr2[1] = Math.abs(cOUIPhotoViewPager.G);
        float[] fArr3 = this.c;
        cOUIPhotoViewPager.l(fArr3);
        if (!layoutManager.canScrollHorizontally() ? c(fArr2[1]) || Math.abs(fArr[1]) <= fArr3[1] : c(fArr2[0]) || Math.abs(fArr[0]) <= fArr3[0]) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Interpolator interpolator2 = scrollerParameter.c;
            if (interpolator2 != null) {
                smoothScroller = new PhotoPagerSnapHelperSmoothScroller(layoutManager, scrollerParameter.d, interpolator2, cOUIPhotoViewPager.getContext()) { // from class: com.oplus.gallery.photopager.viewpager.widget.COUIPhotoPagerSnapHelper$createSlowSmoothScroller$1
                    public final /* synthetic */ RecyclerView.LayoutManager b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ Interpolator d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        Intrinsics.checkNotNull(r5);
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                    public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                        Intrinsics.checkNotNullParameter(view, "targetView");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
                        RecyclerView.LayoutManager layoutManager2 = this.b;
                        COUIPhotoPagerSnapHelper cOUIPhotoPagerSnapHelper = COUIPhotoPagerSnapHelper.this;
                        int[] calculateDistanceToFinalSnap = cOUIPhotoPagerSnapHelper.calculateDistanceToFinalSnap(layoutManager2, view);
                        if (calculateDistanceToFinalSnap != null) {
                            int i = calculateDistanceToFinalSnap[0];
                            int i2 = 1;
                            int i3 = calculateDistanceToFinalSnap[1];
                            int j = cOUIPhotoPagerSnapHelper.b.j(i, i3, this.c, false);
                            if (j >= 1) {
                                i2 = j;
                            }
                            action.update(i, i3, i2, this.d);
                        }
                    }
                };
            }
            smoothScroller = null;
        } else {
            float[] fArr4 = this.d;
            cOUIPhotoViewPager.k(fArr4);
            if (!layoutManager.canScrollHorizontally() ? !(!c(fArr2[1]) || Math.abs(fArr[1]) <= fArr4[1]) : !(!c(fArr2[0]) || Math.abs(fArr[0]) <= fArr4[0])) {
                z2 = true;
            }
            if (z2 && (interpolator = scrollerParameter.f3733a) != null) {
                smoothScroller = new PhotoPagerSnapHelperSmoothScroller(layoutManager, scrollerParameter.b, interpolator, cOUIPhotoViewPager.getContext()) { // from class: com.oplus.gallery.photopager.viewpager.widget.COUIPhotoPagerSnapHelper$createFastSmoothScroller$1
                    public final /* synthetic */ RecyclerView.LayoutManager b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ Interpolator d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        Intrinsics.checkNotNull(r5);
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                    public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                        Intrinsics.checkNotNullParameter(view, "targetView");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
                        RecyclerView.LayoutManager layoutManager2 = this.b;
                        COUIPhotoPagerSnapHelper cOUIPhotoPagerSnapHelper = COUIPhotoPagerSnapHelper.this;
                        int[] calculateDistanceToFinalSnap = cOUIPhotoPagerSnapHelper.calculateDistanceToFinalSnap(layoutManager2, view);
                        if (calculateDistanceToFinalSnap != null) {
                            int i = calculateDistanceToFinalSnap[0];
                            int i2 = 1;
                            int i3 = calculateDistanceToFinalSnap[1];
                            int j = cOUIPhotoPagerSnapHelper.b.j(i, i3, this.c, true);
                            if (j >= 1) {
                                i2 = j;
                            }
                            action.update(i, i3, i2, this.d);
                        }
                    }
                };
            }
            smoothScroller = null;
        }
        if (smoothScroller == null) {
            return super.createScroller(layoutManager);
        }
        return smoothScroller;
    }

    @Override // com.oplus.gallery.photopager.viewpager.PhotoPagerSnapHelper, androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        COUIPhotoViewPager cOUIPhotoViewPager = this.b;
        cOUIPhotoViewPager.getClass();
        float[] fArr = this.f;
        Intrinsics.checkNotNullParameter(fArr, "slidingDistanceArray");
        fArr[0] = cOUIPhotoViewPager.D;
        fArr[1] = cOUIPhotoViewPager.E;
        if (layoutManager.canScrollHorizontally()) {
            return b(i, fArr[0], cOUIPhotoViewPager.getWidth(), layoutManager);
        }
        return b(i2, fArr[1], cOUIPhotoViewPager.getHeight(), layoutManager);
    }
}
