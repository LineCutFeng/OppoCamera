package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.nzn;
import com.oplus.aiunit.vision.ozn;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.w3o;
import com.oplus.aiunit.vision.xxb;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkStyleAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkStyleAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/sl6;", com.baidu.mapauto.auth.net.a.b, "WatermarkStyleViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkStyleAdapter extends BaseRecyclerAdapter<sl6> {
    public final Context o;
    public final Lazy p = LazyKt.lazy(new e(this));
    public final Lazy q = LazyKt.lazy(new g(this));
    public final Lazy r = LazyKt.lazy(new f(this));
    public final Lazy s = LazyKt.lazy(new c(this));
    public final Lazy t = LazyKt.lazy(new d(this));
    public final Lazy u = LazyKt.lazy(new b(this));

    /* compiled from: WatermarkStyleAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkStyleAdapter$WatermarkStyleViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static class WatermarkStyleViewHolder extends EditorAnimViewHolder {
        public ImageView d;
        public ImageView e;
        public ImageView f;
        public TextView g;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public WatermarkStyleViewHolder(View view, a aVar) {
            super(view, aVar, 4);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(aVar, "selectableAnimation");
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
        public final void z(Object obj) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(obj, "value");
            if (obj instanceof Drawable) {
                drawable = (Drawable) obj;
            } else {
                drawable = null;
            }
            if (drawable != null) {
                this.itemView.setBackground(drawable);
            }
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_editor_chip_disabled_text_color));
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_editor_chip_checked_text_color));
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_editor_chip_checked_bg_color));
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Drawable> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.d.getDrawable(R$drawable.picture3d_edit_privacy_watermark_red_point_shape);
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_spring_festival_words_gold_color));
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Typeface> {
        final /* synthetic */ WatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(WatermarkStyleAdapter watermarkStyleAdapter) {
            super(0);
            this.this$0 = watermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return this.this$0.d.getResources().getFont(R$font.source_han_serif_cn_bold);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkStyleAdapter(Context context, List<sl6> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.o = context;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final boolean A(int i) {
        if (super.A(i)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        a aVar = new a();
        Context context = this.d;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        if (xxb.f(context)) {
            aVar.e = context.getDrawable(R$drawable.picture3d_editor_style_watermark_item_select_special_bg);
        } else {
            aVar.e = context.getDrawable(R$drawable.picture3d_editor_style_watermark_item_select_special_en_bg);
        }
        aVar.d = context.getDrawable(R$drawable.picture3d_editor_style_watermark_item_select_normal_shape);
        aVar.f = context.getDrawable(R$drawable.picture3d_editor_style_watermark_item_unselect_normal_shape);
        EditorAnimViewHolder watermarkStyleViewHolder = new WatermarkStyleViewHolder(view, aVar);
        watermarkStyleViewHolder.v(false);
        watermarkStyleViewHolder.i(watermarkStyleViewHolder);
        return watermarkStyleViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_type_watermark_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        if (i == F()) {
            BaseRecyclerAdapter.a<T> aVar = this.f;
            if (aVar != 0) {
                aVar.i(view, i, this.c.get(i));
                return;
            }
            return;
        }
        super.I(i, i2, view);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void L(int i) {
        if (i != F()) {
            super.L(i);
        }
    }

    /* renamed from: R */
    public final WatermarkStyleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNull(K, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkStyleAdapter.WatermarkStyleViewHolder");
        WatermarkStyleViewHolder watermarkStyleViewHolder = (WatermarkStyleViewHolder) K;
        watermarkStyleViewHolder.d = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_item_view_image_left);
        watermarkStyleViewHolder.e = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_item_view_image_right);
        watermarkStyleViewHolder.f = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_red_dot);
        watermarkStyleViewHolder.g = (TextView) watermarkStyleViewHolder.findViewById(R$id.watermark_item_view_text);
        bt7.a(null, watermarkStyleViewHolder.itemView, new COUIPressFeedbackHelper(watermarkStyleViewHolder.itemView, 0));
        return watermarkStyleViewHolder;
    }

    public final void S(int i) {
        int i2 = 0;
        for (T t : this.c) {
            int i3 = i2 + 1;
            if (t.getViewId() == i) {
                L(i2);
                return;
            }
            i2 = i3;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        WatermarkStyleViewHolder watermarkStyleViewHolder;
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        ViewGroup.LayoutParams layoutParams = null;
        if (baseRecycleViewHolder instanceof WatermarkStyleViewHolder) {
            watermarkStyleViewHolder = (WatermarkStyleViewHolder) baseRecycleViewHolder;
        } else {
            watermarkStyleViewHolder = null;
        }
        if (watermarkStyleViewHolder != null) {
            watermarkStyleViewHolder.itemView.setId(sl62.getViewId());
            TextView textView = watermarkStyleViewHolder.g;
            if (textView != null) {
                textView.setText(sl62.getTextId());
            }
            int i2 = 2;
            if (sl62.isButtonBoxIconShow()) {
                TextView textView2 = watermarkStyleViewHolder.g;
                if (textView2 != null) {
                    textView2.setTypeface((Typeface) this.q.getValue());
                }
                ImageView imageView = watermarkStyleViewHolder.d;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = watermarkStyleViewHolder.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ImageView imageView3 = watermarkStyleViewHolder.f;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                if (sl62.isSelected()) {
                    i2 = 4;
                }
                watermarkStyleViewHolder.setSelectedState(i2);
                TextView textView3 = watermarkStyleViewHolder.g;
                if (textView3 != null) {
                    textView3.setTextColor(((Number) this.r.getValue()).intValue());
                }
            } else {
                ImageView imageView4 = watermarkStyleViewHolder.d;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                ImageView imageView5 = watermarkStyleViewHolder.e;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                ImageView imageView6 = watermarkStyleViewHolder.f;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
                if (sl62.isSelected()) {
                    i2 = 1;
                }
                watermarkStyleViewHolder.setSelectedState(i2);
                if (sl62.isSelected()) {
                    TextView textView4 = watermarkStyleViewHolder.g;
                    if (textView4 != null) {
                        textView4.setTextColor(((Number) this.s.getValue()).intValue());
                    }
                } else {
                    TextView textView5 = watermarkStyleViewHolder.g;
                    if (textView5 != null) {
                        textView5.setTextColor(((Number) this.t.getValue()).intValue());
                    }
                }
                if (sl62.isCornerTipsShow()) {
                    ImageView imageView7 = watermarkStyleViewHolder.f;
                    if (imageView7 != null) {
                        imageView7.setVisibility(0);
                    }
                    ImageView imageView8 = watermarkStyleViewHolder.f;
                    if (imageView8 != null) {
                        imageView8.setImageDrawable((Drawable) this.p.getValue());
                    }
                }
                TextView textView6 = watermarkStyleViewHolder.g;
                Context context = this.o;
                Resources resources = context.getResources();
                int i3 = R$dimen.spring_festival_watermark_icon_text_padding;
                float dimension = resources.getDimension(i3);
                float dimension2 = context.getResources().getDimension(i3);
                if (textView6 != null) {
                    layoutParams = textView6.getLayoutParams();
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginStart((int) dimension);
                layoutParams2.setMarginEnd((int) dimension2);
                textView6.setLayoutParams(layoutParams2);
            }
            if (!sl62.isSelectable() || !sl62.isEnable()) {
                TextView textView7 = watermarkStyleViewHolder.g;
                if (textView7 != null) {
                    textView7.setTextColor(((Number) this.u.getValue()).intValue());
                }
                watermarkStyleViewHolder.setSelectedState(5);
            }
        }
    }

    /* compiled from: WatermarkStyleAdapter.kt */
    @SourceDebugExtension({"SMAP\nWatermarkStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkStyleAdapter$WatermarkStyleSelectableAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,366:1\n54#2:367\n95#2,14:368\n32#2:382\n95#2,14:383\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkStyleAdapter$WatermarkStyleSelectableAnimation\n*L\n281#1:367\n281#1:368,14\n286#1:382\n286#1:383,14\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements mla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15061a;
        public h3a b;
        public int c;
        public Drawable d;
        public Drawable e;
        public Drawable f;
        public Drawable g;
        public Drawable h;

        public final Drawable b(int i) {
            if (i == 1) {
                if (this.g == null) {
                    this.g = this.d;
                }
                return this.g;
            } else if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (this.g == null) {
                            this.g = this.e;
                        }
                        return this.g;
                    } else if (i != 5) {
                        return null;
                    }
                }
                if (this.h == null) {
                    Drawable drawable = this.f;
                    if (drawable != null) {
                        drawable.setAlpha(85);
                    }
                    this.h = this.f;
                }
                return this.h;
            } else {
                if (this.h == null) {
                    this.h = this.f;
                }
                return this.h;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void i(EditorAnimViewHolder editorAnimViewHolder) {
            this.b = editorAnimViewHolder;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final boolean isSelected() {
            if (this.c == 1) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void setSelectedState(int i) {
            h3a h3a;
            int i2;
            long j;
            if (this.b != null) {
                int i3 = this.c;
                if (i3 == 0 || !this.f15061a) {
                    Drawable b = b(i);
                    if (!(b == null || (h3a = this.b) == null)) {
                        h3a.z(b);
                    }
                } else if (i != i3) {
                    int i4 = 0;
                    if (i3 != 1) {
                        i2 = 0;
                    } else {
                        i2 = 255;
                    }
                    if (i == 1) {
                        i4 = 255;
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(i2, i4);
                    if (i == 1) {
                        j = 280;
                    } else if (i != 2) {
                        j = 0;
                    } else {
                        j = 150;
                    }
                    ofInt.setDuration(j);
                    ofInt.setInterpolator(new COUIEaseInterpolator());
                    ofInt.addUpdateListener(new w3o(this, 1));
                    Intrinsics.checkNotNull(ofInt);
                    ofInt.addListener(new nzn(this));
                    ofInt.addListener(new ozn(this));
                    ofInt.start();
                }
                this.c = i;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void v(boolean z) {
            this.f15061a = z;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void y(int i, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            setSelectedState(i);
        }

        @Override // com.oplus.aiunit.vision.qz9
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        }
    }
}
