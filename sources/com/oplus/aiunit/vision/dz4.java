package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.CropListAdapter;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleDescriptionView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.RuleNameView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionLineView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.CommonRuleLottieView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CropSelector.kt */
@SourceDebugExtension({"SMAP\nCropSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropSelector\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,555:1\n40#2:556\n56#2:557\n329#2,4:558\n329#2,4:562\n1#3:566\n*S KotlinDebug\n*F\n+ 1 CropSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropSelector\n*L\n177#1:556\n177#1:557\n187#1:558,4\n191#1:562,4\n*E\n"})
/* loaded from: classes10.dex */
public final class dz4 implements r9e {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f3481a;
    public EditorLinearListView b;
    public CropListAdapter c;
    public FrameLayout d;
    public RuleNameView e;
    public RuleDescriptionView f;
    public AiCompositionRule g;
    public AiCompositionLineView i;
    public CommonRuleLottieView j;
    public r9e k;
    public AiCompositionRatioView l;
    public final AnimatorSet h = new AnimatorSet();
    public final cz4 m = new cz4(this);
    public final b n = new b(this);

    /* compiled from: CropSelector.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3482a;

        static {
            int[] iArr = new int[AiCompositionRule.values().length];
            try {
                iArr[AiCompositionRule.CURVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCompositionRule.TRIANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCompositionRule.PATTERN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3482a = iArr;
        }
    }

    /* compiled from: CropSelector.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<RectF, Unit> {
        final /* synthetic */ dz4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(dz4 dz4) {
            super(1);
            this.this$0 = dz4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) {
            invoke(rectF);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "it");
            AiCompositionLineView aiCompositionLineView = this.this$0.i;
            if (aiCompositionLineView != null) {
                PorterDuffXfermode porterDuffXfermode = AiCompositionLineView.x;
                Intrinsics.checkNotNullParameter(rectF, "rect");
                RectF rectF2 = aiCompositionLineView.m;
                boolean z = !Intrinsics.areEqual(rectF2, rectF);
                aiCompositionLineView.s = 0.0f;
                aiCompositionLineView.r = 0.0f;
                if (z) {
                    rectF2.set(rectF);
                    aiCompositionLineView.postInvalidate();
                }
            }
            CommonRuleLottieView commonRuleLottieView = this.this$0.j;
            if (commonRuleLottieView != null) {
                int i = CommonRuleLottieView.B;
                commonRuleLottieView.f(0.0f, 0.0f, rectF);
            }
            AiCompositionRatioView aiCompositionRatioView = this.this$0.l;
            if (aiCompositionRatioView != null) {
                aiCompositionRatioView.d(rectF);
            }
        }
    }

    /* compiled from: CropSelector.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "select crop name: " + epc.e;
        }
    }

    /* compiled from: CropSelector.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rulesContainer is null";
        }
    }

    public dz4(ala<EditingFragment, EditingVM> ala) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.f3481a = ala;
    }

    @Override // com.oplus.aiunit.vision.r9e
    public final void a(int i) {
        kz4 kz4;
        Integer num;
        kz4 z;
        Integer num2;
        kz4 z2;
        AiCompositionRule aiCompositionRule;
        CropListAdapter cropListAdapter = this.c;
        if (!(cropListAdapter == null || (z2 = cropListAdapter.z()) == null || (aiCompositionRule = z2.h) == null)) {
            int i2 = a.f3482a[aiCompositionRule.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                c(false);
                CommonRuleLottieView commonRuleLottieView = this.j;
                if (commonRuleLottieView != null) {
                    commonRuleLottieView.e();
                }
            } else {
                CommonRuleLottieView commonRuleLottieView2 = this.j;
                if (commonRuleLottieView2 != null) {
                    commonRuleLottieView2.d();
                }
                e(true);
            }
        }
        AiCompositionRatioView aiCompositionRatioView = this.l;
        if (aiCompositionRatioView != null) {
            aiCompositionRatioView.setVisibility(0);
        }
        CropListAdapter cropListAdapter2 = this.c;
        if (!(cropListAdapter2 == null || (z = cropListAdapter2.z()) == null || (num2 = z.f6554a) == null)) {
            int intValue = num2.intValue();
            AiCompositionRatioView aiCompositionRatioView2 = this.l;
            if (aiCompositionRatioView2 != null) {
                aiCompositionRatioView2.setRatioText(intValue);
                aiCompositionRatioView2.c();
            }
        }
        i(false);
        r9e r9e = this.k;
        if (r9e != null) {
            r9e.a(i);
        }
        CropListAdapter cropListAdapter3 = this.c;
        String str = null;
        if (cropListAdapter3 != null) {
            kz4 = cropListAdapter3.z();
        } else {
            kz4 = null;
        }
        if (!(kz4 == null || (num = kz4.f6554a) == null)) {
            str = jyl.f(this.f3481a.e().getContext(), num.intValue());
        }
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        epc.e = str;
        kg8.c("CropSelector", 3, c.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.r9e
    public final void b(int i) {
        r9e r9e = this.k;
        if (r9e != null) {
            r9e.b(i);
        }
    }

    public final void c(boolean z) {
        kz4 z2;
        AiCompositionRule aiCompositionRule;
        AiCompositionLineView aiCompositionLineView;
        if (z) {
            AiCompositionLineView aiCompositionLineView2 = this.i;
            if (aiCompositionLineView2 != null) {
                aiCompositionLineView2.setVisibility(0);
            }
            CropListAdapter cropListAdapter = this.c;
            if (cropListAdapter != null && (z2 = cropListAdapter.z()) != null && (aiCompositionRule = z2.h) != null && (aiCompositionLineView = this.i) != null) {
                aiCompositionLineView.setRuleType(aiCompositionRule);
                AnimatorSet animatorSet = aiCompositionLineView.w;
                if (animatorSet.isRunning()) {
                    animatorSet.cancel();
                }
                ObjectAnimator objectAnimator = aiCompositionLineView.u;
                objectAnimator.setDuration(200L);
                objectAnimator.start();
                return;
            }
            return;
        }
        AiCompositionLineView aiCompositionLineView3 = this.i;
        if (aiCompositionLineView3 != null) {
            aiCompositionLineView3.setVisibility(8);
        }
    }

    public final boolean d(AppUiResponder.b bVar) {
        Context requireContext = this.f3481a.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean k = ogj.k(requireContext);
        boolean t = kw6.t(bVar);
        if (k || !t) {
            return false;
        }
        return true;
    }

    public final void e(boolean z) {
        kz4 z2;
        AiCompositionRule aiCompositionRule;
        AiCompositionLineView aiCompositionLineView;
        AiCompositionLineView aiCompositionLineView2 = this.i;
        if (aiCompositionLineView2 != null) {
            aiCompositionLineView2.setVisibility(0);
        }
        CropListAdapter cropListAdapter = this.c;
        if (cropListAdapter != null && (z2 = cropListAdapter.z()) != null && (aiCompositionRule = z2.h) != null && (aiCompositionLineView = this.i) != null) {
            aiCompositionLineView.setRuleType(aiCompositionRule);
            if (z) {
                AiCompositionLineView.f(aiCompositionLineView);
                return;
            }
            AnimatorSet animatorSet = aiCompositionLineView.w;
            if (animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            ObjectAnimator objectAnimator = aiCompositionLineView.t;
            objectAnimator.setDuration(200L);
            objectAnimator.start();
        }
    }

    public final void f() {
        Unit unit;
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.0f);
            frameLayout.animate().alpha(1.0f).setDuration(200).setInterpolator(new COUIEaseInterpolator()).withStartAction(new lzj(frameLayout, 8)).start();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.H("CropSelector", 3, d.INSTANCE);
        }
    }

    public final void g(boolean z) {
        han.l(this.f3481a.K(), "PreviewVM/PreviewClipRect", this.n);
        EditorLinearListView editorLinearListView = this.b;
        if (editorLinearListView != null) {
            editorLinearListView.setVisibility(0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(editorLinearListView, "alpha", 0.0f, 1.0f);
            ofFloat.setInterpolator(new COUIEaseInterpolator());
            ofFloat.setDuration(200L);
            AnimatorSet animatorSet = this.h;
            if (z) {
                float dimensionPixelSize = (float) editorLinearListView.getContext().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_list_anim_offset_y);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(editorLinearListView, "translationY", dimensionPixelSize, 0.0f);
                ofFloat2.setInterpolator(new COUIMoveEaseInterpolator());
                ofFloat2.setDuration(200L);
                editorLinearListView.setTranslationY(dimensionPixelSize);
                animatorSet.playTogether(ofFloat, ofFloat2);
            } else {
                animatorSet.play(ofFloat);
            }
            editorLinearListView.setAlpha(0.0f);
            animatorSet.start();
        }
    }

    public final void h(int i) {
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = i;
                frameLayout.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        EditorLinearListView editorLinearListView = this.b;
        if (editorLinearListView != null) {
            ViewGroup.LayoutParams layoutParams2 = editorLinearListView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.leftMargin = i;
                editorLinearListView.setLayoutParams(marginLayoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public final void i(boolean z) {
        Context context;
        FrameLayout frameLayout;
        Pair pair;
        Pair pair2;
        kz4 z2;
        FrameLayout frameLayout2 = this.d;
        AiCompositionRule aiCompositionRule = null;
        if (frameLayout2 != null) {
            context = frameLayout2.getContext();
        } else {
            context = null;
        }
        if (context != null) {
            CropListAdapter cropListAdapter = this.c;
            if (!(cropListAdapter == null || (z2 = cropListAdapter.z()) == null)) {
                aiCompositionRule = z2.h;
            }
            int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_ai_composition_rules, context);
            int[] b3 = ResourceUtils.b(R$array.picture3d_editor_array_ai_composition_rules_des, context);
            if (aiCompositionRule != null) {
                Intrinsics.checkNotNull(b3);
                if (ArraysKt.getOrNull(b3, aiCompositionRule.getValue()) != null) {
                    Intrinsics.checkNotNull(b2);
                    if (ArraysKt.getOrNull(b2, aiCompositionRule.getValue()) != null) {
                        if (this.g != aiCompositionRule || z) {
                            this.g = aiCompositionRule;
                            RuleNameView ruleNameView = this.e;
                            if (ruleNameView != null) {
                                int i = b2[aiCompositionRule.getValue()];
                                AnimatorSet animatorSet = ruleNameView.b;
                                if (animatorSet != null) {
                                    animatorSet.end();
                                }
                                boolean z3 = ruleNameView.f14712a;
                                TextView textView = ruleNameView.c;
                                TextView textView2 = ruleNameView.d;
                                if (z3) {
                                    pair2 = TuplesKt.to(textView, textView2);
                                } else {
                                    pair2 = TuplesKt.to(textView2, textView);
                                }
                                TextView textView3 = (TextView) pair2.component1();
                                TextView textView4 = (TextView) pair2.component2();
                                ruleNameView.f14712a = !ruleNameView.f14712a;
                                if (z) {
                                    textView3.setText(i);
                                } else {
                                    textView3.setText(i);
                                    textView3.setAlpha(0.0f);
                                    textView4.setAlpha(1.0f);
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView4, "alpha", 1.0f, 0.0f);
                                    ofFloat.setInterpolator(new COUIInEaseInterpolator());
                                    ofFloat.setDuration(200L);
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, "alpha", 0.0f, 1.0f);
                                    ofFloat2.setInterpolator(new COUIInEaseInterpolator());
                                    ofFloat2.setDuration(200L);
                                    ofFloat2.setStartDelay(150);
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSet2.playTogether(ofFloat, ofFloat2);
                                    animatorSet2.addListener(new n7j(ruleNameView));
                                    animatorSet2.start();
                                    ruleNameView.b = animatorSet2;
                                }
                            }
                            int[] b4 = ResourceUtils.b(b3[aiCompositionRule.getValue()], context);
                            RuleDescriptionView ruleDescriptionView = this.f;
                            if (ruleDescriptionView != null) {
                                Intrinsics.checkNotNull(b4);
                                Intrinsics.checkNotNullParameter(b4, "ruleDescriptions");
                                AnimatorSet animatorSet3 = ruleDescriptionView.b;
                                if (animatorSet3 != null) {
                                    animatorSet3.end();
                                }
                                boolean z4 = ruleDescriptionView.f14711a;
                                LinearLayout linearLayout = ruleDescriptionView.g;
                                LinearLayout linearLayout2 = ruleDescriptionView.c;
                                if (z4) {
                                    pair = TuplesKt.to(linearLayout2, linearLayout);
                                } else {
                                    pair = TuplesKt.to(linearLayout, linearLayout2);
                                }
                                LinearLayout linearLayout3 = (LinearLayout) pair.component1();
                                LinearLayout linearLayout4 = (LinearLayout) pair.component2();
                                ruleDescriptionView.f14711a = !ruleDescriptionView.f14711a;
                                TextView textView5 = ruleDescriptionView.f;
                                TextView textView6 = ruleDescriptionView.e;
                                TextView textView7 = ruleDescriptionView.d;
                                if (z) {
                                    textView7.setText(b4[0]);
                                    textView6.setText(b4[1]);
                                    textView5.setText(b4[2]);
                                } else {
                                    if (Intrinsics.areEqual(linearLayout3, linearLayout2)) {
                                        textView7.setText(b4[0]);
                                        textView6.setText(b4[1]);
                                        textView5.setText(b4[2]);
                                    } else {
                                        ruleDescriptionView.h.setText(b4[0]);
                                        ruleDescriptionView.i.setText(b4[1]);
                                        ruleDescriptionView.j.setText(b4[2]);
                                    }
                                    linearLayout3.setAlpha(0.0f);
                                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(linearLayout4, "alpha", 1.0f, 0.0f);
                                    ofFloat3.setInterpolator(new COUIInEaseInterpolator());
                                    ofFloat3.setDuration(200L);
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(linearLayout3, "alpha", 0.0f, 1.0f);
                                    ofFloat4.setInterpolator(new COUIInEaseInterpolator());
                                    ofFloat4.setDuration(200L);
                                    ofFloat4.setStartDelay(150);
                                    AnimatorSet animatorSet4 = new AnimatorSet();
                                    animatorSet4.playTogether(ofFloat3, ofFloat4);
                                    animatorSet4.addListener(new m7j(ruleDescriptionView));
                                    animatorSet4.start();
                                    ruleDescriptionView.b = animatorSet4;
                                }
                            }
                        }
                        if (!z && (frameLayout = this.d) != null) {
                            frameLayout.setVisibility(0);
                            return;
                        }
                        return;
                    }
                }
            }
            FrameLayout frameLayout3 = this.d;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
        }
    }

    public final void j(ViewGroup viewGroup, AppUiResponder.b bVar) {
        int i;
        if (this.c != null) {
            this.i = (AiCompositionLineView) viewGroup.findViewById(R$id.line_view);
            this.l = (AiCompositionRatioView) viewGroup.findViewById(R$id.ratio_view);
            int i2 = 0;
            if (!bq4.e("is_product_light", false, 6)) {
                this.j = (CommonRuleLottieView) viewGroup.findViewById(R$id.composition_common_rule_lottie_view);
            }
            FrameLayout frameLayout = this.d;
            int i3 = 8;
            if (frameLayout != null) {
                i = frameLayout.getVisibility();
            } else {
                i = 8;
            }
            FrameLayout frameLayout2 = (FrameLayout) viewGroup.findViewById(R$id.ai_composition_rules_container);
            frameLayout2.setVisibility(i);
            this.d = frameLayout2;
            this.e = (RuleNameView) viewGroup.findViewById(R$id.ai_composition_rules);
            RuleDescriptionView ruleDescriptionView = (RuleDescriptionView) viewGroup.findViewById(R$id.ai_composition_rules_description_container);
            this.f = ruleDescriptionView;
            if (ruleDescriptionView != null) {
                float f = (float) 2;
                int intValue = (int) (((((float) bVar.f14055a.f14056a.intValue()) - (ruleDescriptionView.getContext().getResources().getDimension(R$dimen.photo_editor_ai_composition_rules_des_dot_size) * f)) - (ruleDescriptionView.getContext().getResources().getDimension(R$dimen.photo_editor_ai_composition_rules_view_margin_horizontal) * f)) / ((float) 3));
                ruleDescriptionView.d.setMaxWidth(intValue);
                ruleDescriptionView.e.setMaxWidth(intValue);
                ruleDescriptionView.f.setMaxWidth(intValue);
                ruleDescriptionView.h.setMaxWidth(intValue);
                ruleDescriptionView.i.setMaxWidth(intValue);
                ruleDescriptionView.j.setMaxWidth(intValue);
            }
            ala<EditingFragment, EditingVM> ala = this.f3481a;
            Context requireContext = ala.Y().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            boolean k = ogj.k(requireContext);
            boolean t = kw6.t(bVar);
            FrameLayout frameLayout3 = this.d;
            if (frameLayout3 != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (k) {
                    layoutParams2.topMargin = frameLayout3.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_rules_view_margin_top_largescreen);
                } else if (!t) {
                    layoutParams2.topMargin = frameLayout3.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_rules_view_margin_top);
                } else {
                    layoutParams2.topMargin = frameLayout3.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_rules_view_margin_top_landscape);
                }
                frameLayout3.setLayoutParams(layoutParams2);
            }
            i(true);
            EditorLinearListView editorLinearListView = this.b;
            if (editorLinearListView != null) {
                i3 = editorLinearListView.getVisibility();
            }
            EditorLinearListView editorLinearListView2 = (EditorLinearListView) viewGroup.findViewById(R$id.composition_crop_list);
            editorLinearListView2.setVisibility(i3);
            editorLinearListView2.setAdapter(this.c);
            CropListAdapter cropListAdapter = this.c;
            if (cropListAdapter != null) {
                boolean d2 = d(ala.Y().k());
                if (cropListAdapter.b != d2) {
                    cropListAdapter.notifyDataSetChanged();
                }
                cropListAdapter.b = d2;
            }
            CropListAdapter cropListAdapter2 = this.c;
            if (cropListAdapter2 != null) {
                i2 = cropListAdapter2.c;
            }
            editorLinearListView2.scrollToPosition(i2);
            editorLinearListView2.post(new lgo(3, this, bVar));
            this.b = editorLinearListView2;
            editorLinearListView2.addOnLayoutChangeListener(new gz4(this));
            View findViewById = ala.e().findViewById(R$id.left_safe_area);
            if (findViewById != null) {
                h(findViewById.getRight());
                findViewById.addOnLayoutChangeListener(this.m);
            }
        }
    }
}
