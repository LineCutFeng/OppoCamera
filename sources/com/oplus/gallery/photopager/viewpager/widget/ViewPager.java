package com.oplus.gallery.photopager.viewpager.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.mmn;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.np7;
import com.oplus.aiunit.vision.w7l;
import com.oplus.gallery.photopager.R$styleable;
import com.oplus.gallery.photopager.viewpager.PhotoPagerSnapHelper;
import com.oplus.gallery.photopager.viewpager.widget.d;

/* loaded from: classes10.dex */
public class ViewPager extends ViewGroup {
    public int d;
    public LinearLayoutManager g;
    public Parcelable i;
    public RecyclerView j;
    public PagerSnapHelper k;
    public d l;
    public a m;
    public np7 n;
    public c o;
    public h t;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f15212a = new Rect();
    public final Rect b = new Rect();
    public final a c = new a();
    public boolean e = false;
    public final a f = new a();
    public int h = -1;
    public RecyclerView.ItemAnimator p = null;
    public boolean q = false;
    public boolean r = true;
    public int s = -1;
    public RecyclerView.ItemAnimator u = null;

    /* loaded from: classes10.dex */
    public class a extends e {
        public a() {
            super(0);
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.e, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            ViewPager viewPager = ViewPager.this;
            viewPager.e = true;
            viewPager.l.l = true;
        }
    }

    /* loaded from: classes10.dex */
    public class b extends g {
        public b() {
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            if (i == 0) {
                ViewPager.this.i();
            }
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void c(int i) {
            ViewPager viewPager = ViewPager.this;
            if (viewPager.d != i) {
                viewPager.d = i;
                viewPager.t.b();
            }
        }
    }

    /* loaded from: classes10.dex */
    public class c extends g {
        public c() {
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void c(int i) {
            ViewPager viewPager = ViewPager.this;
            viewPager.clearFocus();
            if (viewPager.hasFocus()) {
                viewPager.j.requestFocus(2);
            }
        }
    }

    /* loaded from: classes10.dex */
    public abstract class d {
    }

    /* loaded from: classes10.dex */
    public static abstract class e extends RecyclerView.AdapterDataObserver {
        public e(int i) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            onChanged();
        }
    }

    /* loaded from: classes10.dex */
    public class f extends LinearLayoutManager {
        public f(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
            ViewPager viewPager = ViewPager.this;
            int offscreenPageLimit = viewPager.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int pageSize = viewPager.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            ViewPager.this.t.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean performAccessibilityAction(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, int i, @Nullable Bundle bundle) {
            ViewPager.this.t.getClass();
            return super.performAccessibilityAction(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            return false;
        }
    }

    /* loaded from: classes10.dex */
    public class h extends d {

        /* renamed from: a  reason: collision with root package name */
        public final a f15217a = new a();
        public final b b = new b();
        public e c;

        /* loaded from: classes10.dex */
        public class a implements AccessibilityViewCommand {
            public a() {
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public final boolean perform(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                int currentItem = ((ViewPager) view).getCurrentItem() + 1;
                ViewPager viewPager = ViewPager.this;
                if (viewPager.r) {
                    viewPager.h(currentItem, true, false);
                }
                return true;
            }
        }

        /* loaded from: classes10.dex */
        public class b implements AccessibilityViewCommand {
            public b() {
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public final boolean perform(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                int currentItem = ((ViewPager) view).getCurrentItem() - 1;
                ViewPager viewPager = ViewPager.this;
                if (viewPager.r) {
                    viewPager.h(currentItem, true, false);
                }
                return true;
            }
        }

        public h() {
        }

        public final void a(@NonNull RecyclerView recyclerView) {
            ViewCompat.setImportantForAccessibility(recyclerView, 2);
            this.c = new e(this);
            ViewPager viewPager = ViewPager.this;
            if (ViewCompat.getImportantForAccessibility(viewPager) == 0) {
                ViewCompat.setImportantForAccessibility(viewPager, 1);
            }
        }

        public final void b() {
            int itemCount;
            int i;
            ViewPager viewPager = ViewPager.this;
            int i2 = 16908360;
            ViewCompat.removeAccessibilityAction(viewPager, 16908360);
            ViewCompat.removeAccessibilityAction(viewPager, 16908361);
            ViewCompat.removeAccessibilityAction(viewPager, 16908358);
            ViewCompat.removeAccessibilityAction(viewPager, 16908359);
            if (viewPager.getAdapter() != null && (itemCount = viewPager.getAdapter().getItemCount()) != 0 && viewPager.r) {
                int orientation = viewPager.getOrientation();
                b bVar = this.b;
                a aVar = this.f15217a;
                if (orientation == 0) {
                    boolean b2 = viewPager.b();
                    if (b2) {
                        i = 16908360;
                    } else {
                        i = 16908361;
                    }
                    if (b2) {
                        i2 = 16908361;
                    }
                    if (viewPager.d < itemCount - 1) {
                        ViewCompat.replaceAccessibilityAction(viewPager, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), null, aVar);
                    }
                    if (viewPager.d > 0) {
                        ViewCompat.replaceAccessibilityAction(viewPager, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), null, bVar);
                        return;
                    }
                    return;
                }
                if (viewPager.d < itemCount - 1) {
                    ViewCompat.replaceAccessibilityAction(viewPager, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908359, null), null, aVar);
                }
                if (viewPager.d > 0) {
                    ViewCompat.replaceAccessibilityAction(viewPager, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908358, null), null, bVar);
                }
            }
        }
    }

