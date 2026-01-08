package com.oplus.support.dmp.aiask.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.wr4;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DividerItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/widget/DividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDividerItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DividerItemDecoration.kt\ncom/oplus/support/dmp/aiask/widget/DividerItemDecoration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n*S KotlinDebug\n*F\n+ 1 DividerItemDecoration.kt\ncom/oplus/support/dmp/aiask/widget/DividerItemDecoration\n*L\n67#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final float f16059a;
    public final float b;
    public final Paint c;
    public final ArrayList<Integer> d = new ArrayList<>();

    public DividerItemDecoration(Context context, float f, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16059a = f;
        this.b = f2;
        Paint paint = new Paint();
        paint.setColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorDivider));
        paint.setStrokeWidth(wr4.b(0.33f));
        this.c = paint;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        Paint paint;
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childCount = recyclerView.getChildCount();
        ArrayList<RectF> arrayList = new ArrayList();
        int i4 = 0;
        while (true) {
            paint = this.c;
            if (i4 >= childCount) {
                break;
            }
            View childAt = recyclerView.getChildAt(i4);
            if (childAt != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    i = adapter.getItemViewType(childAdapterPosition);
                } else {
                    i = -4;
                }
                ArrayList<Integer> arrayList2 = this.d;
                boolean z2 = true;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.contains(Integer.valueOf(i))) {
                        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                        if (adapter2 != null) {
                            i2 = adapter2.getItemViewType(childAdapterPosition);
                        } else {
                            i2 = -4;
                        }
                        RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
                        if (adapter3 != null) {
                            i3 = adapter3.getItemViewType(childAdapterPosition + 1);
                        } else {
                            i3 = -4;
                        }
                        if (i2 == -4 || i3 == -4 || i2 != i3) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                        }
                    }
                }
                RectF rectF = new RectF();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (recyclerView.getLayoutDirection() != 1) {
                    z2 = false;
                }
                float f3 = this.b;
                float f4 = this.f16059a;
                if (z2) {
                    f = f3;
                } else {
                    f = f4;
                }
                if (z2) {
                    f2 = ((float) recyclerView.getWidth()) - f4;
                } else {
                    f2 = ((float) recyclerView.getWidth()) - f3;
                }
                float bottom = ((float) childAt.getBottom()) + ((float) ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                rectF.set(f, bottom, f2, paint.getStrokeWidth() + bottom);
                arrayList.add(rectF);
            }
            i4++;
        }
        for (RectF rectF2 : arrayList) {
            canvas.drawRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, paint);
        }
    }
}
