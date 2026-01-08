package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.b6l;
import com.oplus.aiunit.vision.cnj;
import com.oplus.aiunit.vision.z63;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class StableColorPageAdapter extends RecyclerView.Adapter<TheViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final ViewPager2 f16290a;
    public final List<Integer> b;
    public Function1<? super Integer, Unit> f;
    public Function0<Unit> g;
    public PopupWindow h;
    public DeToolkitCheckedImageView i;
    public int c = -1;
    public int d = 10;
    public final int e = 10;
    public final cnj j = new cnj(this, 3);
    public final b6l k = new b6l(this);

    /* compiled from: DeToolkitColorPicker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/StableColorPageAdapter$TheViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public final class TheViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final Flow f16291a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public TheViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.flow);
            Intrinsics.checkNotNullExpressionValue(findViewById, "itemView.findViewById(R.id.flow)");
            this.f16291a = (Flow) findViewById;
        }
    }

    public StableColorPageAdapter(ViewPager2 viewPager2, List list) {
        Intrinsics.checkNotNullParameter(viewPager2, "pager");
        Intrinsics.checkNotNullParameter(list, "colors");
        this.f16290a = viewPager2;
        this.b = list;
    }

    public final boolean A(int i) {
        List<Integer> list = this.b;
        if (i == list.size() - 1 && list.get(i).intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return (int) ((float) Math.ceil((double) (((float) this.b.size()) / ((float) this.d))));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(TheViewHolder theViewHolder, int i) {
        TheViewHolder theViewHolder2 = theViewHolder;
        Intrinsics.checkNotNullParameter(theViewHolder2, "holder");
        View view = theViewHolder2.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        constraintLayout.setLayoutDirection(0);
        constraintLayout.removeViews(1, constraintLayout.getChildCount() - 1);
        LayoutInflater from = LayoutInflater.from(constraintLayout.getContext());
        ArrayList arrayList = new ArrayList();
        int i2 = this.d;
        int min = Math.min((i + 1) * i2, this.b.size());
        for (int i3 = i2 * i; i3 < min; i3++) {
            Intrinsics.checkNotNullExpressionValue(from, "inflater");
            arrayList.add(Integer.valueOf(z(constraintLayout, from, i3)));
        }
        theViewHolder2.f16291a.setReferencedIds(CollectionsKt.toIntArray(arrayList));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final TheViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.de_toolkit_color_picker_stable_colors_page, viewGroup, false);
        ((Flow) inflate.findViewById(R$id.flow)).setMaxElementsWrap(this.d / 2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        return new TheViewHolder(inflate);
    }

    public final int z(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        boolean z = false;
        View inflate = layoutInflater.inflate(R$layout.de_toolkit_color_picker_stable_colors_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView");
        DeToolkitCheckedImageView deToolkitCheckedImageView = (DeToolkitCheckedImageView) inflate;
        deToolkitCheckedImageView.setId(View.generateViewId());
        if (i == this.c) {
            z = true;
        }
        deToolkitCheckedImageView.setChecked(z);
        deToolkitCheckedImageView.setTag(Integer.valueOf(i));
        deToolkitCheckedImageView.setOnClickListener(this.j);
        deToolkitCheckedImageView.setOnLongClickListener(this.k);
        deToolkitCheckedImageView.setContentDescription(viewGroup.getContext().getString(R$string.de_toolkit_switch_color));
        if (deToolkitCheckedImageView.c) {
            this.i = deToolkitCheckedImageView;
        }
        boolean A = A(i);
        if (A) {
            deToolkitCheckedImageView.setImageResource(R$drawable.de_toolkit_color_picker_stable_color_add);
            deToolkitCheckedImageView.setBackground(null);
            deToolkitCheckedImageView.setContentDescription(viewGroup.getContext().getString(R$string.de_toolkit_add_new_color));
        } else {
            deToolkitCheckedImageView.setImageColor(this.b.get(i).intValue());
        }
        if (i < this.e - 1 || A) {
            deToolkitCheckedImageView.setOnLongClickListener(null);
        }
        viewGroup.addView(deToolkitCheckedImageView);
        return deToolkitCheckedImageView.getId();
    }
}
