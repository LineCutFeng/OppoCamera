package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.videoeditorpage.R$styleable;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class HorizontalListView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<Rect> f15884a;
    public final a b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public LinearSmoothScroller f;
    public int g;
    public boolean h;
    public final b i;
    public final c j;

    /* loaded from: classes11.dex */
    public class a extends LinearLayoutManager {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            HorizontalListView horizontalListView = HorizontalListView.this;
            LinearSmoothScroller linearSmoothScroller = horizontalListView.f;
            if (linearSmoothScroller != null) {
                linearSmoothScroller.setTargetPosition(i);
                startSmoothScroll(horizontalListView.f);
                horizontalListView.g = i;
                return;
            }
            super.smoothScrollToPosition(recyclerView, state, i);
        }
    }

    /* loaded from: classes11.dex */
    public class b extends RecyclerView.ItemDecoration {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i;
            int i2;
            int i3;
            int i4;
            int adapterPosition = recyclerView.getChildViewHolder(view).getAdapterPosition();
            if (adapterPosition < 0) {
                kg8.G(3, "HorizontalListView", "current position value is -1,because viewHolder maybe removed");
                return;
            }
            int itemCount = recyclerView.getAdapter().getItemCount();
            HorizontalListView horizontalListView = HorizontalListView.this;
            int i5 = horizontalListView.c >> 1;
            int i6 = ogj.g;
            if (adapterPosition == 0) {
                if (!horizontalListView.e || recyclerView.getLayoutDirection() != 1) {
                    if (horizontalListView.d) {
                        i3 = i6 / 2;
                    } else {
                        i3 = 0;
                    }
                    rect.set(i3, 0, i5, 0);
                } else {
                    if (horizontalListView.d) {
                        i4 = i6 / 2;
                    } else {
                        i4 = 0;
                    }
                    rect.set(i5, 0, i4, 0);
                }
            } else if (adapterPosition != itemCount - 1) {
                rect.set(i5, 0, i5, 0);
            } else if (!horizontalListView.e || recyclerView.getLayoutDirection() != 1) {
                if (horizontalListView.d) {
                    i = i6 / 2;
                } else {
                    i = 0;
                }
                rect.set(i5, 0, i, 0);
            } else {
                if (horizontalListView.d) {
                    i2 = i6 / 2;
                } else {
                    i2 = 0;
                }
                rect.set(i2, 0, i5, 0);
            }
            if (adapterPosition < horizontalListView.f15884a.size()) {
                horizontalListView.f15884a.set(adapterPosition, new Rect(rect));
            } else {
                horizontalListView.f15884a.add(new Rect(rect));
            }
        }
    }

    public HorizontalListView(Context context) {
        this(context, null);
    }

    public int getCenterVisiblePosition() {
        a aVar = this.b;
        try {
            return (aVar.findFirstVisibleItemPosition() + aVar.findLastVisibleItemPosition()) / 2;
        } catch (Exception e) {
            kg8.K("HorizontalListView", "getCenterVisiblePosition error = ", e);
            return 0;
        }
    }

    public int getDecorationOffset() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList<Rect> arrayList = this.f15884a;
            if (i >= arrayList.size()) {
                return i2;
            }
            Rect rect = arrayList.get(i);
            i2 = i2 + rect.left + rect.right;
            i++;
        }
    }

    public int getTargetPosition() {
        return this.g;
    }

    public int getVisibleItemNum() {
        a aVar = this.b;
        try {
            return (aVar.findLastVisibleItemPosition() - aVar.findFirstVisibleItemPosition()) + 1;
        } catch (Exception e) {
            kg8.o("HorizontalListView", "getVisibleItemNum error = ", e);
            return 0;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        StringBuilder sb = new StringBuilder("onFinishInflate, w = ");
        sb.append(ogj.g);
        sb.append(", h = ");
        d3c.a(sb, ogj.h, "HorizontalListView", null);
        if (this.c > 0 || this.d) {
            addItemDecoration(this.i);
        }
        addOnItemTouchListener(this.j);
    }

    public void setDisableAutoClick(boolean z) {
        this.h = z;
    }

    public void setLinearSmoothScroller(LinearSmoothScroller linearSmoothScroller) {
        this.f = linearSmoothScroller;
    }

    public HorizontalListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15884a = new ArrayList<>();
        this.e = false;
        this.i = new b();
        this.j = new c();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.HorizontalListView, i, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.HorizontalListView_itemSpacing, 0);
        this.c = dimensionPixelSize;
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.HorizontalListView_isStartEndCenter, false);
        this.d = z;
        obtainStyledAttributes.recycle();
        boolean z2 = TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().locale) != 1 ? false : true;
        this.e = z2;
        a aVar = new a(context);
        this.b = aVar;
        aVar.setOrientation(0);
        setLayoutManager(aVar);
        StringBuilder sb = new StringBuilder("HorizontalListView mItemSpacing = ");
        sb.append(dimensionPixelSize);
        sb.append(", mIsStartEndCenter = ");
        sb.append(z);
        sb.append(", mIsRTL = ");
        k3c.a(sb, z2, "HorizontalListView", null);
    }

    /* loaded from: classes11.dex */
    public class c implements RecyclerView.OnItemTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public View f15887a = null;
        public final PointF b = new PointF();
        public boolean c = false;
        public final float d;

        public c() {
            this.d = (float) ViewConfiguration.get(HorizontalListView.this.getContext()).getScaledTouchSlop();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int i;
            View view;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            PointF pointF = this.b;
            HorizontalListView horizontalListView = HorizontalListView.this;
            boolean z = true;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float f = x - pointF.x;
                        float f2 = y - pointF.y;
                        if (!this.c) {
                            float f3 = (f2 * f2) + (f * f);
                            float f4 = this.d;
                            if (f3 <= f4 * f4) {
                                z = false;
                            }
                            this.c = z;
                        }
                        if (!(this.f15887a == null || (view = this.f15887a) == horizontalListView.findChildViewUnder(x, y) || view == null)) {
                            view.setPressed(false);
                            this.f15887a = null;
                        }
                        return false;
                    } else if (action != 3) {
                        return false;
                    }
                }
                if (this.f15887a != null) {
                    View findChildViewUnder = horizontalListView.findChildViewUnder(x, y);
                    View view2 = this.f15887a;
                    if (view2 == findChildViewUnder && !this.c) {
                        int adapterPosition = horizontalListView.getChildViewHolder(view2).getAdapterPosition();
                        if (this.f15887a.isEnabled()) {
                            if (!horizontalListView.h) {
                                this.f15887a.performClick();
                            }
                            horizontalListView.scrollToPosition(adapterPosition);
                        } else if (adapterPosition != -1) {
                            a aVar = horizontalListView.b;
                            int findFirstVisibleItemPosition = aVar.findFirstVisibleItemPosition();
                            int findLastVisibleItemPosition = aVar.findLastVisibleItemPosition();
                            int itemCount = aVar.getItemCount();
                            if (!(adapterPosition == 0 || adapterPosition == itemCount - 1)) {
                                adapterPosition = adapterPosition - findFirstVisibleItemPosition < findLastVisibleItemPosition - adapterPosition ? Math.max(0, adapterPosition - 1) : Math.min(i, adapterPosition + 1);
                            }
                            horizontalListView.smoothScrollToPosition(adapterPosition);
                        }
                    }
                    View view3 = this.f15887a;
                    if (view3 != null) {
                        view3.setPressed(false);
                        this.f15887a = null;
                    }
                }
                return false;
            }
            pointF.x = x;
            pointF.y = y;
            View findChildViewUnder2 = horizontalListView.findChildViewUnder(x, y);
            this.f15887a = findChildViewUnder2;
            if (findChildViewUnder2 != null) {
                findChildViewUnder2.setPressed(true);
            }
            this.c = false;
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
