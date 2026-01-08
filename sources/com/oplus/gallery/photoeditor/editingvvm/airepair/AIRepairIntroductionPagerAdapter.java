package com.oplus.gallery.photoeditor.editingvvm.airepair;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.AIRepairIntroductionDialog;
import com.oplus.aiunit.vision.hf;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.to4;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIRepairIntroductionPagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionPagerAdapter$ViewHolder;", "ViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIRepairIntroductionPagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final List<AIRepairIntroductionDialog> f14765a;

    /* compiled from: AIRepairIntroductionPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionPagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nAIRepairIntroductionPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairIntroductionPagerAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionPagerAdapter$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,117:1\n262#2,2:118\n*S KotlinDebug\n*F\n+ 1 AIRepairIntroductionPagerAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionPagerAdapter$ViewHolder\n*L\n113#1:118,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int d = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f14766a;
        public final COUITextView b;
        public final COUITextView c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.f14766a = view;
            this.b = (COUITextView) view.findViewById(R$id.tv_label_after);
            this.c = (COUITextView) view.findViewById(R$id.tv_label_before);
        }

        public static final void D(ViewHolder viewHolder) {
            COUITextView cOUITextView = viewHolder.b;
            Intrinsics.checkNotNullExpressionValue(cOUITextView, "labelAfter");
            E(cOUITextView, 500, true);
            COUITextView cOUITextView2 = viewHolder.c;
            Intrinsics.checkNotNullExpressionValue(cOUITextView2, "labelBefore");
            E(cOUITextView2, 500, true);
            Intrinsics.checkNotNullExpressionValue(cOUITextView, "labelAfter");
            E(cOUITextView, 3750, false);
            Intrinsics.checkNotNullExpressionValue(cOUITextView2, "labelBefore");
            E(cOUITextView2, 3750, false);
        }

        public static void E(COUITextView cOUITextView, int i, boolean z) {
            nd6.d(cOUITextView, z, i, 200, new COUIEaseInterpolator(), new hf(cOUITextView, z));
        }
    }

    public AIRepairIntroductionPagerAdapter(List<AIRepairIntroductionDialog> list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        this.f14765a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f14765a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        AIRepairIntroductionDialog ifVar = this.f14765a.get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(ifVar, "data");
        int i2 = R$id.iv_introduction_icon;
        View view = viewHolder2.f14766a;
        ((ImageView) view.findViewById(i2)).setImageResource(ifVar.f5464a);
        ((COUITextView) view.findViewById(R$id.tv_introduction_title)).setText(ifVar.b);
        ((COUITextView) view.findViewById(R$id.tv_introduction_desc)).setText(ifVar.c);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) view.findViewById(R$id.effective_anim_view);
        effectiveAnimationView.setAnimation(ifVar.d);
        if (ifVar.e) {
            effectiveAnimationView.setProgress(0.0f);
            effectiveAnimationView.postDelayed(new to4(effectiveAnimationView, 4), 200);
            effectiveAnimationView.addAnimatorListener(new a(viewHolder2));
            return;
        }
        effectiveAnimationView.cancelAnimation();
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_ai_repair_introduction_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(inflate);
    }
}
