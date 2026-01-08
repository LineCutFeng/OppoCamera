package com.oplus.gallery.sharepage.widget;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.k7k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sum;
import com.oplus.gallery.sharepage.widget.ShareGallerySnapHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareGallerySnapHelper.kt */
@SourceDebugExtension({"SMAP\nShareGallerySnapHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGallerySnapHelper.kt\ncom/oplus/gallery/sharepage/widget/ShareGallerySnapHelper\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,169:1\n55#2,4:170\n*S KotlinDebug\n*F\n+ 1 ShareGallerySnapHelper.kt\ncom/oplus/gallery/sharepage/widget/ShareGallerySnapHelper\n*L\n153#1:170,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ShareGallerySnapHelper {
    public RecyclerView b;

    /* renamed from: a  reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f15507a = new AccelerateDecelerateInterpolator();
    public int c = -1;
    public final ShareGallerySnapHelper$scrollListener$1 d = new ShareGallerySnapHelper$scrollListener$1(this);
    public final k7k e = new k7k(this);

    public static void c(ShareGallerySnapHelper shareGallerySnapHelper) {
        RecyclerView recyclerView = shareGallerySnapHelper.b;
        if (recyclerView != null) {
            View view = null;
            if (recyclerView.getChildCount() != 0) {
                int right = (recyclerView.getRight() + recyclerView.getLeft()) / 2;
                int childCount = recyclerView.getChildCount();
                int i = Integer.MAX_VALUE;
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = recyclerView.getChildAt(i2);
                    int abs = Math.abs(((childAt.getRight() + childAt.getLeft()) / 2) - right);
                    if (abs < i) {
                        view = childAt;
                        i = abs;
                    }
                }
            }
            if (view != null) {
                shareGallerySnapHelper.d(view, true);
            }
        }
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        ShareGallerySnapHelper$scrollListener$1 shareGallerySnapHelper$scrollListener$1 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(shareGallerySnapHelper$scrollListener$1);
        }
        RecyclerView recyclerView3 = this.b;
        k7k k7k = this.e;
        if (recyclerView3 != null) {
            recyclerView3.removeOnLayoutChangeListener(k7k);
        }
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(shareGallerySnapHelper$scrollListener$1);
        }
        if (recyclerView != null) {
            recyclerView.addOnLayoutChangeListener(k7k);
        }
        c(this);
    }

    public final void b(int i, boolean z) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            this.c = i;
            RecyclerView.ViewHolder viewHolder = null;
            if (i < 0) {
                sum.a("snapItemToCenter. invalid position, position=", i, "GallerySnapHelper", null);
                return;
            }
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition != null) {
                View view = findViewHolderForAdapterPosition.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                d(view, z);
                viewHolder = findViewHolderForAdapterPosition;
            }
            if (viewHolder == null) {
                recyclerView.scrollToPosition(i);
                recyclerView.post(new Runnable(i, this, z) { // from class: com.oplus.aiunit.vision.j7k
                    public final /* synthetic */ int b;
                    public final /* synthetic */ ShareGallerySnapHelper c;
                    public final /* synthetic */ boolean d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        Intrinsics.checkNotNullParameter(recyclerView2, "$this_run");
                        ShareGallerySnapHelper shareGallerySnapHelper = this.c;
                        Intrinsics.checkNotNullParameter(shareGallerySnapHelper, "this$0");
                        RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(this.b);
                        if (findViewHolderForAdapterPosition2 != null) {
                            View view2 = findViewHolderForAdapterPosition2.itemView;
                            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                            shareGallerySnapHelper.d(view2, this.d);
                        }
                    }
                });
            }
        }
    }

    public final void d(View view, boolean z) {
        int i;
        int i2;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            i = recyclerView.getChildAdapterPosition(view);
        } else {
            i = -1;
        }
        this.c = i;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            i2 = ((view.getRight() + view.getLeft()) / 2) - ((recyclerView2.getRight() + recyclerView2.getLeft()) / 2);
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            kg8.e("GallerySnapHelper", "snapViewToCenter. snapDistance is 0, skip.", null);
        } else if (z) {
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 != null) {
                recyclerView3.smoothScrollBy(i2, 0, this.f15507a);
            }
        } else {
            RecyclerView recyclerView4 = this.b;
            if (recyclerView4 != null) {
                recyclerView4.scrollBy(i2, 0);
            }
        }
    }
}
