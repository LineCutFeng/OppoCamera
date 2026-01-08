package com.oplus.gallery.photoeditor.editingvvm.transition;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.Window;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.ea6;
import com.oplus.aiunit.vision.gvm;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.hvm;
import com.oplus.aiunit.vision.ik6;
import com.oplus.aiunit.vision.ivm;
import com.oplus.aiunit.vision.jvm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kvm;
import com.oplus.aiunit.vision.lvm;
import com.oplus.aiunit.vision.mvm;
import com.oplus.aiunit.vision.nvm;
import com.oplus.aiunit.vision.nya;
import com.oplus.aiunit.vision.ot9;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.tpe;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.voa;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransitionSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transition/TransitionSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTransitionSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionSection\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,322:1\n28#2:323\n1#3:324\n1855#4,2:325\n1855#4,2:330\n1855#4,2:332\n1855#4,2:334\n344#5,3:327\n*S KotlinDebug\n*F\n+ 1 TransitionSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionSection\n*L\n111#1:323\n181#1:325,2\n278#1:330,2\n238#1:332,2\n290#1:334,2\n229#1:327,3\n*E\n"})
/* loaded from: classes10.dex */
public final class TransitionSection extends BaseEditingSection {
    public static final doj y = new doj(TransitionSection.class);
    public ik6 q;
    public boolean r;
    public boolean s;
    public final Lazy t = LazyKt.lazy(b.INSTANCE);
    public final Lazy u = LazyKt.lazy(d.INSTANCE);
    public final Lazy v = LazyKt.lazy(c.INSTANCE);
    public final e w = new e(this);
    public final Map<String, voa> x = MapsKt.mutableMapOf(TuplesKt.to("image", new nya()));

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15048a;

