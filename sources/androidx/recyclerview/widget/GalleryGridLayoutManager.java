package androidx.recyclerview.widget;

import android.graphics.RectF;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.vp1;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: GalleryGridLayoutManager.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 32\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010!\u001a\u00020\u001b\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J<\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0007J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J*\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0007J,\u0010\u001f\u001a\u00020\u00062\n\u0010\u001c\u001a\u00060\u001aR\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0004H\u0007R\u0014\u0010!\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R<\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`'8\u0006X\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010/¨\u00064"}, d2 = {"Landroidx/recyclerview/widget/GalleryGridLayoutManager;", "Landroidx/recyclerview/widget/BaseGridLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "computeScrollOffset", "", "calculateNormalHeight", "computeVerticalScrollRange", "computeVerticalScrollOffset", "Landroidx/recyclerview/widget/OrientationHelper;", "orientation", "Landroid/view/View;", "startChild", "endChild", "", "smoothScrollbarEnabled", "reverseLayout", "normalCount", "calculateNormalItemRowNum", "minPosition", "sumHeaderHeight", "calculateOffsetY", "height", "setAllContentHeight", "maxPosition", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "widthSpec", "heightSpec", "onMeasure", "recordHeadersHeight", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/oplus/aiunit/vision/l99;", "layoutDetail", "Lcom/oplus/aiunit/vision/l99;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "headerHeights", "Ljava/util/HashMap;", "getHeaderHeights", "()Ljava/util/HashMap;", "getHeaderHeights$annotations", "()V", "allContentHeight", "I", "itemHeight", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/oplus/aiunit/vision/l99;)V", "Companion", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryGridLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryGridLayoutManager.kt\nandroidx/recyclerview/widget/GalleryGridLayoutManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1855#2,2:224\n1855#2,2:226\n*S KotlinDebug\n*F\n+ 1 GalleryGridLayoutManager.kt\nandroidx/recyclerview/widget/GalleryGridLayoutManager\n*L\n179#1:224,2\n213#1:226,2\n*E\n"})
/* loaded from: classes.dex */
public class GalleryGridLayoutManager extends BaseGridLayoutManager {
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG = false;
    private static final int MIN_DENOMINATOR = 1;
    private static final String TAG = "GalleryGridLayoutManager";
    private int itemHeight;
    private final l99 layoutDetail;
    private final RecyclerView recyclerView;
    private final HashMap<Integer, Integer> headerHeights = new HashMap<>();
    private int allContentHeight = 1;

    /* compiled from: GalleryGridLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/recyclerview/widget/GalleryGridLayoutManager$Companion;", "", "()V", "DEBUG", "", "MIN_DENOMINATOR", "", "TAG", "", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryGridLayoutManager(RecyclerView recyclerView, l99 l99) {
        super(recyclerView, l99);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(l99, "layoutDetail");
        this.recyclerView = recyclerView;
        this.layoutDetail = l99;
    }

    private final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0 || state.getItemCount() == 0) {
            this.allContentHeight = getPaddingBottom() + getPaddingTop();
            return 0;
        }
        boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
        try {
            Result.Companion companion = Result.Companion;
            OrientationHelper orientationHelper = this.mOrientationHelper;
            Intrinsics.checkNotNullExpressionValue(orientationHelper, "mOrientationHelper");
            return computeScrollOffset(state, orientationHelper, findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true), isSmoothScrollbarEnabled, this.mShouldReverseLayout);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.m(TAG, 3, c, new Function0<String>(this) { // from class: androidx.recyclerview.widget.GalleryGridLayoutManager$computeScrollOffset$2$1
                    final /* synthetic */ GalleryGridLayoutManager this$0;

                    {
                        this.this$0 = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "computeScrollOffset: maybe View.getLayoutParams() NullPointerException " + this.this$0.hashCode();
                    }
                });
            }
            return 0;
        }
    }

    @VisibleForTesting
    public final void calculateNormalHeight(int i, int i2) {
        View childAt;
        if (this.itemHeight <= 0) {
            Iterator<Integer> it = new IntRange(i, i2).iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (nextInt >= this.layoutDetail.f5942a && (childAt = getChildAt(nextInt - i)) != null) {
                    this.itemHeight = getDecoratedMeasuredHeight(childAt);
                    ij8.b(new StringBuilder("calculateNormalHeight itemHeight="), this.itemHeight, TAG, 3);
                }
            }
        }
    }

    @VisibleForTesting
    public final int calculateNormalItemRowNum(int i) {
        return ((getSpanCount() + i) - 1) / getSpanCount();
    }

    @VisibleForTesting
    public final int calculateOffsetY(int i, OrientationHelper orientationHelper, View view, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(orientationHelper, "orientation");
        int paddingTop = getPaddingTop();
        int i4 = this.layoutDetail.f5942a;
        if (i < i4) {
            for (int i5 = 0; i5 < i; i5++) {
                Integer num = this.headerHeights.get(Integer.valueOf(i5));
                if (num != null) {
                    paddingTop = num.intValue() + paddingTop;
                }
            }
            i3 = paddingTop + (-orientationHelper.getDecoratedStart(view));
        } else {
            i3 = (((i - i4) / getSpanCount()) * this.itemHeight) + paddingTop + i2 + (-orientationHelper.getDecoratedStart(view));
        }
        int height = this.allContentHeight - this.recyclerView.getHeight();
        if (height > 0) {
            return ((Number) tgc.f(Integer.valueOf(i3), 0, Integer.valueOf(height))).intValue();
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Number) tgc.f(Integer.valueOf(this.allContentHeight), 1, Integer.valueOf(this.allContentHeight))).intValue();
    }

    public final HashMap<Integer, Integer> getHeaderHeights() {
        return this.headerHeights;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onMeasure(recycler, state, i, i2);
        View childAt = getChildAt(RangesKt.coerceAtLeast(this.layoutDetail.f5942a - qmi.a(this), 0));
        if (childAt != null) {
            this.itemHeight = getDecoratedMeasuredHeight(childAt);
        }
    }

    @VisibleForTesting
    public final void recordHeadersHeight(int i) {
        l99 l99 = this.layoutDetail;
        int i2 = l99.f5942a;
        if (i2 != 0 && l99.f && i <= i2 - 1) {
            Iterator<Integer> it = RangesKt.until(0, i2).iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                View childAt = getChildAt(nextInt);
                if (childAt != null) {
                    int decoratedMeasuredHeight = getDecoratedMeasuredHeight(childAt);
                    Integer num = this.headerHeights.get(Integer.valueOf(nextInt));
                    if (num == null || num.intValue() != decoratedMeasuredHeight) {
                        this.headerHeights.put(Integer.valueOf(nextInt), Integer.valueOf(decoratedMeasuredHeight));
                    }
                }
            }
            this.layoutDetail.f = false;
        }
    }

    @VisibleForTesting
    public final void setAllContentHeight(int i) {
        this.allContentHeight = i;
    }

    private final void calculateNormalHeight() {
        View childAt = getChildAt(RangesKt.coerceAtLeast(this.layoutDetail.f5942a - qmi.a(this), 0));
        if (childAt != null) {
            this.itemHeight = getDecoratedMeasuredHeight(childAt);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getHeaderHeights$annotations() {
    }

    @VisibleForTesting
    public final int computeScrollOffset(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(orientationHelper, "orientation");
        if (view == null || view2 == null) {
            kg8.G(3, TAG, "computeScrollOffset return 0->  startChild=" + view + " endChild=" + view2 + ' ' + hashCode());
            return 0;
        }
        int position = getPosition(view);
        int position2 = getPosition(view2);
        if (position < 0 || position2 < 0) {
            kg8.G(3, TAG, "computeScrollOffset return 0-> startChildPosition=" + position + " endChildPosition=" + position2 + ' ' + hashCode());
            return 0;
        }
        int min = Math.min(position, position2);
        int max = Math.max(position, position2);
        int itemCount = state.getItemCount();
        l99 l99 = this.layoutDetail;
        int i = (itemCount - l99.f5942a) - l99.b;
        recordHeadersHeight(min);
        calculateNormalHeight();
        l99 l992 = this.layoutDetail;
        RectF rectF = l992.g;
        float f = rectF.bottom + rectF.top;
        float f2 = ((float) l992.f5942a) * f;
        float f3 = ((float) l992.b) * f;
        int i2 = (int) (((float) l992.d) + f2);
        int calculateNormalItemRowNum = calculateNormalItemRowNum(i);
        this.allContentHeight = getPaddingBottom() + getPaddingTop() + ((int) (((float) l992.e) + f3)) + i2 + (this.itemHeight * calculateNormalItemRowNum);
        if (!z) {
            return z2 ? Math.max((state.getItemCount() - max) - 1, 0) : Math.max(min, 0);
        }
        return calculateOffsetY(min, orientationHelper, view, i2);
    }
}
