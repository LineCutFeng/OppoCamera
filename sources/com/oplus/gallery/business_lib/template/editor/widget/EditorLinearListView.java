package com.oplus.gallery.business_lib.template.editor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.zk6;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class EditorLinearListView extends COUIRecyclerView {
    public static final boolean D = fo7.h("debug.editor.click", true);
    public static final float E = ViewConfiguration.getScrollFriction() * 2.5f;
    public int A;
    public LinearSnapHelper B;
    public final ArrayList<Integer> C;

    /* renamed from: a  reason: collision with root package name */
    public final b f13618a;
    public c b;
    public boolean c;
    public boolean d;
    public final boolean e;
    public boolean f;
    public boolean g;
    public AlphaItemAnimator h;
    public boolean i;
    public boolean j;
    public f k;
    public d l;
    public e m;
    public int n;
    public int o;
    public boolean p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public Paint z;

    /* loaded from: classes8.dex */
    public class b extends GalleryLinearLayoutManager {

        /* loaded from: classes8.dex */
        public class a extends LinearSmoothScroller {
            public a(Context context) {
                super(context);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i) {
                return 100;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i) {
                return EditorLinearListView.this.f13618a.computeScrollVectorForPosition(i);
            }
        }

        public b(Context context, int i) {
            super(context, i, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            a aVar = new a(recyclerView.getContext());
            aVar.setTargetPosition(i);
            startSmoothScroll(aVar);
        }
    }

    /* loaded from: classes8.dex */
    public class c extends RecyclerView.ItemDecoration {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i;
            int i2;
            int i3;
            int i4;
            int layoutPosition = recyclerView.getChildViewHolder(view).getLayoutPosition();
            int itemCount = recyclerView.getAdapter().getItemCount();
            EditorLinearListView editorLinearListView = EditorLinearListView.this;
            int i5 = editorLinearListView.u / 2;
            int i6 = 0;
            if (editorLinearListView.d()) {
                i = i5;
                i5 = 0;
            } else {
                i = 0;
            }
            if (itemCount == 0) {
                editorLinearListView.getClass();
            } else if (editorLinearListView.g) {
                rect.set(i, i5, i, i5);
            } else {
                if (editorLinearListView.e) {
                    if (layoutPosition == 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (layoutPosition != itemCount - 1) {
                        i6 = i;
                    }
                } else {
                    if (layoutPosition == 0) {
                        i4 = 0;
                    } else {
                        i4 = i;
                    }
                    if (layoutPosition != itemCount - 1) {
                        i6 = i;
                    }
                    i2 = i6;
                    i6 = i4;
                }
                if (layoutPosition == 0) {
                    i3 = editorLinearListView.w;
                } else {
                    i3 = i5;
                }
                if (layoutPosition == itemCount - 1) {
                    i5 = editorLinearListView.x;
                }
                rect.set(i6, i3, i2, i5);
            }
        }
    }

    /* loaded from: classes8.dex */
    public interface d {
        void a0(int i, View view);
    }

    /* loaded from: classes8.dex */
    public interface e {
        void w(int i, int i2, @NonNull View view);
    }

    /* loaded from: classes8.dex */
    public interface f {
        void h();
    }

    public EditorLinearListView(Context context) {
        this(context, null);
    }

    private void setAdapterOrientation(int i) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof rga) {
            ((rga) adapter).setOrientation(i);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.graphics.Canvas r7, android.view.View r8, boolean r9, boolean r10) {
        /*
            r6 = this;
            if (r8 == 0) goto L_0x004a
            android.graphics.Paint r8 = r6.z
            if (r8 != 0) goto L_0x0007
            goto L_0x004a
        L_0x0007:
            r8 = 0
            if (r9 == 0) goto L_0x0023
            if (r10 == 0) goto L_0x0014
            float r9 = r6.getLeftFadingEdgeStrength()
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 > 0) goto L_0x001e
        L_0x0014:
            if (r10 != 0) goto L_0x003c
            float r9 = r6.getRightFadingEdgeStrength()
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x003c
        L_0x001e:
            int r8 = r6.getHeight()
            goto L_0x003d
        L_0x0023:
            if (r10 == 0) goto L_0x002d
            float r9 = r6.getTopFadingEdgeStrength()
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 > 0) goto L_0x0037
        L_0x002d:
            if (r10 != 0) goto L_0x003c
            float r9 = r6.getBottomFadingEdgeStrength()
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x003c
        L_0x0037:
            int r8 = r6.getWidth()
            goto L_0x003d
        L_0x003c:
            r8 = 0
        L_0x003d:
            if (r8 <= 0) goto L_0x004a
            r1 = 0
            r2 = 0
            float r3 = r6.y
            float r4 = (float) r8
            android.graphics.Paint r5 = r6.z
            r0 = r7
            r0.drawRect(r1, r2, r3, r4, r5)
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.b(android.graphics.Canvas, android.view.View, boolean, boolean):void");
    }

    public final void c() {
        Paint paint = new Paint();
        this.z = paint;
        paint.setStyle(Paint.Style.FILL);
        this.z.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        setFadingWidth(this.y);
    }

    public final boolean d() {
        if (this.A == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        View view2;
        if (this.y > 0.0f) {
            if (this.z == null) {
                c();
            }
            int saveLayer = canvas.saveLayer(null, null);
            super.dispatchDraw(canvas);
            if (!d()) {
                canvas.translate((float) getWidth(), 0.0f);
                canvas.rotate(90.0f);
            }
            boolean z = this.e;
            if (z) {
                view = getChildAt(getChildCount() - 1);
            } else {
                view = getChildAt(0);
            }
            b(canvas, view, d(), true);
            canvas.rotate(180.0f);
            if (d()) {
                canvas.translate((float) (-getWidth()), (float) (-getHeight()));
            } else {
                canvas.translate((float) (-getHeight()), (float) (-getWidth()));
            }
            if (z) {
                view2 = getChildAt(0);
            } else {
                view2 = getChildAt(getChildCount() - 1);
            }
            b(canvas, view2, d(), false);
            canvas.restoreToCount(saveLayer);
            return;
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        c cVar;
        if (getItemDecorationCount() > 0 && (cVar = this.b) != null) {
            removeItemDecoration(cVar);
        }
        this.b = new c();
        setAdapterOrientation(this.A);
        addItemDecoration(this.b);
    }

    public final void f(int i, boolean z) {
        if (this.u != i) {
            if (z) {
                this.v = i;
            }
            this.u = i;
            removeItemDecoration(this.b);
            addItemDecoration(this.b);
        }
    }

    public final void g(int i, int i2, View view) {
        this.o = i2;
        kg8.e("EditorLinearListView", cfi.a("updateCenterViewChanged: pre=", i, ", cur=", i2), null);
        e eVar = this.m;
        if (eVar != null) {
            eVar.w(i, i2, view);
        }
    }

    public int getCenterVisiblePosition() {
        b bVar = this.f13618a;
        try {
            return (bVar.findFirstVisibleItemPosition() + bVar.findLastVisibleItemPosition()) / 2;
        } catch (Exception e2) {
            kg8.K("EditorLinearListView", "getCenterVisiblePosition error = ", e2);
            return 0;
        }
    }

    public float getCurrentFadingWidth() {
        return this.y;
    }

    public int getItemHeight() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.getMeasuredHeight();
        }
        return 0;
    }

    public int getItemSpacing() {
        return this.u;
    }

    public int getItemWidth() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.getMeasuredWidth();
        }
        return 0;
    }

    public int[] getPreciseLocation() {
        int i;
        int i2;
        int left;
        int paddingStart;
        int i3 = 0;
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (!d()) {
                left = childAt.getTop();
                paddingStart = getPaddingTop();
            } else if (!this.e) {
                left = childAt.getLeft();
                paddingStart = getPaddingStart();
            } else {
                i2 = getWidth() - (getPaddingStart() + childAt.getRight());
                i3 = getLayoutManager().getPosition(childAt);
                i = i2;
            }
            i2 = left - paddingStart;
            i3 = getLayoutManager().getPosition(childAt);
            i = i2;
        } else {
            i = 0;
        }
        return new int[]{i3, i};
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.d) {
            f fVar = this.k;
            if (fVar != null) {
                fVar.h();
            }
            return true;
        } else if (!isEnabled()) {
            kg8.d("EditorLinearListView", "[onInterceptTouchEvent] reject touch event because view disabled");
            return true;
        } else {
            if (D) {
                kg8.d("EditorLinearListView", "onInterceptTouchEvent");
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.r != -1) {
            post(new ef8(this, 2));
        }
        if (this.t && getAdapter() != null && getAdapter().getItemCount() != 0 && getWidth() != 0 && getItemWidth() != 0) {
            int i7 = this.v;
            int i8 = i7 - (i7 % 2);
            int itemCount = getAdapter().getItemCount();
            Lazy lazy = kw6.f6492a;
            int width = getWidth();
            int itemWidth = getItemWidth();
            int paddingStart = getPaddingStart();
            float f2 = (float) itemWidth;
            List listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) (0.2f * f2)), Integer.valueOf((int) (f2 * 0.8f))});
            float f3 = (float) i8;
            List listOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) (0.7f * f3)), Integer.valueOf((int) (f3 * 1.3f))});
            Intrinsics.checkNotNullParameter(listOf, "itemSuitableVisibleRange");
            Intrinsics.checkNotNullParameter(listOf2, "spacingAdjustmentRange");
            if (listOf2.size() == 2 && listOf.size() == 2 && itemCount > 1) {
                int i9 = paddingStart * 2;
                if (width >= i9 + itemWidth) {
                    int intValue = (((Number) listOf2.get(0)).intValue() % 2) + ((Number) listOf2.get(0)).intValue();
                    int intValue2 = ((Number) listOf2.get(1)).intValue() - (((Number) listOf2.get(1)).intValue() % 2);
                    if (width < ((itemCount - 1) * i8) + (itemWidth * itemCount) + i9 && !kw6.b(width, listOf, paddingStart, itemWidth, itemCount, i8)) {
                        int i10 = i8;
                        while (true) {
                            i5 = i10 + 2;
                            if (i5 > intValue2) {
                                i5 = width;
                                break;
                            } else if (kw6.b(width, listOf, paddingStart, itemWidth, itemCount, i5)) {
                                break;
                            } else {
                                i10 = i5;
                            }
                        }
                        int i11 = i8;
                        while (true) {
                            int i12 = i11 - 2;
                            if (i12 < intValue) {
                                i6 = 0;
                                break;
                            } else if (kw6.b(width, listOf, paddingStart, itemWidth, itemCount, i12)) {
                                i6 = i12;
                                break;
                            } else {
                                i11 = i12;
                            }
                        }
                        if (i5 <= intValue2 || i6 >= intValue) {
                            i8 = i5 - i8 <= i8 - i6 ? i5 : i6;
                        }
                    }
                }
            }
            if (this.u != i8) {
                post(new zk6(i8, this));
            }
            StringBuilder sb = new StringBuilder("adjustToSuitableSpacing, mFinalItemSpacing = ");
            u61.b(sb, this.u, "itemCount = ", itemCount, " newSpacing = ");
            sb.append(i8);
            kg8.F("EditorLinearListView", sb.toString());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        if (this.g) {
            if (getChildAt(0) != null) {
                if (d()) {
                    i3 = ((measuredWidth - getChildAt(0).getMeasuredWidth()) - this.u) / 2;
                } else {
                    i3 = ((getMeasuredHeight() - getChildAt(0).getMeasuredHeight()) - this.u) / 2;
                }
                if (this.n != i3) {
                    this.n = i3;
                    int i4 = this.u % 2;
                    if (d()) {
                        setPadding(i3, 0, (i4 + i3) - this.q, 0);
                    } else {
                        setPadding(0, i3, 0, (i4 + i3) - this.q);
                    }
                } else {
                    return;
                }
            }
            int paddingStart = getPaddingStart();
            int paddingEnd = getPaddingEnd();
            if ((paddingStart >= measuredWidth || paddingEnd >= measuredWidth) && getChildCount() == 0) {
                if (paddingStart >= measuredWidth) {
                    paddingStart = 0;
                }
                if (paddingEnd >= measuredWidth) {
                    paddingEnd = 0;
                }
                setPadding(paddingStart, 0, paddingEnd, 0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        boolean z;
        View findChildViewUnder;
        super.onScrollStateChanged(i);
        hx2.b("onScrollStateChanged, state ", i, "EditorLinearListView");
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (i == 1) {
            this.p = true;
        } else if (i == 0) {
            this.p = false;
        }
        if (i == 0 && this.l != null && (findChildViewUnder = findChildViewUnder((float) (getWidth() / 2), (float) (getHeight() / 2))) != null) {
            int layoutPosition = getChildViewHolder(findChildViewUnder).getLayoutPosition();
            hx2.b("adsorption, adsorption to centerTargetPosition ", layoutPosition, "EditorLinearListView");
            this.l.a0(layoutPosition, findChildViewUnder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        float f2;
        boolean z;
        super.onScrolled(i, i2);
        if (this.m != null && getScrollState() != 0) {
            int i3 = this.o;
            float width = ((float) getWidth()) / 2.0f;
            float height = ((float) getHeight()) / 2.0f;
            View findChildViewUnder = findChildViewUnder(width, height);
            boolean z2 = true;
            if (findChildViewUnder != null) {
                int layoutPosition = getChildViewHolder(findChildViewUnder).getLayoutPosition();
                if (layoutPosition != this.o) {
                    if (Math.abs((findChildViewUnder.getX() + ((float) (findChildViewUnder.getWidth() / 2))) - width) <= 10.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        g(i3, layoutPosition, findChildViewUnder);
                        return;
                    }
                } else {
                    return;
                }
            }
            if (i >= 0) {
                f2 = width - (((float) getItemWidth()) / 2.0f);
            } else {
                f2 = width + (((float) getItemWidth()) / 2.0f);
            }
            View findChildViewUnder2 = findChildViewUnder(f2, height);
            if (findChildViewUnder2 != null) {
                int layoutPosition2 = getChildViewHolder(findChildViewUnder2).getLayoutPosition();
                int i4 = this.o;
                if (layoutPosition2 == i4 || ((i > 0 && i4 > layoutPosition2) || (i < 0 && i4 < layoutPosition2))) {
                    z2 = false;
                }
                if (z2) {
                    g(i3, layoutPosition2, findChildViewUnder2);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        if (adapter instanceof BaseRecyclerAdapter) {
            BaseRecyclerAdapter baseRecyclerAdapter = (BaseRecyclerAdapter) adapter;
            boolean z = this.c;
            if (baseRecyclerAdapter.g != z) {
                baseRecyclerAdapter.g = z;
                baseRecyclerAdapter.notifyDataSetChanged();
            }
        }
        setAdapterOrientation(this.A);
    }

    public void setCenterPaddingCompensation(int i) {
        this.q = i;
        requestLayout();
    }

    public void setDisplayInCenter(boolean z) {
        if (this.g != z) {
            this.g = z;
            if (z) {
                setPositionInCenter(0);
                if (this.B == null) {
                    this.B = new LinearSnapHelper();
                    setIsUseNativeOverScroll(true);
                }
                this.B.attachToRecyclerView(this);
                return;
            }
            this.B.attachToRecyclerView(null);
        }
    }

    public void setEnableAdjustToSuitableSpacing(boolean z) {
        this.t = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (z != this.c) {
            this.c = z;
            super.setEnabled(z);
            RecyclerView.Adapter adapter = getAdapter();
            if (adapter instanceof BaseRecyclerAdapter) {
                BaseRecyclerAdapter baseRecyclerAdapter = (BaseRecyclerAdapter) adapter;
                if (baseRecyclerAdapter.g != z) {
                    baseRecyclerAdapter.g = z;
                    baseRecyclerAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    public void setFadingWidth(float f2) {
        if (this.z == null) {
            c();
        }
        this.y = f2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f2, 0.0f, 0, -1, Shader.TileMode.CLAMP);
        Paint paint = this.z;
        if (paint != null) {
            paint.setShader(linearGradient);
        }
        invalidate();
    }

    public void setItemChangeAnimationEnable(boolean z) {
        if (this.i != z) {
            this.i = z;
            if (z) {
                if (this.h == null) {
                    this.h = new AlphaItemAnimator();
                }
                setItemAnimator(this.h);
                return;
            }
            setItemAnimator(null);
        }
    }

    public void setItemSpacing(int i) {
        f(i, true);
    }

    public void setKeepFocusItemPosition(int i) {
        this.r = i;
    }

    public void setLongPressAsClick(boolean z) {
        this.j = z;
    }

    public void setOnAdsorptionChangeListener(d dVar) {
        this.l = dVar;
    }

    public void setOnCenterViewChangedListener(e eVar) {
        this.m = eVar;
    }

    public void setOnForbiddenTouchListener(f fVar) {
        this.k = fVar;
    }

    public void setOrientation(int i) {
        if (this.A != i) {
            this.A = i;
            this.f13618a.setOrientation(i);
            setAdapterOrientation(i);
        }
    }

    public void setPositionInCenter(int i) {
        this.g = true;
        scrollToPosition(i);
    }

    public void setTouchable(boolean z) {
        this.d = z;
    }

    public EditorLinearListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditorLinearListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z = true;
        this.c = true;
        this.d = true;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = null;
        this.i = false;
        this.j = true;
        this.n = 0;
        this.o = 0;
        this.p = false;
        this.q = 0;
        this.r = -1;
        this.s = false;
        this.t = false;
        this.w = 0;
        this.x = 0;
        this.y = 0.0f;
        this.z = null;
        this.A = 0;
        this.C = new ArrayList<>();
        RecyclerView.OnItemTouchListener aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.base_HorizontalListView, i, 0);
        this.v = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_base_itemSpacing, 0);
        this.y = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_noPaddingFadingEdge, 0);
        this.A = obtainStyledAttributes.getInteger(R$styleable.base_HorizontalListView_listOrientation, 0);
        this.u = this.v;
        this.c = obtainStyledAttributes.getBoolean(R$styleable.base_HorizontalListView_base_enable, true);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.base_HorizontalListView_enableInterceptTouchEvent, true);
        this.w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_firstItemMarginTop, 0);
        this.x = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_lastItemMarginBottom, 0);
        obtainStyledAttributes.recycle();
        this.e = context.getResources().getConfiguration().getLayoutDirection() != 1 ? false : z;
        b bVar = new b(context, this.A);
        this.f13618a = bVar;
        e();
        if (z2) {
            addOnItemTouchListener(aVar);
        } else {
            addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener());
        }
        setLayoutManager(bVar);
        setMotionEventSplittingEnabled(false);
        setItemAnimator(null);
        setItemClickableWhileSlowScrolling(false);
    }

    /* loaded from: classes8.dex */
    public class a implements RecyclerView.OnItemTouchListener {
        public final float c;

        /* renamed from: a  reason: collision with root package name */
        public final PointF f13619a = new PointF();
        public final PointF b = new PointF();
        public View d = null;
        public boolean e = false;
        public int f = -1;

        public a() {
            this.c = (float) ViewConfiguration.get(EditorLinearListView.this.getContext()).getScaledTouchSlop();
        }

        public final void a(int i) {
            EditorLinearListView editorLinearListView = EditorLinearListView.this;
            if (!editorLinearListView.C.contains(Integer.valueOf(i))) {
                try {
                    editorLinearListView.smoothScrollToPosition(i);
                } catch (IllegalArgumentException e) {
                    kg8.l("EditorLinearListView", 5, "[scrollToPositionWithTouch] Error scrolling to position: " + i, e);
                }
                if (editorLinearListView.s) {
                    editorLinearListView.setKeepFocusItemPosition(i);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int layoutPosition;
            int i;
            EditorLinearListView editorLinearListView = EditorLinearListView.this;
            boolean z = true;
            if (!editorLinearListView.isEnabled()) {
                return true;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int i2 = this.f;
            PointF pointF = this.b;
            if (pointerId == i2) {
                pointF.x = x;
                pointF.y = y;
            }
            PointF pointF2 = this.f13619a;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return false;
                        }
                    } else if (pointerId == i2) {
                        float f = x - pointF2.x;
                        float f2 = y - pointF2.y;
                        if (!this.e) {
                            float f3 = (f2 * f2) + (f * f);
                            float f4 = this.c;
                            if (f3 <= f4 * f4) {
                                z = false;
                            }
                            this.e = z;
                        }
                        if (this.d != null) {
                            boolean z2 = EditorLinearListView.D;
                            View findChildViewUnder = editorLinearListView.findChildViewUnder(x, y);
                            View view = this.d;
                            if (view != findChildViewUnder) {
                                view.setPressed(false);
                                this.d = null;
                            }
                        }
                    }
                }
                this.f = -1;
                if (this.d != null) {
                    float f5 = pointF.x;
                    float f6 = pointF.y;
                    boolean z3 = EditorLinearListView.D;
                    View findChildViewUnder2 = editorLinearListView.findChildViewUnder(f5, f6);
                    View view2 = this.d;
                    if (view2 == findChildViewUnder2 && !this.e && !editorLinearListView.f && (layoutPosition = editorLinearListView.getChildViewHolder(view2).getLayoutPosition()) != -1) {
                        if (this.d.isEnabled()) {
                            if (editorLinearListView.j && motionEvent.getEventTime() - motionEvent.getDownTime() > ((long) ViewConfiguration.getTapTimeout())) {
                                this.d.performClick();
                            }
                            a(layoutPosition);
                        } else {
                            b bVar = editorLinearListView.f13618a;
                            int findFirstVisibleItemPosition = bVar.findFirstVisibleItemPosition();
                            int findLastVisibleItemPosition = bVar.findLastVisibleItemPosition();
                            int itemCount = bVar.getItemCount();
                            if (!(layoutPosition == 0 || layoutPosition == itemCount - 1)) {
                                if (layoutPosition - findFirstVisibleItemPosition < findLastVisibleItemPosition - layoutPosition) {
                                    layoutPosition = Math.max(layoutPosition - 1, 0);
                                } else {
                                    layoutPosition++;
                                    if (layoutPosition >= itemCount) {
                                        layoutPosition = i;
                                    }
                                }
                            }
                            a(layoutPosition);
                        }
                    }
                    this.d.setPressed(false);
                    this.d = null;
                }
            } else {
                this.f = pointerId;
                pointF2.x = x;
                pointF2.y = y;
                boolean z4 = EditorLinearListView.D;
                View findChildViewUnder3 = editorLinearListView.findChildViewUnder(x, y);
                this.d = findChildViewUnder3;
                if (findChildViewUnder3 != null) {
                    findChildViewUnder3.setPressed(true);
                }
                this.e = false;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }
}
