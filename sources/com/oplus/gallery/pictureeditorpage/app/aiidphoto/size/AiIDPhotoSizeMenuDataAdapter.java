package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.br6;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.pk2;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.rug;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIDPhotoSizeMenuDataAdapter.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/AiIDPhotoSizeMenuDataAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/AiIDPhotoSizeMenuDataAdapter$PhotoSizeViewHolder;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/rga;", com.baidu.mapauto.auth.net.a.b, "PhotoSizeViewHolder", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiIDPhotoSizeMenuDataAdapter extends RecyclerView.Adapter<PhotoSizeViewHolder> implements View.OnClickListener, rga {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15252a;
    public final List<rug> b;
    public a c;
    public boolean d = true;
    public int e = -1;
    public rug f;
    public int g;

    /* compiled from: AiIDPhotoSizeMenuDataAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/AiIDPhotoSizeMenuDataAdapter$PhotoSizeViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class PhotoSizeViewHolder extends EditorAnimViewHolder {
        public final SuitableSizeTextView d;
        public final SuitableSizeTextView e;
        public final View f;
        public final View g;
        public final int h;
        public rug i;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoSizeViewHolder(View view) {
            super(view, new br6(), 4);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.tv_size_title);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.d = (SuitableSizeTextView) findViewById;
            View findViewById2 = view.findViewById(R$id.tv_size_summary);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.e = (SuitableSizeTextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.item_container);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.f = findViewById3;
            View findViewById4 = view.findViewById(R$id.view_selected_background);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.g = findViewById4;
            this.h = Color.alpha(view.getContext().getColor(R$color.base_editor_menu_item_mask));
        }

        public final rug D() {
            rug rug = this.i;
            if (rug != null) {
                return rug;
            }
            Intrinsics.throwUninitializedPropertyAccessException(TrackHelper.KEY_ENTRY);
            return null;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
        public final void z(Object obj) {
            Float f;
            Intrinsics.checkNotNullParameter(obj, "value");
            if (obj instanceof Float) {
                f = (Float) obj;
            } else {
                f = null;
            }
            if (f != null) {
                this.g.setAlpha(f.floatValue());
            }
        }
    }

    /* compiled from: AiIDPhotoSizeMenuDataAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(rug rug);

        void b(rug rug, int i);
    }

    public AiIDPhotoSizeMenuDataAdapter(Context context, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "sizeTemplates");
        this.f15252a = context;
        this.b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(PhotoSizeViewHolder photoSizeViewHolder, int i) {
        float f;
        float f2;
        boolean z;
        PhotoSizeViewHolder photoSizeViewHolder2 = photoSizeViewHolder;
        Intrinsics.checkNotNullParameter(photoSizeViewHolder2, "viewHolder");
        rug rug = this.b.get(i);
        photoSizeViewHolder2.getClass();
        Intrinsics.checkNotNullParameter(rug, "<set-?>");
        photoSizeViewHolder2.i = rug;
        photoSizeViewHolder2.itemView.setTag(photoSizeViewHolder2);
        String str = rug.f9636a;
        SuitableSizeTextView suitableSizeTextView = photoSizeViewHolder2.d;
        suitableSizeTextView.setText(str);
        boolean z2 = rug.f;
        SuitableSizeTextView suitableSizeTextView2 = photoSizeViewHolder2.e;
        if (!z2) {
            suitableSizeTextView2.setText(rug.a());
        } else if (rug.c <= 0 || rug.d <= 0) {
            suitableSizeTextView2.setText(R$string.picture3d_aiidphoto_size_setting);
        } else {
            suitableSizeTextView2.setText(rug.a());
        }
        ViewGroup.LayoutParams layoutParams = photoSizeViewHolder2.itemView.getLayoutParams();
        int i2 = this.g;
        Context context = this.f15252a;
        if (i2 == 0) {
            layoutParams.width = -2;
            f2 = context.getResources().getDimension(R$dimen.picture3d_editor_menu_size_item_title_text_size_sp);
            f = context.getResources().getDimension(R$dimen.picture3d_editor_menu_size_item_summary_text_size_sp);
        } else {
            layoutParams.width = context.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_menu_size_item_min_width_landscape);
            f2 = context.getResources().getDimension(R$dimen.picture3d_editor_menu_size_item_title_text_size_landscape_sp);
            f = context.getResources().getDimension(R$dimen.picture3d_editor_menu_size_item_summary_text_size_landscape_sp);
        }
        photoSizeViewHolder2.itemView.setLayoutParams(layoutParams);
        suitableSizeTextView2.a(f);
        suitableSizeTextView.a(f2);
        int i3 = 1;
        if (i == this.e) {
            z = true;
        } else {
            z = false;
        }
        photoSizeViewHolder2.itemView.setSelected(z);
        if (!z) {
            i3 = 2;
        }
        zt1.b(photoSizeViewHolder2, i3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view.getTag() instanceof PhotoSizeViewHolder) && this.d) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder");
            PhotoSizeViewHolder photoSizeViewHolder = (PhotoSizeViewHolder) tag;
            rug D = photoSizeViewHolder.D();
            String str2 = D.f9636a;
            rug rug = this.f;
            if (rug != null) {
                str = rug.f9636a;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str2, str)) {
                this.f = D;
                mla mla = photoSizeViewHolder.b;
                if (mla != null) {
                    z = mla.isSelected();
                } else {
                    z = false;
                }
                if (z && photoSizeViewHolder.D().f) {
                    a aVar = this.c;
                    if (aVar != null) {
                        aVar.a(photoSizeViewHolder.D());
                    }
                } else if (photoSizeViewHolder.D().c <= 0 || photoSizeViewHolder.D().d <= 0) {
                    a aVar2 = this.c;
                    if (aVar2 != null) {
                        aVar2.a(photoSizeViewHolder.D());
                    }
                } else {
                    int bindingAdapterPosition = photoSizeViewHolder.getBindingAdapterPosition();
                    if (this.e != bindingAdapterPosition) {
                        StringBuilder sb = new StringBuilder("selectOrShowPanel index:");
                        sb.append(bindingAdapterPosition);
                        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                        d3c.a(sb, this.e, "AiIDPhotoSizeMenuDataAdapter", null);
                        a aVar3 = this.c;
                        if (aVar3 != null) {
                            aVar3.b(photoSizeViewHolder.D(), bindingAdapterPosition);
                        }
                        z(bindingAdapterPosition);
                    }
                }
            }
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final PhotoSizeViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f15252a).inflate(R$layout.picture3d_editor_size_item_layout, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        PhotoSizeViewHolder photoSizeViewHolder = new PhotoSizeViewHolder(inflate);
        photoSizeViewHolder.itemView.setOnClickListener(this);
        photoSizeViewHolder.itemView.setOnTouchListener(new pk2(photoSizeViewHolder, 1));
        photoSizeViewHolder.v(true);
        photoSizeViewHolder.i(photoSizeViewHolder);
        photoSizeViewHolder.j(photoSizeViewHolder.itemView);
        photoSizeViewHolder.f(new a(photoSizeViewHolder));
        Drawable background = photoSizeViewHolder.f.getBackground();
        if (background != null) {
            background.setAlpha(photoSizeViewHolder.h);
        }
        return photoSizeViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(PhotoSizeViewHolder photoSizeViewHolder) {
        PhotoSizeViewHolder photoSizeViewHolder2 = photoSizeViewHolder;
        Intrinsics.checkNotNullParameter(photoSizeViewHolder2, "holder");
        super.onViewRecycled(photoSizeViewHolder2);
        zt1.a(photoSizeViewHolder2);
    }

    @Override // com.oplus.aiunit.vision.rga
    public final void setOrientation(int i) {
        if (this.g != i) {
            this.g = i;
            notifyDataSetChanged();
        }
    }

    public final void z(int i) {
        int i2 = this.e;
        this.e = i;
        notifyItemChanged(i);
        if (this.e != i2) {
            notifyItemChanged(i2);
        }
    }
}
