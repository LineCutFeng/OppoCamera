package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.g4i;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.h4i;
import com.oplus.aiunit.vision.i4i;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyWatermarkStyleAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/PrivacyWatermarkStyleAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/sl6;", com.baidu.mapauto.auth.net.a.b, "PrivacyWatermarkViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PrivacyWatermarkStyleAdapter extends BaseRecyclerAdapter<sl6> {
    public Function0<Boolean> o = b.INSTANCE;

    /* compiled from: PrivacyWatermarkStyleAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/PrivacyWatermarkStyleAdapter$PrivacyWatermarkViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static class PrivacyWatermarkViewHolder extends EditorAnimViewHolder {
        public ImageView d;
        public TextView e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PrivacyWatermarkViewHolder(View view, a aVar) {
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

    /* compiled from: PrivacyWatermarkStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyWatermarkStyleAdapter(Context context, List<sl6> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final boolean A(int i) {
        if (this.o.invoke().booleanValue() || super.A(i)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        a aVar = new a();
        int i2 = R$drawable.picture3d_editor_privacy_watermark_item_select_bg_shape;
        Context context = this.d;
        aVar.d = context.getDrawable(i2);
        aVar.e = context.getDrawable(R$drawable.picture3d_editor_watermark_item_bg_shape);
        EditorAnimViewHolder privacyWatermarkViewHolder = new PrivacyWatermarkViewHolder(view, aVar);
        privacyWatermarkViewHolder.v(true);
        privacyWatermarkViewHolder.i(privacyWatermarkViewHolder);
        return privacyWatermarkViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_privacy_watermark_item_layout;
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
    public final PrivacyWatermarkViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNull(K, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter.PrivacyWatermarkViewHolder");
        PrivacyWatermarkViewHolder privacyWatermarkViewHolder = (PrivacyWatermarkViewHolder) K;
        privacyWatermarkViewHolder.d = (ImageView) privacyWatermarkViewHolder.findViewById(R$id.watermark_item_view_image);
        privacyWatermarkViewHolder.e = (TextView) privacyWatermarkViewHolder.findViewById(R$id.watermark_item_view_text);
        bt7.a(null, privacyWatermarkViewHolder.itemView, new COUIPressFeedbackHelper(privacyWatermarkViewHolder.itemView, 0));
        return privacyWatermarkViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        PrivacyWatermarkViewHolder privacyWatermarkViewHolder;
        int i2;
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        if (baseRecycleViewHolder instanceof PrivacyWatermarkViewHolder) {
            privacyWatermarkViewHolder = (PrivacyWatermarkViewHolder) baseRecycleViewHolder;
        } else {
            privacyWatermarkViewHolder = null;
        }
        if (privacyWatermarkViewHolder != null) {
            privacyWatermarkViewHolder.itemView.setId(sl62.getViewId());
            ImageView imageView = privacyWatermarkViewHolder.d;
            if (imageView != null) {
                imageView.setImageResource(sl62.getIconResId());
                imageView.setContentDescription(imageView.getContext().getString(sl62.getTextId()));
            }
            TextView textView = privacyWatermarkViewHolder.e;
            if (textView != null) {
                textView.setText(sl62.getTextId());
            }
            if (sl62.isSelected()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            privacyWatermarkViewHolder.setSelectedState(i2);
        }
    }

    /* compiled from: PrivacyWatermarkStyleAdapter.kt */
    @SourceDebugExtension({"SMAP\nPrivacyWatermarkStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/PrivacyWatermarkStyleAdapter$PrivacyWatermarkSelectableAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,272:1\n54#2:273\n95#2,14:274\n32#2:288\n95#2,14:289\n*S KotlinDebug\n*F\n+ 1 PrivacyWatermarkStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/PrivacyWatermarkStyleAdapter$PrivacyWatermarkSelectableAnimation\n*L\n201#1:273\n201#1:274,14\n206#1:288\n206#1:289,14\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements mla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15058a;
        public h3a b;
        public int c;
        public Drawable d;
        public Drawable e;
        public LayerDrawable f;
        public LayerDrawable g;

        public final Drawable b(int i) {
            if (i == 1) {
                if (this.f == null) {
                    this.f = new LayerDrawable(new Drawable[]{this.e, this.d});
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
                if (i3 == 0 || !this.f15058a) {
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
                    ofInt.addUpdateListener(new g4i(this, 0));
                    Intrinsics.checkNotNull(ofInt);
                    ofInt.addListener(new h4i(this));
                    ofInt.addListener(new i4i(this));
                    ofInt.start();
                }
                this.c = i;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void v(boolean z) {
            this.f15058a = z;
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
