package com.oplus.gallery.business_lib.drag;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.gbb;
import com.oplus.aiunit.vision.ibb;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kbb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lbb;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.w8a;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ItemDragHelper.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/drag/ItemDragHelper;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nItemDragHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemDragHelper.kt\ncom/oplus/gallery/business_lib/drag/ItemDragHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,555:1\n1#2:556\n*E\n"})
/* loaded from: classes8.dex */
public class ItemDragHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    public static final Interpolator C;

    /* renamed from: a  reason: collision with root package name */
    public final w8a f13554a;
    public RecyclerView b;
    public GestureDetectorCompat c;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public int l;
    public Bitmap n;
    public final Paint o;
    public View p;
    public float s;
    public int v;
    public int x;
    public int y;
    public uln z;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Lazy m = LazyKt.lazy(gbb.INSTANCE);
    public final Lazy q = LazyKt.lazy(new kbb(this));
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final Lazy t = LazyKt.lazy(new ibb(this));
    public final Rect u = new Rect();
    public int w = -1;
    public final lbb A = new lbb(this);
    public final b31 B = new b31(this, 5);

    /* compiled from: ItemDragHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ItemDragHelper f13555a;

        public a(ItemDragHelper itemDragHelper) {
            this.f13555a = itemDragHelper;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            float x = motionEvent.getX();
            ItemDragHelper itemDragHelper = this.f13555a;
            itemDragHelper.f = x;
            itemDragHelper.g = motionEvent.getY();
            itemDragHelper.e();
            kg8.e("ItemDragHelper", "onLongPress. drag start, initX=" + itemDragHelper.f + ", initY=" + itemDragHelper.g + ", pos=" + itemDragHelper.x + ", itemRect=" + itemDragHelper.d, null);
        }
    }

    static {
        Interpolator create = PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        C = create;
    }

    public ItemDragHelper(DraggableListAdapter draggableListAdapter) {
        Intrinsics.checkNotNullParameter(draggableListAdapter, "draggable");
        this.f13554a = draggableListAdapter;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.o = paint;
    }

    public final void a(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.b != null) {
            c(true);
        }
        this.b = recyclerView;
        this.c = new GestureDetectorCompat(recyclerView.getContext(), new a(this));
        int scaledTouchSlop = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        this.l = scaledTouchSlop * scaledTouchSlop;
    }

    public Bitmap b(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "draggingView");
        if (view instanceof ViewGroup) {
            return zln.f(view, 0, 0, false, 7);
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        view.draw(canvas);
        Intrinsics.checkNotNull(createBitmap);
        return createBitmap;
    }

    public final void c(boolean z) {
        RecyclerView recyclerView;
        boolean z2;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.B);
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.removeOnItemTouchListener(this);
        }
        if (z && (recyclerView = this.b) != null) {
            if (recyclerView.isComputingLayout() || recyclerView.getScrollState() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.removeItemDecoration(this);
            }
        }
        this.c = null;
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
        }
        h(null);
        this.p = null;
        this.b = null;
    }

    public final void d() {
        boolean z;
        StringBuilder sb = new StringBuilder("dispatchDragEnd. dragTo=");
        sb.append(this.w);
        sb.append(", isDragging=");
        if (this.p != null) {
            z = true;
        } else {
            z = false;
        }
        k3c.a(sb, z, "ItemDragHelper", null);
        this.r.set(false);
        this.h = 0.0f;
        this.i = 0.0f;
        this.d.setEmpty();
        this.e.setEmpty();
        View view = this.p;
        if (view != null) {
            this.f13554a.u(this.v, this.w, view, this.z);
            view.setVisibility(0);
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(this.B);
            recyclerView.removeItemDecoration(this);
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            recyclerView.requestDisallowInterceptTouchEvent(false);
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
        }
        h(null);
        this.p = null;
        this.v = -1;
        this.w = -1;
    }

    public final void e() {
        BaseListAdapter baseListAdapter;
        uln uln;
        this.h = 0.0f;
        this.i = 0.0f;
        View view = this.p;
        if (view != null) {
            view.setVisibility(0);
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            View findChildViewUnder = recyclerView.findChildViewUnder(this.f, this.g);
            if (findChildViewUnder != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(findChildViewUnder);
                this.x = childAdapterPosition;
                w8a w8a = this.f13554a;
                if (!w8a.h(childAdapterPosition)) {
                    d3c.a(new StringBuilder("onLongPress. Item don't support drag. skip. pos="), this.x, "ItemDragHelper", null);
                    return;
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter instanceof BaseListAdapter) {
                    baseListAdapter = (BaseListAdapter) adapter;
                } else {
                    baseListAdapter = null;
                }
                if (baseListAdapter != null) {
                    int i = this.x;
                    if (!baseListAdapter.M(i)) {
                        uln = baseListAdapter.C(i, false);
                        Intrinsics.checkNotNull(findChildViewUnder);
                        w8a.w(findChildViewUnder, uln);
                        this.v = this.x;
                        this.d.set(findChildViewUnder.getLeft(), findChildViewUnder.getTop(), findChildViewUnder.getRight(), findChildViewUnder.getBottom());
                        Context context = findChildViewUnder.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                        findChildViewUnder.setVisibility(4);
                    }
                }
                uln = null;
                Intrinsics.checkNotNull(findChildViewUnder);
                w8a.w(findChildViewUnder, uln);
                this.v = this.x;
                this.d.set(findChildViewUnder.getLeft(), findChildViewUnder.getTop(), findChildViewUnder.getRight(), findChildViewUnder.getBottom());
                Context context = findChildViewUnder.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                findChildViewUnder.setVisibility(4);
            } else {
                findChildViewUnder = null;
            }
            this.p = findChildViewUnder;
            recyclerView.addItemDecoration(this);
        }
        View view2 = this.p;
        if (view2 != null) {
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (width <= 0 || height <= 0) {
                kg8.o("ItemDragHelper", cfi.a("updateDraggingBitmap. width and height must be > 0 while w=", width, " h=", height), null);
            } else {
                StringBuilder a2 = bl2.a("updateDraggingBitmap. w=", width, " h=", height, " dragFrom=");
                a2.append(this.v);
                kg8.e("ItemDragHelper", a2.toString(), null);
                view2.jumpDrawablesToCurrentState();
                h(b(width, height, view2));
            }
        }
        Lazy lazy = this.q;
        ((ValueAnimator) lazy.getValue()).cancel();
        ((ValueAnimator) lazy.getValue()).start();
    }

    public final RenderNode f() {
        return (RenderNode) this.m.getValue();
    }

    public final void g(Canvas canvas, float f, float f2) {
        float f3;
        Float f4;
        if (this.r.get()) {
            f3 = 1.1f - (this.s * 0.100000024f);
        } else {
            Object animatedValue = ((ValueAnimator) this.q.getValue()).getAnimatedValue();
            if (animatedValue instanceof Float) {
                f4 = (Float) animatedValue;
            } else {
                f4 = null;
            }
            if (f4 != null) {
                f3 = f4.floatValue();
            } else {
                return;
            }
        }
        float f5 = (float) 2;
        float f6 = f / f5;
        float f7 = f2 / f5;
        Rect rect = this.d;
        canvas.translate(((float) rect.centerX()) + this.h, ((float) rect.centerY()) + this.i);
        canvas.scale(f3, f3);
        canvas.translate(-f6, -f7);
    }

    public final void h(Bitmap bitmap) {
        if (this.n != bitmap) {
            this.n = bitmap;
            if (bitmap != null) {
                f().setPosition(0, 0, bitmap.getWidth(), bitmap.getHeight());
                try {
                    f().beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, this.o);
                } finally {
                    f().endRecording();
                }
            } else {
                f().discardDisplayList();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        boolean z;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, recyclerView, state);
        if (this.p != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && (bitmap = this.n) != null) {
            try {
                canvas.save();
                g(canvas, (float) bitmap.getWidth(), (float) bitmap.getHeight());
                if (canvas.isHardwareAccelerated()) {
                    canvas.drawRenderNode(f());
                } else {
                    bitmap.setPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2, -65536);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.o);
                }
            } finally {
                canvas.restore();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        if (r5 != 3) goto L_0x0081;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView r5, android.view.MotionEvent r6) {
        /*
            r4 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r5 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            int r5 = r6.getAction()
            r0 = 1
            com.oplus.aiunit.vision.b31 r1 = r4.B
            if (r5 == 0) goto L_0x0057
            if (r5 == r0) goto L_0x0048
            r2 = 2
            if (r5 == r2) goto L_0x001d
            r1 = 3
            if (r5 == r1) goto L_0x0048
            goto L_0x0081
        L_0x001d:
            boolean r5 = r4.j
            if (r5 == 0) goto L_0x0029
            androidx.core.view.GestureDetectorCompat r5 = r4.c
            if (r5 == 0) goto L_0x0081
            r5.onTouchEvent(r6)
            goto L_0x0081
        L_0x0029:
            float r5 = r6.getX()
            float r2 = r4.f
            float r5 = r5 - r2
            int r5 = (int) r5
            float r6 = r6.getY()
            float r2 = r4.g
            float r6 = r6 - r2
            int r6 = (int) r6
            int r5 = r5 * r5
            int r6 = r6 * r6
            int r6 = r6 + r5
            int r5 = r4.l
            if (r6 <= r5) goto L_0x0081
            androidx.recyclerview.widget.RecyclerView r5 = r4.b
            if (r5 == 0) goto L_0x0081
            r5.removeCallbacks(r1)
            goto L_0x0081
        L_0x0048:
            boolean r5 = r4.j
            if (r5 == 0) goto L_0x0053
            androidx.core.view.GestureDetectorCompat r5 = r4.c
            if (r5 == 0) goto L_0x0053
            r5.onTouchEvent(r6)
        L_0x0053:
            r4.d()
            goto L_0x0081
        L_0x0057:
            boolean r5 = r4.k
            r4.j = r5
            if (r5 == 0) goto L_0x0065
            androidx.core.view.GestureDetectorCompat r5 = r4.c
            if (r5 == 0) goto L_0x0081
            r5.onTouchEvent(r6)
            goto L_0x0081
        L_0x0065:
            float r5 = r6.getX()
            r4.f = r5
            float r5 = r6.getY()
            r4.g = r5
            androidx.recyclerview.widget.RecyclerView r5 = r4.b
            if (r5 == 0) goto L_0x0078
            r5.removeCallbacks(r1)
        L_0x0078:
            androidx.recyclerview.widget.RecyclerView r5 = r4.b
            if (r5 == 0) goto L_0x0081
            r2 = 1200(0x4b0, double:5.93E-321)
            r5.postDelayed(r1, r2)
        L_0x0081:
            android.view.View r4 = r4.p
            if (r4 == 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r0 = 0
        L_0x0087:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.drag.ItemDragHelper.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
        nl.f("onRequestDisallowInterceptTouchEvent. disallowIntercept=", z, "ItemDragHelper", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        View view;
        View findChildViewUnder;
        RecyclerView.Adapter adapter;
        BaseListAdapter baseListAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z2 = true;
        if (this.p != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            recyclerView.requestDisallowInterceptTouchEvent(true);
            int action = motionEvent.getAction();
            Rect rect = this.d;
            Rect rect2 = this.e;
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.h = x - this.f;
                    this.i = y - this.g;
                    RecyclerView recyclerView2 = this.b;
                    if (recyclerView2 != null && !recyclerView2.isLayoutRequested()) {
                        RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
                        if (itemAnimator == null || !itemAnimator.isRunning()) {
                            z2 = false;
                        }
                        if (!z2 && (view = this.p) != null) {
                            int i = (int) (((float) rect.left) + this.h);
                            if ((Math.abs(((int) (((float) rect.top) + this.i)) - view.getTop()) >= view.getHeight() / 2 || Math.abs(i - view.getLeft()) >= view.getWidth() / 2) && (findChildViewUnder = recyclerView2.findChildViewUnder(x, y)) != null) {
                                int childAdapterPosition = recyclerView2.getChildAdapterPosition(findChildViewUnder);
                                w8a w8a = this.f13554a;
                                if (w8a.q(childAdapterPosition)) {
                                    StringBuilder a2 = be8.a("moveIfNecessary pos=", childAdapterPosition, " moveTo=");
                                    a2.append(this.y);
                                    a2.append(" moveFrom=");
                                    uln uln = null;
                                    d3c.a(a2, this.x, "ItemDragHelper", null);
                                    this.y = childAdapterPosition;
                                    if (childAdapterPosition != this.x) {
                                        RecyclerView recyclerView3 = this.b;
                                        if (recyclerView3 != null) {
                                            adapter = recyclerView3.getAdapter();
                                        } else {
                                            adapter = null;
                                        }
                                        if (adapter instanceof BaseListAdapter) {
                                            baseListAdapter = (BaseListAdapter) adapter;
                                        } else {
                                            baseListAdapter = null;
                                        }
                                        if (baseListAdapter != null) {
                                            int i2 = this.y;
                                            if (!baseListAdapter.M(i2)) {
                                                uln = baseListAdapter.C(i2, false);
                                            }
                                        }
                                        this.z = uln;
                                        View view2 = this.p;
                                        if (view2 != null) {
                                            w8a.k(this.x, this.y, view2);
                                        }
                                        rect2.set(findChildViewUnder.getLeft(), findChildViewUnder.getTop(), findChildViewUnder.getRight(), findChildViewUnder.getBottom());
                                        int i3 = this.y;
                                        this.w = i3;
                                        this.x = i3;
                                    }
                                }
                            }
                        }
                    }
                    lbb lbb = this.A;
                    recyclerView.removeCallbacks(lbb);
                    lbb.run();
                    recyclerView.invalidate();
                    return;
                } else if (action != 3) {
                    return;
                }
            }
            this.r.set(true);
            View view3 = this.p;
            if (view3 != null) {
                rect2.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
            }
            int i4 = this.w;
            if (!(i4 == -1 || this.v == i4 || rect2.isEmpty())) {
                this.f += (float) (rect2.left - rect.left);
                this.g += (float) (rect2.top - rect.top);
            }
            this.h = motionEvent.getX() - this.f;
            this.i = motionEvent.getY() - this.g;
            rect.set(rect2);
            ((ValueAnimator) this.t.getValue()).start();
        }
    }
}
