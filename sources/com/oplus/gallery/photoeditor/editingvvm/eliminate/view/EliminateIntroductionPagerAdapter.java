package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.f17;
import com.oplus.aiunit.vision.us4;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateIntroductionPagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionPagerAdapter$ViewHolder;", "ViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EliminateIntroductionPagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final List<f17> f14813a;

    /* compiled from: EliminateIntroductionPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionPagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int b = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f14814a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.f14814a = view;
        }
    }

    public EliminateIntroductionPagerAdapter(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        this.f14813a = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f14813a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        f17 f17 = this.f14813a.get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(f17, "data");
        int i2 = R$id.tv_introduction_title;
        View view = viewHolder2.f14814a;
        ((COUITextView) view.findViewById(i2)).setText(f17.f3923a);
        ((COUITextView) view.findViewById(R$id.tv_introduction_desc)).setText(f17.b);
        ((ImageView) view.findViewById(R$id.iv_introduction_icon)).setImageResource(f17.d);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) view.findViewById(R$id.effective_anim_view);
        effectiveAnimationView.setAnimation(f17.c);
        if (f17.e) {
            effectiveAnimationView.setProgress(0.0f);
            effectiveAnimationView.postDelayed(new us4(effectiveAnimationView, 2), 200);
            return;
        }
        effectiveAnimationView.cancelAnimation();
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_eliminate_introduction_content_vertical, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(inflate);
    }
}