        static {
            int[] iArr = new int[TransitionTrigger.values().length];
            try {
                iArr[TransitionTrigger.ENTER_TRANSITION_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransitionTrigger.EXIT_TRANSITION_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15048a = iArr;
        }
    }

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("local_hdr_switch_read", false, false));
        }
    }

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_local_hdr_only", false, 6));
        }
    }

    /* compiled from: TransitionSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<TransitionTrigger, Unit> {
        final /* synthetic */ TransitionSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TransitionSection transitionSection) {
            super(1);
            this.this$0 = transitionSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TransitionTrigger transitionTrigger) {
            invoke(transitionTrigger);
            return Unit.INSTANCE;
        }

        public final void invoke(TransitionTrigger transitionTrigger) {
            Drawable b;
            Intrinsics.checkNotNullParameter(transitionTrigger, "it");
            TransitionSection transitionSection = this.this$0;
            doj doj = TransitionSection.y;
            transitionSection.getClass();
            nya nya = null;
            ot9 ot9 = null;
            kg8.e("TransitionSection", "[onTransitionTypeChanged] transitionType=" + transitionTrigger, null);
            int i = a.f15048a[transitionTrigger.ordinal()];
            Map<String, voa> map = transitionSection.x;
            vpa vpa = transitionSection.j;
            if (i == 1) {
                ea6 ea6 = (ea6) han.b(vpa, "TransitionVM/EnterAnimationParams");
                if (ea6 == null) {
                    kg8.o("TransitionSection", "enterAnimationParams is null, return", null);
                    return;
                }
                hm5 hm5 = (hm5) han.b(vpa, "PreviewVM/DisplayRectWrapper");
                if (hm5 == null) {
                    kg8.o("TransitionSection", "[beginEnterTransition] displayRectWrapper is null", null);
                    return;
                }
                Rect rect = new Rect();
                hm5.f5135a.roundOut(rect);
                transitionSection.q = new ik6(rect);
                if (ea6.a().f10366a.c.length >= 2) {
                    Integer[] numArr = ea6.a().f10366a.c;
                    int intValue = numArr[0].intValue();
                    int intValue2 = numArr[1].intValue();
                    ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                    voa voa = map.get("image");
                    if (voa instanceof nya) {
                        nya = (nya) voa;
                    }
                    ik6 ik6 = transitionSection.q;
                    if (ik6 != null) {
                        ik6.b = new hvm(argbEvaluator, intValue, intValue2, nya, transitionSection);
                    }
                    kvm kvm = new kvm(transitionSection);
                    if (((Boolean) transitionSection.v.getValue()).booleanValue()) {
                        han.m(vpa, "Pipeline/MainTexture", true, kvm);
                    } else {
                        han.m(vpa, "PreviewVM/PreviewRenderState", true, kvm);
                    }
                    ik6 ik62 = transitionSection.q;
                    if (ik62 != null) {
                        ik62.a(ea6.d().f11109a, new ivm(transitionSection), new jvm(transitionSection, nya));
                    }
                }
            } else if (i != 2) {
                kg8.K("TransitionSection", "onTransitionTriggerChanged transitionType = " + transitionTrigger, null);
            } else {
                ea6 ea62 = (ea6) han.b(vpa, "TransitionVM/ExitAnimationParams");
                if (ea62 == null) {
                    kg8.o("TransitionSection", "exitAnimationParams is null, return", null);
                    return;
                }
                voa voa2 = map.get(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
                ot9 ot92 = voa2 instanceof ot9 ? (ot9) voa2 : null;
                if (ot92 != null) {
                    rba c = ea62.c();
                    ot92.e(c instanceof up9 ? (up9) c : null);
                }
                if (ea62.a().f10366a.c.length >= 2 && (b = ea62.b()) != null) {
                    Integer[] numArr2 = ea62.a().f10366a.c;
                    int intValue3 = numArr2[0].intValue();
                    int intValue4 = numArr2[1].intValue();
                    ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
                    voa voa3 = map.get("image");
                    nya nya2 = voa3 instanceof nya ? (nya) voa3 : null;
                    ik6 ik63 = transitionSection.q;
                    if (ik63 != null) {
                        ik63.b = new gvm(argbEvaluator2, intValue3, intValue4, nya2, transitionSection);
                    }
                    if (nya2 != null) {
                        nya2.e(b);
                    }
                    voa voa4 = map.get(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
                    if (voa4 instanceof ot9) {
                        ot9 = (ot9) voa4;
                    }
                    if (ot9 != null) {
                        ot9.f();
                    }
                    ik6 ik64 = transitionSection.q;
                    if (ik64 != null) {
                        ik64.a(ea62.d().f11109a, new lvm(transitionSection, nya2), new mvm(transitionSection));
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(TransitionSection transitionSection) {
        transitionSection.getClass();
        han.e(transitionSection.j, "TransitionVM/TransitionStateChanged", TransitionState.ENTER_END);
        for (voa voa : transitionSection.x.values()) {
            voa.setVisibility(8);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final void N(tpe.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "func");
        han.l(this.j, "TransitionVM/TransitionState", new nvm(cVar));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section
    public final void d0() {
        super.d0();
        AppUiResponder.b k = this.c.Y().k();
        han.e(this.j, "TransitionVM/CollectExitAnimationParams", new Size(k.f14055a.f14056a.intValue(), k.b.f14056a.intValue()));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.pv0
    public final boolean m() {
        boolean z;
        ik6 ik6 = this.q;
        if (ik6 == null) {
            return false;
        }
        ValueAnimator valueAnimator = ik6.c.d;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        boolean z;
        BitmapDrawable bitmapDrawable;
        nya nya;
        ot9 ot9;
        ClipBoundTransitionView c2;
        Window h2;
        super.onCreate();
        han.l(p0(), "TransitionVM/TransitionTrigger", this.w);
        Rect rect = (Rect) han.b(p0(), "TransitionVM/VisibleRect");
        rba rba = (rba) han.b(p0(), "InputArgumentsVM/HdrDrawable");
        boolean z2 = true;
        if (((Boolean) this.u.getValue()).booleanValue() || !h01.c()) {
            z = false;
        } else {
            z = true;
        }
        Bitmap bitmap = (Bitmap) han.b(p0(), "InputArgumentsVM/Thumbnail");
        nya nya2 = null;
        if (bitmap != null) {
            Resources resources = h0().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            bitmapDrawable = new BitmapDrawable(resources, bitmap);
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable == null || rect == null) {
            kg8.K("TransitionSection", "bitmap or contentVisibleRect is null,return. contentVisibleRect = " + rect, null);
            return;
        }
        if (!z || !bitmap.hasGainmap()) {
            z2 = false;
        }
        Lazy lazy = this.t;
        Map<String, voa> map = this.x;
        if (rba != null && !z2 && ((Boolean) lazy.getValue()).booleanValue()) {
            map.put(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR, new ot9());
        }
        voa voa = map.get("image");
        if (voa instanceof nya) {
            nya = (nya) voa;
        } else {
            nya = null;
        }
        if (nya != null) {
            if (z2 && ((Boolean) lazy.getValue()).booleanValue() && (h2 = o0().Y().h2()) != null) {
                Context context = o0().e().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                nya.b(context, h2);
            }
            nya.d(o0().e());
            nya.e(bitmapDrawable);
            nya.a(rect);
        }
        voa voa2 = map.get(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
        if (voa2 instanceof ot9) {
            ot9 = (ot9) voa2;
        } else {
            ot9 = null;
        }
        if (ot9 != null) {
            voa voa3 = map.get("image");
            if (voa3 instanceof nya) {
                nya2 = (nya) voa3;
            }
            if (!(nya2 == null || (c2 = nya2.c()) == null)) {
                ot9.d(c2);
            }
            Intrinsics.checkNotNull(rba, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.drawable.HdrImageDrawable");
            ot9.e((up9) rba);
            ot9.a(rect);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.j.h("TransitionVM/TransitionTrigger", this.w);
        for (voa voa : this.x.values()) {
            voa.release();
        }
    }
}
