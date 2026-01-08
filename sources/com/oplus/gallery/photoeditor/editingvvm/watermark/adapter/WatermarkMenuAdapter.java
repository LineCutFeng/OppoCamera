package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bnn;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkMenuAdapter extends BaseRecyclerAdapter<sl6> {
    public static final PathInterpolator p = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public boolean o;

    /* compiled from: WatermarkMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f15060a;
        public final /* synthetic */ ImageView b;

        public a(ImageView imageView, boolean z) {
            this.f15060a = z;
            this.b = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f;
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            boolean z = this.f15060a;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ImageView imageView = this.b;
            imageView.setAlpha(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            if (this.f15060a) {
                this.b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkMenuAdapter(Context context, List<sl6> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    public static ValueAnimator R(ImageView imageView, boolean z) {
        float f;
        long j;
        float[] fArr = new float[2];
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        }
        fArr[1] = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            j = 280;
        } else {
            j = 150;
        }
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(p);
        ofFloat.addListener(new a(imageView, z));
        ofFloat.addUpdateListener(new bnn(imageView, 1));
        return ofFloat;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_watermark_item_layout;
    }

    public final void S(int i, boolean z) {
        sl6 sl6;
        if (BaseRecyclerAdapter.H(i, this.c) && (sl6 = (sl6) this.c.get(i)) != null) {
            sl6.setSelected(z);
            Q(i);
        }
    }

    public final void T(int i, View view) {
        if (BaseRecyclerAdapter.H(i, this.c)) {
            this.o = true;
            sl6 sl6 = (sl6) this.c.get(i);
            if (sl6 != null) {
                sl6.setSelected(true ^ sl6.isSelected());
                Q(i);
                if (sl6.isSelected()) {
                    BaseRecyclerAdapter.a<T> aVar = this.f;
                    if (aVar != 0) {
                        aVar.J(view, i, sl6);
                        return;
                    }
                    return;
                }
                BaseRecyclerAdapter.a<T> aVar2 = this.f;
                if (aVar2 != 0) {
                    aVar2.H(view, i, sl6);
                }
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        View findViewById = baseRecycleViewHolder.itemView.findViewById(R$id.watermark_item_view_image);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) findViewById;
        imageView.setImageResource(sl62.getIconResId());
        View findViewById2 = baseRecycleViewHolder.itemView.findViewById(R$id.watermark_item_view_text);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        SuitableSizeTextView suitableSizeTextView = (SuitableSizeTextView) findViewById2;
        suitableSizeTextView.setSingleLine();
        suitableSizeTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        suitableSizeTextView.setMarqueeRepeatLimit(-1);
        suitableSizeTextView.setSelected(true);
        suitableSizeTextView.setText(sl62.getTextId());
        View findViewById3 = baseRecycleViewHolder.itemView.findViewById(R$id.watermark_item_view_select_bg);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        ImageView imageView2 = (ImageView) findViewById3;
        if (!this.o) {
            if (!sl62.isEnable() || !sl62.isSelected()) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
            }
        } else if (!sl62.isEnable() || !sl62.isSelected()) {
            R(imageView2, false).start();
        } else {
            R(imageView2, true).start();
        }
        if (sl62.isEnable()) {
            imageView.setAlpha(1.0f);
            suitableSizeTextView.setAlpha(1.0f);
        } else {
            imageView.setAlpha(0.3f);
            suitableSizeTextView.setAlpha(0.3f);
        }
        baseRecycleViewHolder.itemView.setId(sl62.getViewId());
    }
}
