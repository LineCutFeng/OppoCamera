package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.albumsetpage.R$color;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetGroupAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class l1f extends lm0 {
    public final Function0<Pair<Integer, Integer>> r;
    public View s;
    public final Pair<Integer, Integer> t = new Pair<>(-1, -2);
    public final Drawable u;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l1f(Context context, boolean z, ina ina, Function0<Boolean> function0, Function0<Boolean> function02, Function0<Pair<Integer, Integer>> function03) {
        super(context, z, ina, function0, function02, 0, 32);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
        this.r = function03;
        this.u = ina != null ? ggl.d(new ggl(ina.getStyle(StyleType.TYPE_THUMB_STYLE)), ResourcesCompat.getDrawable(context.getResources(), R$drawable.albumsetpage_person_pet_group_default_cover, context.getTheme()), null, 6) : null;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final Drawable A() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        Integer num;
        Integer num2;
        int i2;
        Pair<Integer, Integer> invoke;
        Pair<Integer, Integer> invoke2;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.e(baseListViewHolder, i, albumViewData);
        View view = baseListViewHolder.f15517a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Pair<Integer, Integer> pair = this.t;
        Function0<Pair<Integer, Integer>> function0 = this.r;
        if (function0 == null || (invoke2 = function0.invoke()) == null) {
            num = pair.getFirst();
        } else {
            num = invoke2.getFirst();
        }
        layoutParams.width = num.intValue();
        if (function0 == null || (invoke = function0.invoke()) == null) {
            num2 = pair.getSecond();
        } else {
            num2 = invoke.getSecond();
        }
        layoutParams.height = num2.intValue();
        view.setLayoutParams(layoutParams);
        TextView textView = this.m;
        if (textView != null) {
            if (a65.h(albumViewData)) {
                i2 = R$color.albumsetpage_person_pet_group_title_selected_text_color;
            } else {
                i2 = com.oplus.sauaar.R$color.coui_color_label_primary_dark;
            }
            textView.setTextColor(COUIContextUtil.getColor(this.f4837a, i2));
        }
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new l1f(context, this.g, this.f, this.h, this.i, this.r);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    @SuppressLint({"UseCompatLoadingForDrawables", "ClickableViewAccessibility"})
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.albumsetpage_person_pet_group_album_set_item, viewGroup, false);
        this.l = (SlotView) inflate.findViewById(R$id.album_set_cover);
        this.m = (TextView) inflate.findViewById(R$id.album_set_name);
        this.s = inflate.findViewById(R$id.text_bg);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(inflate, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.graphics.drawable.Drawable, com.oplus.aiunit.vision.uln] */
    @Override // com.oplus.aiunit.vision.ch0
    public final Drawable q(Drawable drawable, AlbumViewData albumViewData) {
        boolean z;
        AlbumViewData albumViewData2 = albumViewData;
        Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
        if (drawable == null) {
            View view = this.s;
            if (view != null) {
                view.setBackground(null);
            }
            TextView textView = this.m;
            if (textView != null) {
                textView.setText("");
            }
        } else {
            View view2 = this.s;
            if (view2 != null) {
                view2.setBackgroundResource(R$drawable.albumsetpage_person_pet_group_name_bg);
            }
            TextView textView2 = this.m;
            if (textView2 != null) {
                String title = albumViewData2.getTitle();
                if (title == null || title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    title = x();
                }
                textView2.setText(title);
            }
        }
        Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
        return drawable;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final bob v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new l1f(context, this.g, this.f, this.h, this.i, this.r);
    }
}
