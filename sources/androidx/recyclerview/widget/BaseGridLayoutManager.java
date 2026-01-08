package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.vp1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseGridLayoutManager.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b*\u0010+J(\u0010\t\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J,\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J2\u0010\u001b\u001a\u0004\u0018\u00010\u00172\f\u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0014J \u0010\u001c\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0014R\u0014\u0010\"\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006-"}, d2 = {"Landroidx/recyclerview/widget/BaseGridLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "pos", "getSpanIndex", "", "enable", "", "setScrollVerticallyEnable", "setScrollHorizontallyEnable", "canScrollVertically", "canScrollHorizontally", "dx", "dy", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;", "layoutPrefetchRegistry", "collectAdjacentPrefetchPositions", "position", "Landroid/view/View;", "findViewByPosition", "layoutFromEnd", "traverseChildrenInReverseOrder", "findReferenceChild", "onLayoutChildren", "fromIndex", "toIndex", "completelyVisible", "acceptPartiallyVisible", "findOneVisibleChild", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/oplus/aiunit/vision/l99;", "layoutDetail", "Lcom/oplus/aiunit/vision/l99;", "isScrollVertically", "Z", "isScrollHorizontally", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/oplus/aiunit/vision/l99;)V", "Companion", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class BaseGridLayoutManager extends GridLayoutManager {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BaseGridLayoutManager";
    private final l99 layoutDetail;
    private final RecyclerView recyclerView;
    private boolean isScrollVertically = true;
    private boolean isScrollHorizontally = true;

    /* compiled from: BaseGridLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/recyclerview/widget/BaseGridLayoutManager$Companion;", "", "()V", "TAG", "", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGridLayoutManager(RecyclerView recyclerView, l99 l99) {
        super(recyclerView.getContext(), l99.c);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(l99, "layoutDetail");
        this.recyclerView = recyclerView;
        this.layoutDetail = l99;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0008, code lost:
        if (r4.isPreLayout() == true) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int getSpanIndex(androidx.recyclerview.widget.RecyclerView.Recycler r3, androidx.recyclerview.widget.RecyclerView.State r4, int r5) {
        /*
            r2 = this;
            r0 = 0
            if (r4 == 0) goto L_0x000b
            boolean r4 = r4.isPreLayout()
            r1 = 1
            if (r4 != r1) goto L_0x000b
            goto L_0x000c
        L_0x000b:
            r1 = r0
        L_0x000c:
            if (r1 != 0) goto L_0x0017
            androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup r3 = r2.mSpanSizeLookup
            int r2 = r2.mSpanCount
            int r2 = r3.getCachedSpanIndex(r5, r2)
            return r2
        L_0x0017:
            android.util.SparseIntArray r4 = r2.mPreLayoutSpanIndexCache
            r1 = -1
            int r4 = r4.get(r5, r1)
            if (r4 == r1) goto L_0x0021
            return r4
        L_0x0021:
            if (r3 == 0) goto L_0x0028
            int r3 = r3.convertPreLayoutPositionToPostLayout(r5)
            goto L_0x0029
        L_0x0028:
            r3 = r1
        L_0x0029:
            if (r3 != r1) goto L_0x0037
            androidx.recyclerview.widget.BaseGridLayoutManager$getSpanIndex$1 r2 = new androidx.recyclerview.widget.BaseGridLayoutManager$getSpanIndex$1
            r2.<init>(r5)
            java.lang.String r3 = "BaseGridLayoutManager"
            r4 = 3
            com.oplus.aiunit.vision.kg8.H(r3, r4, r2)
            return r0
        L_0x0037:
            androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup r4 = r2.mSpanSizeLookup
            int r2 = r2.mSpanCount
            int r2 = r4.getCachedSpanIndex(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.BaseGridLayoutManager.getSpanIndex(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int):int");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.isScrollHorizontally) {
            return super.canScrollHorizontally();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.isScrollVertically) {
            return super.canScrollVertically();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            super.collectAdjacentPrefetchPositions(i, i2, state, layoutPrefetchRegistry);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s(TAG, 3, r1, null, 8);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        try {
            Result.Companion companion = Result.Companion;
            return super.findOneVisibleChild(i, i2, z, z2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s(TAG, 3, c, null, 8);
            }
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        int childCount = getChildCount();
        if (z2) {
            i2 = getChildCount() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = childCount;
            i2 = 0;
            i3 = 1;
        }
        if (state != null) {
            i4 = state.getItemCount();
        } else {
            i4 = 0;
        }
        ensureLayoutState();
        int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
        int endAfterPadding = this.mOrientationHelper.getEndAfterPadding();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View childAt = getChildAt(i2);
            Intrinsics.checkNotNull(childAt);
            int position = getPosition(childAt);
            if (position < 0 || position >= i4) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && getSpanIndex(recycler, state, position) == 0) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                if (((RecyclerView.LayoutParams) layoutParams).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.getDecoratedStart(childAt) < endAfterPadding && this.mOrientationHelper.getDecoratedEnd(childAt) > startAfterPadding) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i2 += i3;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        boolean z = false;
        View childAt = getChildAt(0);
        if (childAt == null) {
            kg8.c(TAG, 3, BaseGridLayoutManager$findViewByPosition$1$1.INSTANCE);
            return null;
        }
        int position = i - getPosition(childAt);
        if (position >= 0 && position < childCount) {
            z = true;
        }
        if (z) {
            View childAt2 = getChildAt(position);
            if (childAt2 == null) {
                kg8.c(TAG, 3, new Function0<String>(position) { // from class: androidx.recyclerview.widget.BaseGridLayoutManager$findViewByPosition$2$1
                    final /* synthetic */ int $viewPosition;

                    {
                        this.$viewPosition = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return cic.a(new StringBuilder("findViewByPosition view at pos "), this.$viewPosition, " is null");
                    }
                });
                return null;
            } else if (getPosition(childAt2) == i) {
                return childAt2;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            kg8.s(TAG, 3, e, null, 8);
        }
    }

    public final void setScrollHorizontallyEnable(boolean z) {
        this.isScrollHorizontally = z;
    }

    public final void setScrollVerticallyEnable(boolean z) {
        this.isScrollVertically = z;
    }
}