    /* loaded from: classes10.dex */
    public interface i {
        void transformPage(@NonNull View view, float f);
    }

    /* loaded from: classes10.dex */
    public class j extends PhotoPagerSnapHelper {
        public j(ViewPager viewPager) {
            super(viewPager);
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        @Nullable
        public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager.this.n.f7695a.m) {
                return null;
            }
            return super.findSnapView(layoutManager);
        }
    }

    /* loaded from: classes10.dex */
    public class k extends RecyclerView {
        public k(@NonNull Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @RequiresApi(23)
        public final CharSequence getAccessibilityClassName() {
            ViewPager.this.t.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager viewPager = ViewPager.this;
            accessibilityEvent.setFromIndex(viewPager.d);
            accessibilityEvent.setToIndex(viewPager.d);
            accessibilityEvent.setSource(ViewPager.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!ViewPager.this.r || !super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (!ViewPager.this.r || !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes10.dex */
    public static class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final int f15221a;
        public final RecyclerView b;

        public l(int i, RecyclerView recyclerView) {
            this.f15221a = i;
            this.b = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.smoothScrollToPosition(this.f15221a);
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        a(context, null);
    }

    /* JADX INFO: finally extract failed */
    public final void a(Context context, AttributeSet attributeSet) {
        this.t = new h();
        RecyclerView e2 = e(context);
        this.j = e2;
        e2.setId(ViewCompat.generateViewId());
        this.j.setDescendantFocusability(131072);
        LinearLayoutManager c2 = c(context);
        this.g = c2;
        this.j.setLayoutManager(c2);
        this.j.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
            obtainStyledAttributes.recycle();
            this.j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.j.addOnChildAttachStateChangeListener(new mmn());
            d dVar = new d(this);
            this.l = dVar;
            this.n = new np7(dVar);
            PagerSnapHelper d2 = d(this);
            this.k = d2;
            d2.attachToRecyclerView(this.j);
            this.j.addOnScrollListener(this.l);
            a aVar = new a();
            this.m = aVar;
            this.l.f15225a = aVar;
            b bVar = new b();
            c cVar = new c();
            this.m.f15222a.add(bVar);
            this.m.f15222a.add(cVar);
            this.t.a(this.j);
            this.m.f15222a.add(this.c);
            c cVar2 = new c(this.g);
            this.o = cVar2;
            this.m.f15222a.add(cVar2);
            RecyclerView recyclerView = this.j;
            attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final boolean b() {
        if (this.g.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public LinearLayoutManager c(Context context) {
        return new f(context);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.j.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.j.canScrollVertically(i2);
    }

    public PagerSnapHelper d(ViewPager viewPager) {
        return new j(viewPager);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i2 = ((SavedState) parcelable).mRecyclerViewId;
            sparseArray.put(this.j.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        g();
    }

    public RecyclerView e(Context context) {
        return new k(context);
    }

    public final void f() {
        if (this.o.b != null) {
            d dVar = this.l;
            dVar.updateScrollEventValues();
            d.a aVar = dVar.g;
            double d2 = ((double) aVar.f15226a) + ((double) aVar.b);
            int i2 = (int) d2;
            float f2 = (float) (d2 - ((double) i2));
            this.o.b(i2, f2, Math.round(((float) getPageSize()) * f2));
        }
    }

    public final void g() {
        RecyclerView.Adapter adapter;
        if (this.h != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.i;
            if (parcelable != null) {
                if (adapter instanceof w7l) {
                    ((w7l) adapter).restoreState(parcelable);
                }
                this.i = null;
            }
            int max = Math.max(0, Math.min(this.h, adapter.getItemCount() - 1));
            this.d = max;
            this.h = -1;
            this.j.scrollToPosition(max);
            this.t.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(23)
    public CharSequence getAccessibilityClassName() {
        this.t.getClass();
        this.t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.g.getOrientation();
    }

    public int getPageSize() {
        int i2;
        int i3;
        RecyclerView recyclerView = this.j;
        if (getOrientation() == 0) {
            i2 = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            i3 = recyclerView.getPaddingRight();
        } else {
            i2 = recyclerView.getHeight() - recyclerView.getPaddingTop();
            i3 = recyclerView.getPaddingBottom();
        }
        return i2 - i3;
    }

    public int getScrollState() {
        return this.l.f;
    }

    public final void h(int i2, boolean z, boolean z2) {
        boolean z3;
        int i3;
        int i4;
        g gVar;
        boolean z4;
        RecyclerView.Adapter adapter = getAdapter();
        boolean z5 = false;
        if (adapter == null) {
            if (this.h != -1) {
                this.h = Math.max(i2, 0);
            }
        } else if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i2, 0), adapter.getItemCount() - 1);
            int i5 = this.d;
            if (min == i5) {
                if (this.l.f == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return;
                }
            }
            if (min != i5 || !z) {
                double d2 = (double) i5;
                this.d = min;
                this.t.b();
                d dVar = this.l;
                if (dVar.f == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    dVar.updateScrollEventValues();
                    d.a aVar = dVar.g;
                    d2 = ((double) aVar.f15226a) + ((double) aVar.b);
                }
                d dVar2 = this.l;
                dVar2.getClass();
                if (z) {
                    i3 = 2;
                } else {
                    i3 = 3;
                }
                dVar2.e = i3;
                dVar2.m = false;
                if (dVar2.i != min) {
                    z5 = true;
                }
                dVar2.i = min;
                dVar2.dispatchStateChanged(2);
                if ((z5 || z2) && (gVar = dVar2.f15225a) != null) {
                    gVar.c(min);
                }
                if (!z) {
                    this.j.scrollToPosition(min);
                    return;
                }
                double d3 = (double) min;
                if (Math.abs(d3 - d2) > 3.0d) {
                    RecyclerView recyclerView = this.j;
                    if (d3 > d2) {
                        i4 = min - 3;
                    } else {
                        i4 = min + 3;
                    }
                    recyclerView.scrollToPosition(i4);
                    RecyclerView recyclerView2 = this.j;
                    recyclerView2.post(new l(min, recyclerView2));
                    return;
                }
                this.j.smoothScrollToPosition(min);
            }
        }
    }

    public final void i() {
        PagerSnapHelper pagerSnapHelper = this.k;
        if (pagerSnapHelper != null) {
            View findSnapView = pagerSnapHelper.findSnapView(this.g);
            if (findSnapView != null) {
                int position = this.g.getPosition(findSnapView);
                if (position != this.d && getScrollState() == 0) {
                    this.m.c(position);
                }
                this.e = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        int i3;
        int itemCount;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager viewPager = ViewPager.this;
        if (viewPager.getAdapter() == null) {
            i3 = 0;
            i2 = 0;
        } else if (viewPager.getOrientation() == 1) {
            i3 = viewPager.getAdapter().getItemCount();
            i2 = 0;
        } else {
            i2 = viewPager.getAdapter().getItemCount();
            i3 = 0;
        }
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(i3, i2, false, 0));
        RecyclerView.Adapter adapter = viewPager.getAdapter();
        if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && viewPager.r) {
            if (viewPager.d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (viewPager.d < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f15212a;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.e) {
            i();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        measureChild(this.j, i2, i3);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingTop = getPaddingTop();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(getPaddingBottom() + paddingTop + measuredHeight, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            try {
                super.onRestoreInstanceState(parcelable);
            } catch (IllegalArgumentException e2) {
                n85.c("ViewPager", "[onRestoreInstanceState] e:" + e2.getMessage(), null);
            }
        } else {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            this.h = savedState.mCurrentItem;
            this.i = savedState.mAdapterState;
        }
    }

    @Override // android.view.View
    @Nullable
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mRecyclerViewId = this.j.getId();
        int i2 = this.h;
        if (i2 == -1) {
            i2 = this.d;
        }
        savedState.mCurrentItem = i2;
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            savedState.mAdapterState = parcelable;
        } else {
            RecyclerView.Adapter adapter = this.j.getAdapter();
            if (adapter instanceof w7l) {
                savedState.mAdapterState = ((w7l) adapter).saveState();
            }
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    @RequiresApi(16)
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        boolean z;
        boolean z2;
        int i3;
        this.t.getClass();
        if (i2 == 8192 || i2 == 4096) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return super.performAccessibilityAction(i2, bundle);
        }
        h hVar = this.t;
        hVar.getClass();
        if (i2 == 8192 || i2 == 4096) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ViewPager viewPager = ViewPager.this;
            if (i2 == 8192) {
                i3 = viewPager.getCurrentItem() - 1;
            } else {
                i3 = viewPager.getCurrentItem() + 1;
            }
            if (viewPager.r) {
                viewPager.h(i3, true, false);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.j.getAdapter();
        h hVar = this.t;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(hVar.c);
        } else {
            hVar.getClass();
        }
        a aVar = this.f;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(aVar);
        }
        this.j.setAdapter(adapter);
        this.d = 0;
        g();
        h hVar2 = this.t;
        hVar2.b();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(hVar2.c);
        }
        if (adapter != null) {
            adapter.registerAdapterDataObserver(aVar);
        }
    }

    public void setCurrentItem(int i2) {
        if (!this.n.f7695a.m) {
            h(i2, true, false);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager is fake dragging");
    }

    @Override // android.view.View
    @RequiresApi(17)
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.t.b();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 >= 1 || i2 == -1) {
            this.s = i2;
            this.j.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i2) {
        this.g.setOrientation(i2);
        this.t.b();
    }

    public void setPageTransformer(@Nullable i iVar) {
        if (iVar != null) {
            if (!this.q) {
                this.p = this.j.getItemAnimator();
                this.q = true;
            }
            this.j.setItemAnimator(null);
        } else if (this.q) {
            this.j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        c cVar = this.o;
        if (iVar != cVar.b) {
            cVar.b = iVar;
            f();
        }
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.t.b();
    }

    /* loaded from: classes10.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        Parcelable mAdapterState;
        int mCurrentItem;
        int mRecyclerViewId;

        /* loaded from: classes10.dex */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        @RequiresApi(24)
        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readValues(parcel, classLoader);
        }

        private void readValues(Parcel parcel, ClassLoader classLoader) {
            this.mRecyclerViewId = parcel.readInt();
            this.mCurrentItem = parcel.readInt();
            this.mAdapterState = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mRecyclerViewId);
            parcel.writeInt(this.mCurrentItem);
            parcel.writeParcelable(this.mAdapterState, i);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            readValues(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }

    /* loaded from: classes10.dex */
    public static abstract class g {
        public void a(int i) {
        }

        public void c(int i) {
        }

        public void b(int i, float f, @Px int i2) {
        }
    }

    @RequiresApi(21)
    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(context, attributeSet);
    }
}
