package com.oplus.gallery.photoeditor.editingvvm.aihd.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.vl3;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdGuidePagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdGuidePagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdGuidePagerAdapter$ViewHolder;", "<init>", "()V", "ViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AihdGuidePagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14743a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AihdGuidePagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdGuidePagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int c = 0;

        /* renamed from: a  reason: collision with root package name */
        public final View f14744a;
        public final /* synthetic */ AihdGuidePagerAdapter b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AihdGuidePagerAdapter aihdGuidePagerAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.b = aihdGuidePagerAdapter;
            this.f14744a = view;
        }
    }

    /* compiled from: AihdGuidePagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        int i2;
        int i3;
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        int i4 = R$id.gp_effective_anim_view;
        View view = viewHolder2.f14744a;
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) view.findViewById(i4);
        AihdGuidePagerAdapter aihdGuidePagerAdapter = viewHolder2.b;
        if (((Boolean) aihdGuidePagerAdapter.f14743a.getValue()).booleanValue()) {
            effectiveAnimationView.setAnimation(R$raw.picture_editor_ai_face_hd_guide_anim);
        } else {
            effectiveAnimationView.setAnimation(R$raw.picture_editor_ai_image_enhance_anim);
        }
        effectiveAnimationView.postDelayed(new vl3(effectiveAnimationView, 6), 200);
        TextView textView = (TextView) view.findViewById(R$id.gp_guide_title);
        Lazy lazy = aihdGuidePagerAdapter.f14743a;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i2 = R$string.picture3d_editor_text_ai_face_hd;
        } else {
            i2 = R$string.picture3d_editor_text_aihd;
        }
        textView.setText(i2);
        TextView textView2 = (TextView) view.findViewById(R$id.gp_guide_desc);
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i3 = R$string.picture3d_editor_ai_face_hd_guide_content;
        } else {
            i3 = R$string.picture3d_editor_aihd_guide_content;
        }
        textView2.setText(i3);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.picture3d_editor_aihd_guide_content_vertical, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
