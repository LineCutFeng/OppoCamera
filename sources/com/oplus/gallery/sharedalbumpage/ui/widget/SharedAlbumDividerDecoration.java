package com.oplus.gallery.sharedalbumpage.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$color;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumDividerDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/widget/SharedAlbumDividerDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumDividerDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15441a;
    public final Paint b;
    public final int c;

    public SharedAlbumDividerDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15441a = context;
        Paint paint = new Paint();
        this.b = paint;
        this.c = 2;
        paint.setColor(context.getResources().getColor(R$color.shared_album_divider_line_color, null));
        this.c = (int) context.getResources().getDimension(R$dimen.shared_album_dynamic_list_divider);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(rect, view, recyclerView, state);
        rect.bottom = this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, recyclerView, state);
        int childCount = recyclerView.getChildCount();
        Context context = this.f15441a;
        float dimension = context.getResources().getDimension(R$dimen.shared_album_recycler_invite_username_margin_horizontal) + context.getResources().getDimension(R$dimen.shared_album_recycler_dynamic_avatar_width);
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - childAt.getPaddingEnd();
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
            canvas.drawRect(((float) childAt.getLeft()) + dimension, (float) bottom, (float) width, (float) (this.c + bottom), this.b);
        }
    }
}
