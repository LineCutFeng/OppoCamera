package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter;

import android.content.Context;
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
import com.oplus.aiunit.vision.rwn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditPictureAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.BackgroundType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.Type;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditMenuItemView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkPersonalizedEditPictureAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditPictureAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/rwn;", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditPictureAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditPictureAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditPictureAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n1#2:285\n1864#3,3:286\n*S KotlinDebug\n*F\n+ 1 WatermarkPersonalizedEditPictureAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/adapter/WatermarkPersonalizedEditPictureAdapter\n*L\n238#1:286,3\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditPictureAdapter extends BaseRecyclerAdapter<rwn> {
    public final int o;
    public boolean p = true;
    public a q;

    /* compiled from: WatermarkPersonalizedEditPictureAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(View view, int i, rwn rwn);
    }

    /* compiled from: WatermarkPersonalizedEditPictureAdapter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15120a;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.PICTURE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.PICTURE_BUILT_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.PICTURE_REMOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15120a = iArr;
        }
    }

    /* compiled from: WatermarkPersonalizedEditPictureAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WatermarkPersonalizedEditMenuItemView f15121a;
        public final /* synthetic */ WatermarkPersonalizedEditPictureAdapter b;
        public final /* synthetic */ BaseRecycleViewHolder c;

        /* compiled from: WatermarkPersonalizedEditPictureAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $viewId;
            final /* synthetic */ WatermarkPersonalizedEditPictureAdapter this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter, int i) {
                super(0);
                this.this$0 = watermarkPersonalizedEditPictureAdapter;
                this.$viewId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTouch] click to be blocked, isAllItemClickable: " + this.this$0.p + ", viewId: " + this.$viewId;
            }
        }

        public c(WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView, WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter, BaseRecycleViewHolder baseRecycleViewHolder) {
            this.f15121a = watermarkPersonalizedEditMenuItemView;
            this.b = watermarkPersonalizedEditPictureAdapter;
            this.c = baseRecycleViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            int action = motionEvent.getAction();
            WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = this.f15121a;
            if (action == 0) {
                watermarkPersonalizedEditMenuItemView.a(1.0f, 0.95f);
                int id = view.getId();
                WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = this.b;
                if (!watermarkPersonalizedEditPictureAdapter.p || watermarkPersonalizedEditPictureAdapter.A(id)) {
                    kg8.c("WatermarkPersonalizedEditPictureAdapter", 3, new a(watermarkPersonalizedEditPictureAdapter, id));
                    return true;
                }
                watermarkPersonalizedEditPictureAdapter.b = id;
                watermarkPersonalizedEditPictureAdapter.I(this.c.getLayoutPosition(), id, view);
            } else if (action == 1 || action == 3) {
                watermarkPersonalizedEditMenuItemView.a(0.95f, 1.0f);
            }
            return true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditPictureAdapter(List list, BaseActivity baseActivity, int i) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.o = i;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_personalise_picture_list_item;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int i2 = R$layout.picture3d_editor_personalise_picture_list_item;
        if (i2 != 0) {
            view = this.e.inflate(i2, viewGroup, false);
        } else {
            view = null;
        }
        BaseRecycleViewHolder baseRecycleViewHolder = new BaseRecycleViewHolder(view);
        View view2 = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view2;
        WatermarkPersonalizedEditMenuItemView watermarkPersonalizedEditMenuItemView = (WatermarkPersonalizedEditMenuItemView) linearLayout.findViewById(R$id.edit_picture_item_layout);
        watermarkPersonalizedEditMenuItemView.setOnTouchListener(new c(watermarkPersonalizedEditMenuItemView, this, baseRecycleViewHolder));
        ((ImageView) linearLayout.findViewById(R$id.iv_right_top_delete)).setOnClickListener(new View.OnClickListener(baseRecycleViewHolder) { // from class: com.oplus.aiunit.vision.qwn
            public final /* synthetic */ BaseRecycleViewHolder b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                WatermarkPersonalizedEditPictureAdapter.a aVar;
                WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = WatermarkPersonalizedEditPictureAdapter.this;
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditPictureAdapter, "this$0");
                Intrinsics.checkNotNull(view3);
                int layoutPosition = this.b.getLayoutPosition();
                if (layoutPosition < 0) {
                    watermarkPersonalizedEditPictureAdapter.getClass();
                } else if (layoutPosition < watermarkPersonalizedEditPictureAdapter.c.size()) {
                    rwn rwn = (rwn) watermarkPersonalizedEditPictureAdapter.c.get(layoutPosition);
                    if (rwn != null && (aVar = watermarkPersonalizedEditPictureAdapter.q) != null) {
                        aVar.a(view3, layoutPosition, rwn);
                        return;
                    }
                    return;
                }
                kg8.K("WatermarkPersonalizedEditPictureAdapter", "<itemDeleteClickEvent> position outside expectations!", null);
            }
        });
        Intrinsics.checkNotNull(baseRecycleViewHolder);
        return baseRecycleViewHolder;
    }

    public final void R(BackgroundType backgroundType) {
        Intrinsics.checkNotNullParameter(backgroundType, "type");
        Iterable iterable = this.c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            rwn rwn = (rwn) obj;
            rwn.getClass();
            Intrinsics.checkNotNullParameter(backgroundType, "<set-?>");
            rwn.b = backgroundType;
            BackgroundType backgroundType2 = BackgroundType.LIGHT;
            Context context = this.d;
            if (backgroundType == backgroundType2) {
                Integer num = rwn.c;
                if (num != null) {
                    rwn.e = context.getResources().getResourceEntryName(num.intValue());
                }
            } else {
                Integer num2 = rwn.d;
                if (num2 != null) {
                    rwn.e = context.getResources().getResourceEntryName(num2.intValue());
                }
            }
            notifyItemChanged(i);
            i = i2;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, rwn rwn) {
        Unit unit;
        int i2;
        TextView textView;
        rwn rwn2 = rwn;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(rwn2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.iv_picture_ring);
        ImageView imageView2 = (ImageView) linearLayout.findViewById(R$id.iv_picture);
        ImageView imageView3 = (ImageView) linearLayout.findViewById(R$id.iv_right_top_delete);
        COUICardView cOUICardView = (COUICardView) linearLayout.findViewById(R$id.card_view_picture);
        String str = rwn2.h;
        if (!(str == null || (textView = (TextView) linearLayout.findViewById(R$id.logo_tv)) == null)) {
            textView.setText(str);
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
        int i4 = b.f15120a[rwn2.f9674a.ordinal()];
        Context context = this.d;
        Integer num = rwn2.c;
        if (i4 == 1) {
            if (rwn2.isSelected()) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            cOUICardView.setCardBackgroundColor(ContextCompat.getColor(context, R$color.picture3d_editor_personalise_logo_item_background_dark));
            if (num != null) {
                int intValue = num.intValue();
                if (imageView2 != null) {
                    imageView2.setImageResource(intValue);
                }
            }
        } else if (i4 == 2) {
            if (rwn2.isSelected()) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            if (rwn2.b == BackgroundType.LIGHT) {
                cOUICardView.setCardBackgroundColor(ContextCompat.getColor(context, R$color.picture3d_editor_personalise_logo_item_background_light));
            } else {
                cOUICardView.setCardBackgroundColor(ContextCompat.getColor(context, R$color.picture3d_editor_personalise_logo_item_background_dark));
                num = rwn2.d;
            }
            if (num != null) {
                int intValue2 = num.intValue();
                if (imageView2 != null) {
                    imageView2.setImageResource(intValue2);
                }
            }
            imageView3.setVisibility(4);
        } else if (i4 == 3) {
            if (rwn2.isSelected()) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            String str2 = rwn2.i;
            if (str2 != null) {
                cOUICardView.setCardBackgroundColor(Color.parseColor(str2));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                cOUICardView.setCardBackgroundColor(ContextCompat.getColor(context, R$color.picture3d_editor_personalise_logo_item_background_dark));
            }
            Bitmap bitmap = rwn2.f;
            if (!(bitmap == null || imageView2 == null)) {
                imageView2.setImageBitmap(bitmap);
            }
            imageView3.setVisibility(4);
        }
    }
}
