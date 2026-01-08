package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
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
import com.oplus.aiunit.vision.q4l;
import com.oplus.aiunit.vision.r4l;
import com.oplus.aiunit.vision.s4l;
import com.oplus.aiunit.vision.sl6;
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

/* compiled from: SpringFestivalWatermarkStyleAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/SpringFestivalWatermarkStyleAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/sl6;", com.baidu.mapauto.auth.net.a.b, "SpringWatermarkViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SpringFestivalWatermarkStyleAdapter extends BaseRecyclerAdapter<sl6> {
    public final Context o;
    public final Lazy p = LazyKt.lazy(new c(this));
    public final Lazy q = LazyKt.lazy(new b(this));

    /* compiled from: SpringFestivalWatermarkStyleAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/SpringFestivalWatermarkStyleAdapter$SpringWatermarkViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static class SpringWatermarkViewHolder extends EditorAnimViewHolder {
        public ImageView d;
        public TextView e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public SpringWatermarkViewHolder(View view, a aVar) {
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

    /* compiled from: SpringFestivalWatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ SpringFestivalWatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter) {
            super(0);
            this.this$0 = springFestivalWatermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getColor(R$color.picture3d_spring_festival_words_gold_color));
        }
    }

    /* compiled from: SpringFestivalWatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Typeface> {
        final /* synthetic */ SpringFestivalWatermarkStyleAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SpringFestivalWatermarkStyleAdapter springFestivalWatermarkStyleAdapter) {
            super(0);
            this.this$0 = springFestivalWatermarkStyleAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return this.this$0.d.getResources().getFont(R$font.source_han_serif_cn_bold);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SpringFestivalWatermarkStyleAdapter(Context context, List<sl6> list) {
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
            aVar.d = context.getDrawable(R$drawable.picture3d_editor_spring_watermark_item_select_bg);
        } else {
            aVar.d = context.getDrawable(R$drawable.picture3d_editor_spring_watermark_item_select_en_bg);
        }
        aVar.e = context.getDrawable(R$drawable.picture3d_editor_style_watermark_item_unselect_spe_shape);
        EditorAnimViewHolder springWatermarkViewHolder = new SpringWatermarkViewHolder(view, aVar);
        springWatermarkViewHolder.v(false);
        springWatermarkViewHolder.i(springWatermarkViewHolder);
        return springWatermarkViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_spring_watermark_item_layout;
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
    public final SpringWatermarkViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNull(K, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter.SpringWatermarkViewHolder");
        SpringWatermarkViewHolder springWatermarkViewHolder = (SpringWatermarkViewHolder) K;
        springWatermarkViewHolder.d = (ImageView) springWatermarkViewHolder.findViewById(R$id.watermark_item_view_image);
        springWatermarkViewHolder.e = (TextView) springWatermarkViewHolder.findViewById(R$id.watermark_item_view_text);
        bt7.a(null, springWatermarkViewHolder.itemView, new COUIPressFeedbackHelper(springWatermarkViewHolder.itemView, 0));
        return springWatermarkViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        SpringWatermarkViewHolder springWatermarkViewHolder;
        int i2;
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        ViewGroup.LayoutParams layoutParams = null;
        if (baseRecycleViewHolder instanceof SpringWatermarkViewHolder) {
            springWatermarkViewHolder = (SpringWatermarkViewHolder) baseRecycleViewHolder;
        } else {
            springWatermarkViewHolder = null;
        }
        if (springWatermarkViewHolder != null) {
            springWatermarkViewHolder.itemView.setId(sl62.getViewId());
            ImageView imageView = springWatermarkViewHolder.d;
            if (imageView != null) {
                imageView.setImageResource(sl62.getIconResId());
                imageView.setContentDescription(imageView.getContext().getString(sl62.getTextId()));
            }
            TextView textView = springWatermarkViewHolder.e;
            if (textView != null) {
                textView.setText(sl62.getTextId());
            }
            TextView textView2 = springWatermarkViewHolder.e;
            if (textView2 != null) {
                textView2.setTypeface((Typeface) this.p.getValue());
            }
            TextView textView3 = springWatermarkViewHolder.e;
            if (textView3 != null) {
                textView3.setTextColor(((Number) this.q.getValue()).intValue());
            }
            if (sl62.isSelected()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            springWatermarkViewHolder.setSelectedState(i2);
            if (sl62.isSelected()) {
                ImageView imageView2 = springWatermarkViewHolder.d;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            } else {
                ImageView imageView3 = springWatermarkViewHolder.d;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
            }
            TextView textView4 = springWatermarkViewHolder.e;
            boolean isSelected = sl62.isSelected();
            Context context = this.o;
            float dimension = context.getResources().getDimension(R$dimen.watermark_info_list_item_text_margin_start);
            float dimension2 = context.getResources().getDimension(R$dimen.picture3d_editor_privacy_watermark_item_margin_end);
            float dimension3 = context.getResources().getDimension(R$dimen.watermark_info_list_item_text_margin_start_offset);
            float dimension4 = context.getResources().getDimension(R$dimen.picture3d_editor_privacy_watermark_item_margin_end_offset);
            if (textView4 != null) {
                layoutParams = textView4.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (isSelected) {
                layoutParams2.setMarginStart((int) dimension);
                layoutParams2.setMarginEnd((int) dimension2);
            } else {
                layoutParams2.setMarginStart((int) dimension3);
                layoutParams2.setMarginEnd((int) dimension4);
            }
            textView4.setLayoutParams(layoutParams2);
        }
    }

    /* compiled from: SpringFestivalWatermarkStyleAdapter.kt */
    @SourceDebugExtension({"SMAP\nSpringFestivalWatermarkStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringFestivalWatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/SpringFestivalWatermarkStyleAdapter$SpringWatermarkSelectableAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,311:1\n54#2:312\n95#2,14:313\n32#2:327\n95#2,14:328\n*S KotlinDebug\n*F\n+ 1 SpringFestivalWatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/SpringFestivalWatermarkStyleAdapter$SpringWatermarkSelectableAnimation\n*L\n239#1:312\n239#1:313,14\n244#1:327\n244#1:328,14\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements mla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15059a;
        public h3a b;
        public int c;
        public Drawable d;
        public Drawable e;
        public Drawable f;
        public LayerDrawable g;

        public final Drawable b(int i) {
            if (i == 1) {
                if (this.f == null) {
                    this.f = this.d;
                }
                return this.f;
            } else if (i != 2) {
                return null;
            } else {
                if (this.g == null) {
                    this.g = new LayerDrawable(new Drawable[]{this.e});
                }
                return this.g;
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
                if (i3 == 0 || !this.f15059a) {
                    Drawable b = b(i);
                    if (!(b == null || (h3a = this.b) == null)) {
                        h3a.z(b);
                    }
                } else if (i != i3) {
                    int i4 = 255;
                    if (i3 != 1) {
                        i2 = 0;
                    } else {
                        i2 = 255;
                    }
                    if (i != 1) {
                        i4 = 0;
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
                    ofInt.addUpdateListener(new q4l(this, 0));
                    Intrinsics.checkNotNull(ofInt);
                    ofInt.addListener(new r4l(this));
                    ofInt.addListener(new s4l(this));
                    ofInt.start();
                }
                this.c = i;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void v(boolean z) {
            this.f15059a = z;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void y(int i, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
        }

        @Override // com.oplus.aiunit.vision.qz9
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        }
    }
}
