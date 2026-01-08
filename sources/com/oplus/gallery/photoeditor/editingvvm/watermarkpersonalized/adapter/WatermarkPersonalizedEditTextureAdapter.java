package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qxn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditMenuItemView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkPersonalizedEditTextureAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditTextureAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/qxn;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditTextureAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditTextureAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditTextureAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditTextureAdapter extends BaseRecyclerAdapter<qxn> {
    public final int o;
    public boolean p = true;

    /* compiled from: WatermarkPersonalizedEditTextureAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkPersonalizedEditMenuItemView f15123a;
        public final /* synthetic */ WatermarkPersonalizedEditTextureAdapter b;
        public final /* synthetic */ BaseRecycleViewHolder c;

        /* compiled from: WatermarkPersonalizedEditTextureAdapter.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditTextureAdapter$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0967a extends Lambda implements Function0<String> {
            final /* synthetic */ int $viewId;
            final /* synthetic */ WatermarkPersonalizedEditTextureAdapter this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0967a(WatermarkPersonalizedEditTextureAdapter watermarkPersonalizedEditTextureAdapter, int i) {
                super(0);
                this.this$0 = watermarkPersonalizedEditTextureAdapter;
                this.$viewId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTouch] click to be blocked, isAllItemClickable: " + this.this$0.p + ", viewId: " + this.$viewId;
            }
        }

        public a(WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView, WatermarkPersonalizedEditTextureAdapter watermarkPersonalizedEditTextureAdapter, BaseRecycleViewHolder baseRecycleViewHolder) {
            this.f15123a = watermarkPersonalizedEditMenuItemView;
            this.b = watermarkPersonalizedEditTextureAdapter;
            this.c = baseRecycleViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            int action = motionEvent.getAction();
            WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = this.f15123a;
            if (action == 0) {
                watermarkPersonalizedEditMenuItemView.a(1.0f, 0.95f);
                int id = view.getId();
                WatermarkPersonalizedEditTextureAdapter watermarkPersonalizedEditTextureAdapter = this.b;
                if (!watermarkPersonalizedEditTextureAdapter.p || watermarkPersonalizedEditTextureAdapter.A(id)) {
                    kg8.c("WatermarkPersonalizedEditPictureAdapter", 3, new C0967a(watermarkPersonalizedEditTextureAdapter, id));
                    return true;
                }
                watermarkPersonalizedEditTextureAdapter.b = id;
                watermarkPersonalizedEditTextureAdapter.I(this.c.getLayoutPosition(), id, view);
            } else if (action == 1 || action == 3) {
                watermarkPersonalizedEditMenuItemView.a(0.95f, 1.0f);
            }
            return true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditTextureAdapter(List list, BaseActivity baseActivity, int i) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.o = i;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_personalise_texture_list_item;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int i2 = R$layout.picture3d_editor_personalise_texture_list_item;
        if (i2 != 0) {
            view = this.e.inflate(i2, viewGroup, false);
        } else {
            view = null;
        }
        BaseRecycleViewHolder baseRecycleViewHolder = new BaseRecycleViewHolder(view);
        View view2 = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
        WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = (WatermarkPersonalizedEditMenuItemView) ((LinearLayout) view2).findViewById(R$id.edit_picture_item_layout);
        watermarkPersonalizedEditMenuItemView.setOnTouchListener(new a(watermarkPersonalizedEditMenuItemView, this, baseRecycleViewHolder));
        Intrinsics.checkNotNull(baseRecycleViewHolder);
        return baseRecycleViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, qxn qxn) {
        String str;
        int i2;
        TextView textView;
        qxn qxn2 = qxn;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(qxn2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.iv_picture_ring);
        ImageView imageView2 = (ImageView) linearLayout.findViewById(R$id.iv_picture);
        COUICardView cOUICardView = (COUICardView) linearLayout.findViewById(R$id.card_view_picture);
        String str2 = qxn2.b;
        if (!(str2 == null || (textView = (TextView) linearLayout.findViewById(R$id.logo_tv)) == null)) {
            textView.setText(str2);
        }
        if (this.o == WatermarkPersonalizedEditSection.i1) {
            View findViewById = linearLayout.findViewById(R$id.picture_item_head);
            int i3 = 8;
            if (findViewById != null) {
                if (i == 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                findViewById.setVisibility(i2);
            }
            View findViewById2 = linearLayout.findViewById(R$id.picture_item_footer);
            if (findViewById2 != null) {
                if (i == this.c.size() - 1) {
                    i3 = 0;
                }
                findViewById2.setVisibility(i3);
            }
        }
        cOUICardView.setCardBackgroundColor(ContextCompat.getColor(this.d, R$color.picture3d_editor_personalise_logo_item_background_dark));
        if (qxn2.isSelected()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        int i4 = qxn2.d;
        if (i4 == 3 || i4 == 4) {
            Bitmap bitmap = qxn2.c;
            if (bitmap != null && imageView2 != null) {
                imageView2.setImageBitmap(bitmap);
            }
        } else if (i4 == 0 && (str = qxn2.e) != null && imageView2 != null) {
            imageView2.setBackgroundColor(Color.parseColor(str));
        }
    }
}
