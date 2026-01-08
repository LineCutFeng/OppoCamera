package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.sum;
import com.oplus.gallery.basebiz.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailRecyclerView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\r\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/ThumbnailRecyclerView;", "Landroidx/recyclerview/widget/COUIRecyclerView;", "", "orientation", "", "setAdapterOrientation", "getCenterVisiblePosition", "setOrientation", "Landroid/graphics/Paint;", "g", "Lkotlin/Lazy;", "getMFadingPaint", "()Landroid/graphics/Paint;", "mFadingPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ThumbnailRecyclerView extends COUIRecyclerView {
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f15163a;
    public boolean b;
    public final int c;
    public final float d;
    public int e;
    public final boolean f;
    public final Lazy g;
    public ThumbnailRecyclerView$initLinearLayoutManager$1 h;

    /* compiled from: ThumbnailRecyclerView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Paint> {
        final /* synthetic */ ThumbnailRecyclerView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ThumbnailRecyclerView thumbnailRecyclerView) {
            super(0);
            this.this$0 = thumbnailRecyclerView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            ThumbnailRecyclerView thumbnailRecyclerView = this.this$0;
            int i = ThumbnailRecyclerView.i;
            thumbnailRecyclerView.getClass();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setShader(new LinearGradient(0.0f, 0.0f, thumbnailRecyclerView.d, 0.0f, 0, -1, Shader.TileMode.CLAMP));
            return paint;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Paint getMFadingPaint() {
        return (Paint) this.g.getValue();
    }

    private final void setAdapterOrientation(int i2) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof rga) {
            ((rga) adapter).setOrientation(i2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.graphics.Canvas r7, android.view.View r8, boolean r9, boolean r10) {
        /*
            r6 = this;
            if (r8 != 0) goto L_0x0003
            return
        L_0x0003:
            r8 = 0
            if (r9 == 0) goto L_0x001f
            if (r10 == 0) goto L_0x0010
            float r9 = r6.getLeftFadingEdgeStrength()
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 > 0) goto L_0x001a
        L_0x0010:
            if (r10 != 0) goto L_0x0038
            float r9 = r6.getRightFadingEdgeStrength()
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0038
        L_0x001a:
            int r8 = r6.getHeight()
            goto L_0x0039
        L_0x001f:
            if (r10 == 0) goto L_0x0029
            float r9 = r6.getTopFadingEdgeStrength()
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 > 0) goto L_0x0033
        L_0x0029:
            if (r10 != 0) goto L_0x0038
            float r9 = r6.getBottomFadingEdgeStrength()
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0038
        L_0x0033:
            int r8 = r6.getWidth()
            goto L_0x0039
        L_0x0038:
            r8 = 0
        L_0x0039:
            if (r8 <= 0) goto L_0x0048
            r1 = 0
            r2 = 0
            float r3 = r6.d
            float r4 = (float) r8
            android.graphics.Paint r5 = r6.getMFadingPaint()
            r0 = r7
            r0.drawRect(r1, r2, r3, r4, r5)
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView.b(android.graphics.Canvas, android.view.View, boolean, boolean):void");
    }

    public final boolean c() {
        if (this.e == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d > 0.0f) {
            int saveLayer = canvas.saveLayer(null, null);
            super.dispatchDraw(canvas);
            if (!c()) {
                canvas.translate((float) getWidth(), 0.0f);
                canvas.rotate(90.0f);
            }
            boolean z = this.f;
            if (z) {
                view = getChildAt(getChildCount() - 1);
            } else {
                view = getChildAt(0);
            }
            b(canvas, view, c(), true);
            canvas.rotate(180.0f);
            if (c()) {
                canvas.translate(-((float) getWidth()), -((float) getHeight()));
            } else {
                canvas.translate(-((float) getHeight()), -((float) getWidth()));
            }
            if (z) {
                view2 = getChildAt(0);
            } else {
                view2 = getChildAt(getChildCount() - 1);
            }
            b(canvas, view2, c(), false);
            canvas.restoreToCount(saveLayer);
            return;
        }
        super.dispatchDraw(canvas);
    }

    public final int getCenterVisiblePosition() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return 0;
        }
        return (qmi.b(layoutManager) + qmi.a(layoutManager)) / 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        boolean c = c();
        float f = this.d;
        if (c) {
            int i6 = (int) f;
            setPadding(i6, 0, i6, 0);
            return;
        }
        int i7 = (int) f;
        setPadding(0, i7, 0, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i2) {
        super.onScrollStateChanged(i2);
        sum.a("state = ", i2, "ThumbnailRecyclerView", null);
        this.b = false;
        if (i2 == 0) {
            this.f15163a = false;
            this.b = true;
        } else if (i2 == 1) {
            this.f15163a = true;
        }
    }

    public final void setOrientation(int i2) {
        this.e = i2;
        ThumbnailRecyclerView$initLinearLayoutManager$1 thumbnailRecyclerView$initLinearLayoutManager$1 = this.h;
        if (thumbnailRecyclerView$initLinearLayoutManager$1 != null) {
            thumbnailRecyclerView$initLinearLayoutManager$1.setOrientation(i2);
        }
        setAdapterOrientation(i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ThumbnailRecyclerView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        this.g = LazyKt.lazy(new a(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.base_HorizontalListView, i2, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_base_itemSpacing, 0);
        this.d = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.base_HorizontalListView_noPaddingFadingEdge, 0);
        this.e = obtainStyledAttributes.getInteger(R$styleable.base_HorizontalListView_listOrientation, 0);
        obtainStyledAttributes.recycle();
        this.f = context.getResources().getConfiguration().getLayoutDirection() == 1;
        ThumbnailRecyclerView$initLinearLayoutManager$1 thumbnailRecyclerView$initLinearLayoutManager$1 = new ThumbnailRecyclerView$initLinearLayoutManager$1(this, getContext(), this.e);
        this.h = thumbnailRecyclerView$initLinearLayoutManager$1;
        setLayoutManager(thumbnailRecyclerView$initLinearLayoutManager$1);
        RecyclerView.ItemDecoration thumbnailRecyclerView$addListItemDecoration$1 = new RecyclerView.ItemDecoration() { // from class: com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView$addListItemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i3;
                int i4;
                int i5;
                int i6;
                Intrinsics.checkNotNullParameter(rect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(recyclerView, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int layoutPosition = recyclerView.getChildViewHolder(view).getLayoutPosition();
                ThumbnailRecyclerView thumbnailRecyclerView = ThumbnailRecyclerView.this;
                int i7 = thumbnailRecyclerView.c / 2;
                int i8 = 0;
                if (thumbnailRecyclerView.c()) {
                    i3 = i7;
                    i7 = 0;
                } else {
                    i3 = 0;
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    int itemCount = adapter.getItemCount();
                    if (itemCount == 0) {
                        thumbnailRecyclerView.getClass();
                        return;
                    }
                    if (thumbnailRecyclerView.f) {
                        if (layoutPosition == 0) {
                            i4 = 0;
                        } else {
                            i4 = i3;
                        }
                        if (layoutPosition == itemCount - 1) {
                            i3 = 0;
                        }
                    } else {
                        if (layoutPosition == 0) {
                            i6 = 0;
                        } else {
                            i6 = i3;
                        }
                        if (layoutPosition == itemCount - 1) {
                            i3 = 0;
                        }
                        i3 = i6;
                        i4 = i3;
                    }
                    if (layoutPosition == 0) {
                        i5 = 0;
                    } else {
                        i5 = i7;
                    }
                    if (layoutPosition != itemCount - 1) {
                        i8 = i7;
                    }
                    rect.set(i3, i5, i4, i8);
                }
            }
        };
        Intrinsics.checkNotNull(thumbnailRecyclerView$addListItemDecoration$1, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ItemDecoration");
        addItemDecoration(thumbnailRecyclerView$addListItemDecoration$1);
        setAdapterOrientation(this.e);
        setOverScrollEnable(true);
        setClipToPadding(false);
        setItemClickableWhileSlowScrolling(false);
    }

    private static /* synthetic */ void getMOrientation$annotations() {
    }
}
