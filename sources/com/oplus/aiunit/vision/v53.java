package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseBannerViewData;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardCaseBannerViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nCardCaseBannerViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseBannerViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseBannerViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n260#2:255\n260#2:257\n1#3:256\n*S KotlinDebug\n*F\n+ 1 CardCaseBannerViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseBannerViewDataBinding\n*L\n70#1:255\n181#1:257\n*E\n"})
/* loaded from: classes8.dex */
public final class v53 extends eim {
    public static final PathInterpolator D = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public TextView A;
    public int B = -1;
    public int C;
    public final a u;
    public TextView v;
    public View w;
    public COUICardView x;
    public TextView y;
    public TextView z;

    /* compiled from: CardCaseBannerViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(int i);

        void b(int i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v53(Context context, ina ina, Function0<Integer> function0, Function0<Boolean> function02, Function0<Boolean> function03, a aVar) {
        super(context, ina, function0, function02, function03);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onGetTotalCount");
        Intrinsics.checkNotNullParameter(function02, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function03, "checkboxAnimEnableGet");
        this.u = aVar;
    }

    @Override // com.oplus.aiunit.vision.eim, com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        boolean z;
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        View view = baseListViewHolder.f15517a;
        view.setTag(albumViewData);
        if (albumViewData instanceof CardCaseBannerViewData) {
            CardCaseBannerViewData cardCaseBannerViewData = (CardCaseBannerViewData) albumViewData;
            boolean isBannerVisible = cardCaseBannerViewData.isBannerVisible();
            boolean z3 = true;
            TextView textView = null;
            if (isBannerVisible) {
                View view2 = this.w;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerParentLayout");
                    view2 = null;
                }
                view2.setVisibility(0);
                COUICardView cOUICardView = this.x;
                if (cOUICardView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                    cOUICardView = null;
                }
                cOUICardView.setVisibility(0);
            } else {
                COUICardView cOUICardView2 = this.x;
                if (cOUICardView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                    cOUICardView2 = null;
                }
                if (cOUICardView2.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ViewPropertyAnimator animate = cOUICardView2.animate();
                    animate.setDuration(250).alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setInterpolator(D).setListener(new w53(animate, cOUICardView2, this)).start();
                }
            }
            boolean z4 = !rmn.b(h());
            TextView textView2 = this.v;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerTitleTextView");
                textView2 = null;
            }
            textView2.setEnabled(z4);
            TextView textView3 = this.A;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTextView");
                textView3 = null;
            }
            textView3.setEnabled(z4);
            TextView textView4 = this.y;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ignoreTextView");
                textView4 = null;
            }
            textView4.setEnabled(z4);
            TextView textView5 = this.z;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createTextView");
                textView5 = null;
            }
            textView5.setEnabled(z4);
            COUICardView cOUICardView3 = this.x;
            if (cOUICardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                cOUICardView3 = null;
            }
            cOUICardView3.setEnabled(z4);
            TextView textView6 = this.y;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ignoreTextView");
                textView6 = null;
            }
            textView6.setClickable(z4);
            TextView textView7 = this.z;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createTextView");
                textView7 = null;
            }
            textView7.setClickable(z4);
            this.B = i;
            TextView textView8 = this.s;
            if (textView8 != null) {
                String title = cardCaseBannerViewData.getTitle();
                if (title == null || title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = view.getResources().getString(R$string.base_back_title_with_no_name);
                } else {
                    str = cardCaseBannerViewData.getTitle();
                }
                textView8.setText(str);
            }
            TextView textView9 = this.A;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTextView");
                textView9 = null;
            }
            boolean z5 = !Intrinsics.areEqual(textView9.getText(), cardCaseBannerViewData.getBannerDesc());
            TextView textView10 = this.A;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTextView");
            } else {
                textView = textView10;
            }
            textView.setText(cardCaseBannerViewData.getBannerDesc());
            view.post(new Runnable(view, z5) { // from class: com.oplus.aiunit.vision.u53
                public final /* synthetic */ View b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    v53 v53 = v53.this;
                    Intrinsics.checkNotNullParameter(v53, "this$0");
                    View view3 = this.b;
                    Intrinsics.checkNotNullParameter(view3, "$this_apply");
                    Resources resources = view3.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    COUICardView cOUICardView4 = v53.x;
                    TextView textView11 = null;
                    if (cOUICardView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                        cOUICardView4 = null;
                    }
                    TextView textView12 = v53.A;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descTextView");
                        textView12 = null;
                    }
                    TextView textView13 = v53.z;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("createTextView");
                        textView13 = null;
                    }
                    TextView textView14 = v53.y;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ignoreTextView");
                    } else {
                        textView11 = textView14;
                    }
                    if (this.c || cOUICardView4.getMeasuredWidth() != v53.C) {
                        int measuredWidth = cOUICardView4.getMeasuredWidth();
                        v53.C = measuredWidth;
                        int measuredWidth2 = textView12.getMeasuredWidth();
                        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.main_card_case_banner_text_margin_end) + textView11.getMeasuredWidth() + textView13.getMeasuredWidth();
                        int dimensionPixelOffset2 = (measuredWidth - resources.getDimensionPixelOffset(R$dimen.main_card_case_banner_item_padding_start)) - resources.getDimensionPixelOffset(R$dimen.main_card_case_banner_item_padding_end);
                        ViewGroup.LayoutParams layoutParams = textView13.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        if (measuredWidth2 + dimensionPixelOffset < dimensionPixelOffset2) {
                            layoutParams2.topMargin = 0;
                        } else {
                            layoutParams2.topMargin = resources.getDimensionPixelOffset(R$dimen.main_card_case_banner_desc_margin_top) + textView12.getMeasuredHeight() + resources.getDimensionPixelOffset(R$dimen.main_card_case_banner_btn_margin_top);
                        }
                        textView13.setLayoutParams(layoutParams2);
                    }
                }
            });
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i != this.r.invoke().intValue() - 1 || rmn.b(h()) || isBannerVisible) {
                z3 = false;
            }
            if (z3) {
                layoutParams.width = 0;
                layoutParams.height = 0;
                view.setVisibility(8);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -2;
                view.setVisibility(0);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.aiunit.vision.eim, com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.C = 0;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.main_card_case_banner_item, viewGroup, false);
        View findViewById = inflate.findViewById(R$id.rl_banner_container);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.w = findViewById;
        if (findViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerParentLayout");
            findViewById = null;
        }
        findViewById.setVisibility(8);
        this.s = (TextView) inflate.findViewById(R$id.album_set_title);
        View findViewById2 = inflate.findViewById(R$id.tv_banner_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.v = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R$id.rl_banner);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        COUICardView cOUICardView = (COUICardView) findViewById3;
        this.x = cOUICardView;
        if (cOUICardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            cOUICardView = null;
        }
        if (!ResourceUtils.e(inflate.getContext())) {
            i2 = inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_start);
        } else {
            i2 = inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_end);
        }
        int dimensionPixelSize = inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_top);
        if (!ResourceUtils.e(inflate.getContext())) {
            i3 = inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_end);
        } else {
            i3 = inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_start);
        }
        cOUICardView.setContentPadding(i2, dimensionPixelSize, i3, inflate.getResources().getDimensionPixelSize(R$dimen.main_card_case_banner_item_padding_bottom));
        COUICardView cOUICardView2 = this.x;
        if (cOUICardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            cOUICardView2 = null;
        }
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(cOUICardView2, 0);
        COUICardView cOUICardView3 = this.x;
        if (cOUICardView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            cOUICardView3 = null;
        }
        bt7.a(null, cOUICardView3, cOUIPressFeedbackHelper);
        View findViewById4 = inflate.findViewById(R$id.tv_banner_description);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.A = (TextView) findViewById4;
        TextView textView = (TextView) inflate.findViewById(R$id.tv_banner_negative);
        textView.setOnClickListener(new cp3(this, 1));
        Intrinsics.checkNotNull(textView);
        this.y = textView;
        TextView textView2 = (TextView) inflate.findViewById(R$id.tv_banner_positive);
        textView2.setOnClickListener(new dp3(this, 1));
        Intrinsics.checkNotNull(textView2);
        this.z = textView2;
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.eim, com.oplus.aiunit.vision.lm0
    /* renamed from: v */
    public final bob<AlbumViewData> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new v53(context, this.f, this.r, this.h, this.i, this.u);
    }
}
