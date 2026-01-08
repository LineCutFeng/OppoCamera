package com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.aic;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AIGraffitiGuidePagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/ui/AIGraffitiGuidePagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/ui/AIGraffitiGuidePagerAdapter$ViewHolder;", "ViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIGraffitiGuidePagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final String f14737a;

    /* compiled from: AIGraffitiGuidePagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/ui/AIGraffitiGuidePagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int c = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f14738a;
        public final /* synthetic */ AIGraffitiGuidePagerAdapter b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AIGraffitiGuidePagerAdapter aIGraffitiGuidePagerAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.b = aIGraffitiGuidePagerAdapter;
            this.f14738a = view;
        }
    }

    public AIGraffitiGuidePagerAdapter(String str) {
        Intrinsics.checkNotNullParameter(str, Constant.PHOTO_USED);
        this.f14737a = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        int i2;
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        int i3 = R$id.gp_effective_anim_view;
        View view = viewHolder2.f14738a;
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) view.findViewById(i3);
        effectiveAnimationView.postDelayed(new s3o(effectiveAnimationView, 7), 200);
        view.postDelayed(new aic(4, view, view.findViewById(R$id.gp_line)), 500);
        List list = StringsKt__StringsKt.split$default(viewHolder2.b.f14737a, new String[]{","}, false, 0, 6, (Object) null);
        if (list.size() == 2) {
            i2 = Integer.parseInt((String) list.get(1));
        } else {
            i2 = 10;
        }
        COUITextView cOUITextView = (COUITextView) view.findViewById(R$id.gp_guide_desc);
        if (cOUITextView != null) {
            Intrinsics.checkNotNull(cOUITextView);
            String quantityString = cOUITextView.getResources().getQuantityString(R$plurals.basebiz_ai_graffiti_guide_panel_description, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            cOUITextView.setText(quantityString, TextView.BufferType.NORMAL);
            cOUITextView.setTooltipText(quantityString);
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_aigraffiti_guide_content_vertical, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
