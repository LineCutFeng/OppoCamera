package com.oplus.gallery.photoeditor.editingvvm.beauty;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DividerItemDecoration.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/DividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f14770a;
    public final int b;
    public final Drawable c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    /* compiled from: DividerItemDecoration.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f14771a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.f14771a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14771a == (aVar = (a) obj).f14771a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f14771a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DividerLayoutParamInfo(dividerLeft=");
            sb.append(this.f14771a);
            sb.append(", dividerTop=");
            sb.append(this.b);
            sb.append(", dividerRight=");
            sb.append(this.c);
            sb.append(", dividerBottom=");
            return kj1.a(sb, this.d, ')');
        }
    }

    public DividerItemDecoration(int i, int i2, Context context, Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f14770a = i;
        this.b = i2;
        this.c = drawable;
        this.d = drawable.getIntrinsicHeight();
        this.e = drawable.getIntrinsicWidth();
        this.f = context.getResources().getDimensionPixelOffset(R$dimen.base_editor_menu_diver_vertical_margin_top);
        this.g = context.getResources().getDimensionPixelSize(R$dimen.base_editor_menu_special_item_spacing);
        this.h = context.getResources().getDimensionPixelSize(R$dimen.base_editor_menu_special_item_vertical_spacing);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (recyclerView.getChildAdapterPosition(view) == this.f14770a) {
            boolean z = false;
            if (linearLayoutManager != null && linearLayoutManager.getOrientation() == 0) {
                z = true;
            }
            int i = this.b;
            if (z) {
                rect.right = this.g - i;
            } else {
                rect.bottom = this.h - i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager;
        Integer num;
        a aVar;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (recyclerView.getChildAdapterPosition(childAt) == this.f14770a) {
                if (linearLayoutManager != null) {
                    num = Integer.valueOf(linearLayoutManager.getOrientation());
                } else {
                    num = null;
                }
                int i2 = this.d;
                int i3 = this.e;
                if (num != null && num.intValue() == 0) {
                    Intrinsics.checkNotNull(childAt);
                    EditorMenuItemView editorMenuItemView = (EditorMenuItemView) childAt.findViewById(R$id.base_editorMenuItem_item_icon);
                    if (editorMenuItemView != null) {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                        int top = editorMenuItemView.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        int b = kk.b(this.g, i3, 2, childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        int bottom = ((((editorMenuItemView.getBottom() - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - top) - i2) / 2) + top;
                        aVar = new a(b, bottom, i3 + b, i2 + bottom);
                    } else {
                        aVar = new a(0, 0, 0, 0);
                    }
                } else {
                    Intrinsics.checkNotNull(childAt);
                    View findViewById = childAt.findViewById(R$id.base_editorMenuItem_item_name);
                    if (findViewById != null) {
                        int right = (((findViewById.getRight() - findViewById.getLeft()) - i3) / 2) + findViewById.getLeft();
                        int bottom2 = childAt.getBottom() + this.f;
                        aVar = new a(right, bottom2, i3 + right, i2 + bottom2);
                    } else {
                        aVar = new a(0, 0, 0, 0);
                    }
                }
                Drawable drawable = this.c;
                drawable.setBounds(aVar.f14771a, aVar.b, aVar.c, aVar.d);
                drawable.draw(canvas);
            }
        }
    }
}
