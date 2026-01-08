package com.oplus.gallery.photoeditor.editingvvm.portraitblur;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.la7;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sjh;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.cpu.CPUPerformanceManager;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/photoeditor/widget/RuleScrollerView$a;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPortraitBlurSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
/* loaded from: classes10.dex */
public final class PortraitBlurSection extends BaseEditingSection implements RuleScrollerView.a {
    public static final doj C = new doj(PortraitBlurSection.class);
    public RuleScrollerView q;
    public gmd<Unit> r;
    public TextView s;
    public boolean u;
    public boolean v;
    public AnimatorSet x;
    public gmd<Float> z;
    public int t = -1;
    public final ArrayList<Animator> w = new ArrayList<>();
    public final b y = new b(this);
    public final c A = new c(this);
    public final Lazy B = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PortraitBlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        /* compiled from: PortraitBlurSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.portraitblur.PortraitBlurSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0953a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isNormal;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0953a(boolean z) {
                super(0);
                this.$isNormal = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "applyEffectWhenTouchUp  " + this.$isNormal;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = ((CPUPerformanceManager.CPUPerformanceLevel) CPUPerformanceManager.c.getValue()) == CPUPerformanceManager.CPUPerformanceLevel.NORMAL;
            kg8.c("PortraitBlurSection", 3, new C0953a(z));
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PortraitBlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Integer, Float> {
        final /* synthetic */ PortraitBlurSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PortraitBlurSection portraitBlurSection) {
            super(1);
            this.this$0 = portraitBlurSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Float invoke(int i) {
            Float a2;
            gmd<Float> gmd = this.this$0.z;
            return Float.valueOf((gmd == null || (a2 = gmd.a(Integer.valueOf(i))) == null) ? 0.0f : a2.floatValue());
        }
    }

    /* compiled from: PortraitBlurSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Pair<? extends Integer, ? extends Float>, Unit> {
        final /* synthetic */ PortraitBlurSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PortraitBlurSection portraitBlurSection) {
            super(1);
            this.this$0 = portraitBlurSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends Float> pair) {
            invoke((Pair<Integer, Float>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Integer, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            PortraitBlurSection portraitBlurSection = this.this$0;
            if (!portraitBlurSection.v) {
                portraitBlurSection.v = true;
                ViewGroup viewGroup = portraitBlurSection.e;
                RuleScrollerView ruleScrollerView = null;
                portraitBlurSection.s = viewGroup != null ? (TextView) viewGroup.findViewById(R$id.icon_text) : null;
                ViewGroup viewGroup2 = portraitBlurSection.e;
                if (viewGroup2 != null) {
                    ruleScrollerView = (RuleScrollerView) viewGroup2.findViewById(R$id.scroller_view);
                }
                portraitBlurSection.q = ruleScrollerView;
                if (ruleScrollerView != null) {
                    ruleScrollerView.setStartValue(0);
                    ruleScrollerView.setEndValue(21);
                    ruleScrollerView.setOnSelectValueChangeListener(portraitBlurSection);
                }
                portraitBlurSection.x0(true);
            }
            PortraitBlurSection portraitBlurSection2 = this.this$0;
            int intValue = pair.getFirst().intValue();
            portraitBlurSection2.getClass();
            int i = 21 - intValue;
            float floatValue = pair.getSecond().floatValue();
            portraitBlurSection2.t = i;
            RuleScrollerView ruleScrollerView2 = portraitBlurSection2.q;
            if (ruleScrollerView2 != null) {
                ruleScrollerView2.post(new sjh(floatValue, i, portraitBlurSection2));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitBlurSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        gmd<Unit> gmd;
        if (z && this.t != i) {
            Context context = this.h;
            if (context != null) {
                VibratorUtils.e(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
            this.t = i;
            this.u = true;
            int i2 = 21 - i;
            y0(this.y.invoke((b) Integer.valueOf(i2)).floatValue());
            if (!((Boolean) this.B.getValue()).booleanValue() && (gmd = this.r) != null) {
                gmd.a(Integer.valueOf(i2));
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_portrait_blur_toolbar_landscape;
        }
        return R$layout.picture3d_editor_portrait_blur_toolbar;
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void S(int i) {
        int i2;
        if (!((Boolean) this.B.getValue()).booleanValue()) {
            return;
        }
        if (this.u || !((i2 = this.t) == -1 || i2 == i)) {
            int i3 = 21 - i;
            gmd<Unit> gmd = this.r;
            if (gmd != null) {
                gmd.a(Integer.valueOf(i3));
            }
            this.u = false;
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        int i3 = kw6.i(pd6.f8441a);
        if (i3 != this.p) {
            z = true;
        } else {
            z = false;
        }
        this.p = i3;
        if (z) {
            ViewGroup viewGroup = this.e;
            RuleScrollerView ruleScrollerView = this.q;
            AppUiResponder.b bVar = pd6.f8441a;
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (viewGroup != null) {
                boolean t = kw6.t(bVar);
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R$id.toolbar_layout);
                Intrinsics.checkNotNullParameter(bVar, "config");
                boolean t2 = kw6.t(bVar);
                if (viewGroup2 instanceof RelativeLayout) {
                    RelativeLayout relativeLayout = (RelativeLayout) viewGroup2;
                    if (t) {
                        i2 = 5;
                    } else {
                        i2 = 80;
                    }
                    relativeLayout.setGravity(i2);
                }
                if (ruleScrollerView != null) {
                    ruleScrollerView.setOrientation(t2 ? 1 : 0);
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        x0(false);
        vpa vpa = this.j;
        this.r = han.k(vpa, "PortraitBlurVM/ChangeBlurValue");
        this.z = han.k(vpa, "PortraitBlurVM/GetApertureByIndex");
        han.i(vpa, "PortraitBlurVM/SetDefaultValue", "PortraitBlurSection", this.A);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        gmd<Unit> gmd = this.r;
        vpa vpa = this.j;
        han.s(vpa, "PortraitBlurVM/ChangeBlurValue", gmd);
        han.s(vpa, "PortraitBlurVM/GetApertureByIndex", this.z);
        han.r(vpa, "PortraitBlurVM/SetDefaultValue", "PortraitBlurSection", this.A);
        RuleScrollerView ruleScrollerView = this.q;
        if (ruleScrollerView != null) {
            ruleScrollerView.setOnSelectValueChangeListener(null);
        }
        VibratorUtils.c();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.icon_text), Integer.valueOf(R$id.scroller_view), Integer.valueOf(R$id.icon_text_layout), Integer.valueOf(R$id.icon_text_icon), Integer.valueOf(R$id.text_strong), Integer.valueOf(R$id.text_weak)});
    }

    public final void x0(boolean z) {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            if (z) {
                AnimatorSet animatorSet = this.x;
                if (animatorSet != null) {
                    if (!animatorSet.isRunning()) {
                        animatorSet = null;
                    }
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                }
                ObjectAnimator a2 = nd6.a(viewGroup, true, 180, la7.f6680a, 180);
                ArrayList<Animator> arrayList = this.w;
                arrayList.add(a2);
                viewGroup.setVisibility(0);
                this.x = nd6.f(arrayList, null);
                return;
            }
            viewGroup.setVisibility(4);
        }
    }

    public final void y0(float f) {
        if (Float.compare(f, (float) 10) >= 0) {
            int i = (int) f;
            if (Float.compare(f - ((float) i), (float) 0) == 0) {
                TextView textView = this.s;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                    return;
                }
                return;
            }
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            textView2.setText(String.valueOf(f));
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void d() {
    }
}
