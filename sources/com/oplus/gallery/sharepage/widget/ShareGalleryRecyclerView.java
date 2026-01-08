package com.oplus.gallery.sharepage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.ui.widget.NestScrollRecyclerView;
import com.oplus.gallery.sharepage.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareGalleryRecyclerView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/ShareGalleryRecyclerView;", "Lcom/oplus/gallery/foundation/ui/widget/NestScrollRecyclerView;", "", "reverseLayout", "", "setReverseLayout", "", "getCenterPosition", "()I", "centerPosition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShareGalleryRecyclerView extends NestScrollRecyclerView {
    public static final /* synthetic */ int f = 0;
    public final ShareGallerySnapHelper e;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareGalleryRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        return super.fling(i / 2, i2);
    }

    public final int getCenterPosition() {
        return this.e.c;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        kg8.e("GalleryRecyclerView", "onAttachedToWindow.", null);
        super.onAttachedToWindow();
        this.e.a(this);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kg8.e("GalleryRecyclerView", "onDetachedFromWindow.", null);
        super.onDetachedFromWindow();
        this.e.a(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public final void setReverseLayout(boolean z) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            linearLayoutManager.setReverseLayout(z);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareGalleryRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ShareGalleryRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareGalleryRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ShareGallerySnapHelper();
        setIsUseNativeOverScroll(true);
        setClipToPadding(false);
        setItemClickableWhileSlowScrolling(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GalleryRecyclerView, i, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        final int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.GalleryRecyclerView_itemSpacing, 0);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.GalleryRecyclerView_reverseLayout, false);
        obtainStyledAttributes.recycle();
        setLayoutManager(new GalleryLinearLayoutManager(context, 0, z));
        addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView.1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ShareGalleryRecyclerView f15506a;

            {
                this.f15506a = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                boolean z2;
                boolean z3;
                boolean z4;
                Intrinsics.checkNotNullParameter(rect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(recyclerView, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    int itemCount = adapter.getItemCount();
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    boolean z5 = true;
                    if (this.f15506a.getLayoutDirection() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        z3 = ((LinearLayoutManager) layoutManager).getReverseLayout();
                    } else {
                        z3 = false;
                    }
                    if (childAdapterPosition == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (childAdapterPosition != itemCount - 1) {
                        z5 = false;
                    }
                    int i2 = dimensionPixelSize;
                    rect.left = i2 / 2;
                    rect.right = i2 / 2;
                    if (z4 && z5) {
                        rect.left = 0;
                        rect.right = 0;
                    } else if (!z2 && z4 && !z3) {
                        rect.left = 0;
                    } else if (!z2 && z5 && !z3) {
                        rect.right = 0;
                    } else if (z2 && z4 && !z3) {
                        rect.right = 0;
                    } else if (z2 && z5 && !z3) {
                        rect.left = 0;
                    } else if (!z2 && z4 && z3) {
                        rect.right = 0;
                    } else if (!z2 && z5 && z3) {
                        rect.left = 0;
                    } else if (z2 && z4 && z3) {
                        rect.left = 0;
                    } else if (z2 && z5 && z3) {
                        rect.right = 0;
                    }
                }
            }
        });
    }
}
