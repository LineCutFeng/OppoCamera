package com.oplus.gallery.photopager.viewpager;

import android.graphics.PointF;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.n85;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSnapHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photopager/viewpager/PhotoPagerSnapHelper;", "Landroidx/recyclerview/widget/PagerSnapHelper;", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public class PhotoPagerSnapHelper extends PagerSnapHelper {

    /* renamed from: a  reason: collision with root package name */
    public final ViewPager f15196a;

    /* compiled from: PhotoPagerSnapHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;
        final /* synthetic */ int $velocityX;
        final /* synthetic */ int $velocityY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, int i3) {
            super(0);
            this.$velocityX = i;
            this.$velocityY = i2;
            this.$it = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findTargetSnapPosition] velocity: (" + this.$velocityX + ", " + this.$velocityY + "), target position: " + this.$it;
        }
    }

    public PhotoPagerSnapHelper(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "pager");
        this.f15196a = viewPager;
    }

    public static boolean a(RecyclerView.LayoutManager layoutManager) {
        PointF computeScrollVectorForPosition;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (computeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null || (computeScrollVectorForPosition.x >= 0.0f && computeScrollVectorForPosition.y >= 0.0f)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        boolean canScrollHorizontally = layoutManager.canScrollHorizontally();
        ViewPager viewPager = this.f15196a;
        if (canScrollHorizontally) {
            int abs = Math.abs(i);
            i5 = i / abs;
            if (a(layoutManager)) {
                i5 = -i5;
            }
            if (abs > 300) {
                i4 = viewPager.getCurrentItem();
                i3 = i4 + i5;
            } else {
                i3 = viewPager.getCurrentItem();
            }
        } else {
            int abs2 = Math.abs(i2);
            i5 = i2 / abs2;
            if (a(layoutManager)) {
                i5 = -i5;
            }
            if (abs2 > 300) {
                i4 = viewPager.getCurrentItem();
                i3 = i4 + i5;
            } else {
                i3 = viewPager.getCurrentItem();
            }
        }
        n85.b("PhotoPagerSnapHelper", new a(i, i2, i3));
        return i3;
    }
}
