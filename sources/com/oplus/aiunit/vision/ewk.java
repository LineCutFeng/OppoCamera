package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: SlotFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ewk extends bob<uln> {
    public static final /* synthetic */ int k = 0;
    public AlbumViewData f;
    public boolean g;
    public Function1<? super View, Unit> i;
    public boolean h = true;
    public final c j = new c(this);

    /* compiled from: SlotFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $translationY;
        final /* synthetic */ ewk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ewk ewk, float f) {
            super(0);
            this.this$0 = ewk;
            this.$translationY = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onLayoutChange. ");
            ewk ewk = this.this$0;
            int i = ewk.k;
            sb.append(ewk.i());
            sb.append(", transitionY=");
            sb.append(this.$translationY);
            return sb.toString();
        }
    }

    /* compiled from: SlotFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $translationY;
        final /* synthetic */ ewk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ewk ewk, float f) {
            super(0);
            this.this$0 = ewk;
            this.$translationY = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setTranslationY. ");
            ewk ewk = this.this$0;
            int i = ewk.k;
            sb.append(ewk.i());
            sb.append(", transitionY=");
            sb.append(this.$translationY);
            return sb.toString();
        }
    }

    /* compiled from: SlotFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ewk f3875a;

        public c(ewk ewk) {
            this.f3875a = ewk;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f3875a.r();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewPropertyAnimator animate = view.animate();
            if (animate != null) {
                animate.setUpdateListener(null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ewk(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        q(context);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        int i2;
        int i3;
        Bundle specifiedCount;
        Bundle specifiedCount2;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        kg8.c("SlotFooter", 3, new dwk(i, uln));
        View view = baseListViewHolder.f15517a;
        View findViewById = view.findViewById(R$id.text);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        TextView textView = (TextView) findViewById;
        View findViewById2 = view.findViewById(R$id.recycle_desc);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) findViewById2;
        AlbumViewData albumViewData = this.f;
        boolean z = false;
        if (albumViewData == null || (specifiedCount2 = albumViewData.getSpecifiedCount()) == null) {
            i2 = 0;
        } else {
            i2 = specifiedCount2.getInt("key_image_count");
        }
        AlbumViewData albumViewData2 = this.f;
        if (albumViewData2 == null || (specifiedCount = albumViewData2.getSpecifiedCount()) == null) {
            i3 = 0;
        } else {
            i3 = specifiedCount.getInt("key_video_count");
        }
        int i4 = 8;
        if (!(i3 == 0 && i2 == 0) && this.h) {
            textView.setVisibility(0);
            String quantityString = view.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_image, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String quantityString2 = view.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_video, i3, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            if (i3 > 0) {
                if (i2 <= 0) {
                    quantityString = quantityString2;
                } else {
                    StringBuilder a2 = wdo.a(quantityString);
                    a2.append(view.getContext().getResources().getString(R$string.base_join_symbol));
                    a2.append(quantityString2);
                    quantityString = a2.toString();
                }
            }
            textView.setText(quantityString);
        } else {
            textView.setVisibility(8);
        }
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(this.j);
        }
        if (this.g && i2 + i3 != 0) {
            i4 = 0;
        }
        textView2.setVisibility(i4);
        String i5 = bq4.i("key_recycle_config_data", null);
        boolean areEqual = Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE);
        Context context = this.f4837a;
        if (areEqual) {
            textView2.setText(context.getResources().getString(R$string.base_export_recycle_hint));
            textView2.setGravity(GravityCompat.START);
            return;
        }
        if (e01.c().b1() && xxb.d(context)) {
            if (i5 == null || StringsKt.isBlank(i5)) {
                z = true;
            }
            if (!z) {
                textView2.setText(context.getResources().getString(R$string.base_recycle_hint_v3, i5));
                textView2.setGravity(GravityCompat.START);
                return;
            }
        }
        textView2.setText(context.getResources().getString(R$string.base_recycle_hint));
        textView2.setGravity(17);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void g(BaseViewHolder baseViewHolder) {
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.g(baseListViewHolder);
        i().removeOnAttachStateChangeListener(this.j);
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        q(context);
        return i();
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        i().setEnabled(false);
    }

    public final void q(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R$layout.base_slot_footer_layout, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        p(inflate);
        Function1<? super View, Unit> function1 = this.i;
        if (function1 != null) {
            function1.invoke(i());
        }
    }

    public final void r() {
        RecyclerView recyclerView;
        i().animate().setUpdateListener(new cwk(this, 0));
        ViewParent parent = i().getParent();
        if (parent instanceof RecyclerView) {
            recyclerView = (RecyclerView) parent;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            i().post(new vri(2, recyclerView, this));
        }
    }

    public final void s() {
        RecyclerView recyclerView;
        ViewParent parent = i().getParent();
        if (parent instanceof RecyclerView) {
            recyclerView = (RecyclerView) parent;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            float coerceAtLeast = RangesKt.coerceAtLeast(((float) (recyclerView.getScrollY() + ((recyclerView.getBottom() - recyclerView.getPaddingBottom()) - i().getBottom()))) - recyclerView.getTranslationY(), 0.0f);
            kg8.c("SlotFooter", 3, new b(this, coerceAtLeast));
            i().setTranslationY(coerceAtLeast);
        }
    }
}
