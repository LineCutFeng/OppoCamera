package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qxn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditMenuItemView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkPersonalizedEditRestrictBgAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditRestrictBgAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/qxn;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditRestrictBgAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditRestrictBgAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditRestrictBgAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditRestrictBgAdapter extends BaseRecyclerAdapter<qxn> {
    public boolean o = true;

    /* compiled from: WatermarkPersonalizedEditRestrictBgAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkPersonalizedEditMenuItemView f15122a;
        public final /* synthetic */ WatermarkPersonalizedEditRestrictBgAdapter b;
        public final /* synthetic */ BaseRecycleViewHolder c;

        /* compiled from: WatermarkPersonalizedEditRestrictBgAdapter.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditRestrictBgAdapter$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0966a extends Lambda implements Function0<String> {
            final /* synthetic */ int $viewId;
            final /* synthetic */ WatermarkPersonalizedEditRestrictBgAdapter this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0966a(WatermarkPersonalizedEditRestrictBgAdapter watermarkPersonalizedEditRestrictBgAdapter, int i) {
                super(0);
                this.this$0 = watermarkPersonalizedEditRestrictBgAdapter;
                this.$viewId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTouch] click to be blocked, isAllItemClickable: " + this.this$0.o + ", viewId: " + this.$viewId;
            }
        }

        public a(WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView, WatermarkPersonalizedEditRestrictBgAdapter watermarkPersonalizedEditRestrictBgAdapter, BaseRecycleViewHolder baseRecycleViewHolder) {
            this.f15122a = watermarkPersonalizedEditMenuItemView;
            this.b = watermarkPersonalizedEditRestrictBgAdapter;
            this.c = baseRecycleViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            int action = motionEvent.getAction();
            WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = this.f15122a;
            if (action == 0) {
                watermarkPersonalizedEditMenuItemView.a(1.0f, 0.95f);
                int id = view.getId();
                WatermarkPersonalizedEditRestrictBgAdapter watermarkPersonalizedEditRestrictBgAdapter = this.b;
                if (!watermarkPersonalizedEditRestrictBgAdapter.o || watermarkPersonalizedEditRestrictBgAdapter.A(id)) {
                    kg8.c("WatermarkPersonalizedEditRestrictBgAdapter", 3, new C0966a(watermarkPersonalizedEditRestrictBgAdapter, id));
                    return true;
                }
                watermarkPersonalizedEditRestrictBgAdapter.b = id;
                watermarkPersonalizedEditRestrictBgAdapter.I(this.c.getLayoutPosition(), id, view);
            } else if (action == 1 || action == 3) {
                watermarkPersonalizedEditMenuItemView.a(0.95f, 1.0f);
            }
            return true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditRestrictBgAdapter(List list, BaseActivity baseActivity) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_personalise_restrict_bg_list_item;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int i2 = R$layout.picture3d_editor_personalise_restrict_bg_list_item;
        if (i2 != 0) {
            view = this.e.inflate(i2, viewGroup, false);
        } else {
            view = null;
        }
        BaseRecycleViewHolder baseRecycleViewHolder = new BaseRecycleViewHolder(view);
        View view2 = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
        WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = (WatermarkPersonalizedEditMenuItemView) ((LinearLayout) view2).findViewById(R$id.restrict_bg_color);
        watermarkPersonalizedEditMenuItemView.setOnTouchListener(new a(watermarkPersonalizedEditMenuItemView, this, baseRecycleViewHolder));
        Intrinsics.checkNotNull(baseRecycleViewHolder);
        return baseRecycleViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, qxn qxn) {
        String str;
        qxn qxn2 = qxn;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(qxn2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.iv_restrict_bg_color_ring);
        ImageView imageView2 = (ImageView) linearLayout.findViewById(R$id.iv_restrict_bg_color);
        if (qxn2.d == 0 && (str = qxn2.e) != null) {
            imageView2.setImageDrawable(new ColorDrawable(Color.parseColor(str)));
        }
        if (qxn2.isSelected()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
    }
}
