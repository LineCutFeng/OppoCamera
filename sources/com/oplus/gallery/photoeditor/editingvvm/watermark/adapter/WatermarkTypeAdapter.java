package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.hsd;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.o8d;
import com.oplus.aiunit.vision.omk;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkTypeAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/sl6;", com.baidu.mapauto.auth.net.a.b, "b", "WatermarkTypeViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkTypeAdapter extends BaseRecyclerAdapter<sl6> {

    /* compiled from: WatermarkTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nWatermarkTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,403:1\n262#2,2:404\n*S KotlinDebug\n*F\n+ 1 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeViewHolder\n*L\n195#1:404,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static class WatermarkTypeViewHolder extends EditorAnimViewHolder {
        public boolean d = true;
        public COUIHintRedDot e;
        public COUIButton f;
        public Drawable g;
        public int h;
        public int i;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public WatermarkTypeViewHolder(View view, b bVar) {
            super(view, bVar, 4);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(bVar, "selectableAnimation");
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
        public final void z(Object obj) {
            a aVar;
            COUIButton cOUIButton;
            Intrinsics.checkNotNullParameter(obj, "value");
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                StringBuilder sb = new StringBuilder("it.type:");
                int i = aVar.f15062a;
                d3c.a(sb, i, "WatermarkTypeAdapter", null);
                Object obj2 = aVar.b;
                if (i == 1) {
                    COUIButton cOUIButton2 = this.f;
                    if (cOUIButton2 != null) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.res.ColorStateList");
                        cOUIButton2.setTextColor((ColorStateList) obj2);
                    }
                } else if (i == 2 && (cOUIButton = this.f) != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    cOUIButton.setDrawableColor(((Integer) obj2).intValue());
                }
            }
        }
    }

    /* compiled from: WatermarkTypeAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f15062a;
        public final Object b;

        public a(int i, Object obj) {
            Intrinsics.checkNotNullParameter(obj, "value");
            this.f15062a = i;
            this.b = obj;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f15062a == (aVar = (a) obj).f15062a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f15062a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ColorData(type=");
            sb.append(this.f15062a);
            sb.append(", value=");
            return hsd.a(sb, this.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkTypeAdapter(Context context, List<sl6> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        b bVar = new b();
        int i2 = R$color.picture3d_editor_chip_checked_text_color;
        Context context = this.d;
        int color = context.getColor(i2);
        int color2 = context.getColor(R$color.picture3d_editor_chip_checked_bg_color);
        context.getDrawable(R$drawable.picture3d_editor_spring_watermark_item_select_bg);
        int i3 = R$drawable.picture3d_editor_spring_watermark_item_tag;
        context.getDrawable(i3);
        bVar.c = color;
        bVar.d = color2;
        int color3 = context.getColor(R$color.picture3d_editor_chip_unchecked_text_color);
        int i4 = R$color.picture3d_editor_chip_unchecked_bg_color;
        int color4 = context.getColor(i4);
        bVar.e = color3;
        bVar.f = color4;
        int i5 = R$color.picture3d_editor_chip_disabled_text_color;
        bVar.g = context.getColor(i5);
        WatermarkTypeViewHolder watermarkTypeViewHolder = new WatermarkTypeViewHolder(view, bVar);
        watermarkTypeViewHolder.v(true);
        watermarkTypeViewHolder.i(watermarkTypeViewHolder);
        watermarkTypeViewHolder.g = context.getDrawable(i3);
        watermarkTypeViewHolder.h = context.getColor(i5);
        watermarkTypeViewHolder.i = context.getColor(i4);
        COUIButton cOUIButton = watermarkTypeViewHolder.f;
        if (cOUIButton != null) {
            cOUIButton.setDisabledColor(context.getColor(i4));
        }
        return watermarkTypeViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_watermark_type_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        if (i != F()) {
            super.I(i, i2, view);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int i2 = R$layout.picture3d_editor_watermark_type_item_layout;
        if (i2 != 0) {
            view = this.e.inflate(i2, viewGroup, false);
        } else {
            view = null;
        }
        BaseRecycleViewHolder C = C(i, view);
        Intrinsics.checkNotNull(C, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter.WatermarkTypeViewHolder");
        WatermarkTypeViewHolder watermarkTypeViewHolder = (WatermarkTypeViewHolder) C;
        watermarkTypeViewHolder.e = (COUIHintRedDot) view.findViewById(R$id.watermark_red_dot);
        COUIButton cOUIButton = (COUIButton) view.findViewById(R$id.watermark_chip);
        watermarkTypeViewHolder.f = cOUIButton;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new omk(1, this, watermarkTypeViewHolder));
        }
        return watermarkTypeViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void L(int i) {
        if (i != F()) {
            super.L(i);
        }
    }

    public final void R(int i) {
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
        int i2;
        COUIButton cOUIButton;
        COUIButton cOUIButton2;
        Drawable drawable;
        Drawable drawable2;
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        WatermarkTypeViewHolder watermarkTypeViewHolder = (WatermarkTypeViewHolder) baseRecycleViewHolder;
        COUIButton cOUIButton3 = watermarkTypeViewHolder.f;
        if (cOUIButton3 != null) {
            cOUIButton3.setId(sl62.getViewId());
            cOUIButton3.setText(sl62.getTextId());
        }
        if (!(baseRecycleViewHolder instanceof WatermarkTypeViewHolder)) {
            watermarkTypeViewHolder = null;
        }
        if (watermarkTypeViewHolder != null) {
            if (sl62.isSelected()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            watermarkTypeViewHolder.setSelectedState(i2);
            boolean isEnable = sl62.isEnable();
            if (watermarkTypeViewHolder.d != isEnable) {
                COUIButton cOUIButton4 = watermarkTypeViewHolder.f;
                if (cOUIButton4 != null) {
                    cOUIButton4.setEnabled(isEnable);
                }
                watermarkTypeViewHolder.d = isEnable;
            }
            if (sl62.isCornerTipsShow()) {
                COUIHintRedDot cOUIHintRedDot = watermarkTypeViewHolder.e;
                if (cOUIHintRedDot != null) {
                    cOUIHintRedDot.setVisibility(0);
                }
            } else {
                boolean isButtonBoxIconShow = sl62.isButtonBoxIconShow();
                nl.f("show:", isButtonBoxIconShow, "WatermarkTypeAdapter", null);
                View view = watermarkTypeViewHolder.itemView;
                if (view instanceof COUIButton) {
                    cOUIButton2 = (COUIButton) view;
                } else {
                    cOUIButton2 = null;
                }
                if (cOUIButton2 != null) {
                    if (isButtonBoxIconShow) {
                        drawable = watermarkTypeViewHolder.g;
                    } else {
                        drawable = null;
                    }
                    if (isButtonBoxIconShow) {
                        drawable2 = watermarkTypeViewHolder.g;
                    } else {
                        drawable2 = null;
                    }
                    cOUIButton2.setCompoundDrawablesRelative(drawable, null, drawable2, null);
                }
            }
            if (!sl62.isSelectable() && (cOUIButton = watermarkTypeViewHolder.f) != null) {
                cOUIButton.setTextColor(watermarkTypeViewHolder.h);
                cOUIButton.setDrawableColor(watermarkTypeViewHolder.i);
            }
        }
    }

    /* compiled from: WatermarkTypeAdapter.kt */
    @SourceDebugExtension({"SMAP\nWatermarkTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeSelectableAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,403:1\n54#2:404\n95#2,14:405\n32#2:419\n95#2,14:420\n*S KotlinDebug\n*F\n+ 1 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeSelectableAnimation\n*L\n335#1:404\n335#1:405,14\n338#1:419\n338#1:420,14\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b implements mla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15063a;
        public h3a b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public final int[][] h;
        public int i;

        public b() {
            int[] iArr;
            int[][] iArr2 = new int[2];
            for (int i = 0; i < 2; i++) {
                if (i == 0) {
                    iArr = new int[]{-16842910};
                } else {
                    iArr = new int[0];
                }
                iArr2[i] = iArr;
            }
            this.h = iArr2;
        }

        public static void b(int i, int i2, Function1 function1, Function0 function0) {
            ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
            ofObject.setInterpolator(new COUIEaseInterpolator());
            ofObject.setDuration(200L);
            ofObject.addUpdateListener(new o8d(function1, 1));
            Intrinsics.checkNotNull(ofObject);
            ofObject.addListener(new a(function0));
            ofObject.addListener(new C0962b(function0));
            ofObject.start();
        }

        public final int d(int i) {
            if (i == 1) {
                return this.d;
            }
            if (i != 2) {
                return 0;
            }
            return this.f;
        }

        public final int g(int i) {
            if (i == 1) {
                return this.c;
            }
            if (i == 2) {
                return this.e;
            }
            if (i != 3) {
                return 0;
            }
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void i(EditorAnimViewHolder editorAnimViewHolder) {
            this.b = editorAnimViewHolder;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final boolean isSelected() {
            if (this.i == 1) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void setSelectedState(int i) {
            h3a h3a = this.b;
            if (h3a != null) {
                int i2 = this.i;
                if (i2 == 0 || !this.f15063a) {
                    ColorStateList colorStateList = new ColorStateList(this.h, new int[]{this.g, g(i)});
                    int d = d(i);
                    h3a h3a2 = this.b;
                    if (h3a2 != null) {
                        h3a2.z(new a(1, colorStateList));
                        h3a2.z(new a(2, Integer.valueOf(d)));
                    }
                } else if (i != i2) {
                    b(g(i2), g(i), new a(h3a, this), new b(h3a, this, i));
                    b(d(i2), d(i), new c(h3a), new d(h3a, this, i));
                }
                this.i = i;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void v(boolean z) {
            this.f15063a = z;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void y(int i, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
        }

        /* compiled from: Animator.kt */
        @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeSelectableAnimation\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n336#4,2:140\n97#5:142\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a implements Animator.AnimatorListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function0 f15064a;

            public a(Function0 function0) {
                this.f15064a = function0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.f15064a.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        /* compiled from: Animator.kt */
        @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 WatermarkTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/adapter/WatermarkTypeAdapter$WatermarkTypeSelectableAnimation\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n339#3,2:139\n98#4:141\n97#5:142\n*E\n"})
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0962b implements Animator.AnimatorListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function0 f15065a;

            public C0962b(Function0 function0) {
                this.f15065a = function0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f15065a.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        @Override // com.oplus.aiunit.vision.qz9
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        }
    }
}
