package com.oplus.gallery.photo_page.ui.section.photofunctional;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.Button;
import androidx.annotation.IdRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.progressbar.COUILottieLoadingView;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.auf;
import com.oplus.aiunit.vision.buf;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.ia5;
import com.oplus.aiunit.vision.iuf;
import com.oplus.aiunit.vision.j60;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj8;
import com.oplus.aiunit.vision.luf;
import com.oplus.aiunit.vision.mtf;
import com.oplus.aiunit.vision.muf;
import com.oplus.aiunit.vision.ntf;
import com.oplus.aiunit.vision.nuf;
import com.oplus.aiunit.vision.ouf;
import com.oplus.aiunit.vision.puf;
import com.oplus.aiunit.vision.qa1;
import com.oplus.aiunit.vision.rtf;
import com.oplus.aiunit.vision.stf;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.ttf;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.utf;
import com.oplus.aiunit.vision.vtf;
import com.oplus.aiunit.vision.wtf;
import com.oplus.aiunit.vision.xtf;
import com.oplus.aiunit.vision.zda;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.ztf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: PhotoFunctionalSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoFunctionalSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,578:1\n162#2,8:579\n68#2,4:587\n40#2:591\n56#2:592\n75#2:593\n262#2,2:594\n260#2:596\n260#2:627\n43#3:597\n95#3,14:598\n32#3:612\n95#3,14:613\n43#3:628\n95#3,14:629\n*S KotlinDebug\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection\n*L\n256#1:579,8\n258#1:587,4\n258#1:591\n258#1:592\n258#1:593\n451#1:594,2\n456#1:596\n497#1:627\n470#1:597\n470#1:598,14\n471#1:612\n471#1:613,14\n523#1:628\n523#1:629,14\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoFunctionalSection extends AbstractPhotoSection {
    public static final COUIMoveEaseInterpolator p = new COUIMoveEaseInterpolator();
    public static final COUIMoveEaseInterpolator q = new COUIMoveEaseInterpolator();
    public View f;
    public COUILottieLoadingView g;
    public ntf.c h;
    public ObjectAnimator i;
    public ObjectAnimator j;
    public Button k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy d = LazyKt.lazy(wtf.INSTANCE);
    public final ztf e = new ztf(this);
    public final Lazy n = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            PhotoFunctionalSection photoFunctionalSection = PhotoFunctionalSection.this;
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0015: RETURN  
                  (wrap: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1 : 0x0012: CONSTRUCTOR  (r0v1 com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x000e: IGET  (r1v5 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x000a: INVOKE  (r1v4 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0004: INVOKE  (r1v2 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = (r1v1 'photoFunctionalSection' com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection) type: VIRTUAL call: com.oplus.gallery.foundation.arch.sectionpage.AbsSection.D():java.lang.Object)
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes9.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                	... 15 more
                */
            /*
                this = this;
                com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection r1 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.this
                com.coui.appcompat.animation.COUIMoveEaseInterpolator r0 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.p
                java.lang.Object r1 = r1.D()
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r1
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r1 = r1.f
                com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$diffedFocusQualityFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy o = LazyKt.lazy(new vtf(this));

    /* compiled from: PhotoFunctionalSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CENTER = new a("CENTER", 0);
        public static final a END = new a("END", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{CENTER, END};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14429a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14429a = iArr;
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptNavBar] layoutParams is not MarginLayoutParams";
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptNavBar] margin is not changed";
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $marginEnd;
        final /* synthetic */ int $marginStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2) {
            super(0);
            this.$marginStart = i;
            this.$marginEnd = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptNavBar] margin has changed, new marginStart=" + this.$marginStart + ", new marginEnd=" + this.$marginEnd;
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ rtf $direction;
        final /* synthetic */ int $viewId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(rtf rtf, int i) {
            super(0);
            this.$direction = rtf;
            this.$viewId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerFunctionalManager] direction =" + this.$direction + ", viewId=" + this.$viewId;
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ rtf $direction;
        final /* synthetic */ View $this_registerFunctionalManager;
        final /* synthetic */ int $viewId;
        final /* synthetic */ PhotoFunctionalSection this$0;

        /* compiled from: PhotoFunctionalSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rtf $direction;
            final /* synthetic */ int $viewId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rtf rtf, int i) {
                super(0);
                this.$direction = rtf;
                this.$viewId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[registerFunctionalManager] can't find ViewGroup for " + this.$direction + " and " + this.$viewId;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(View view, PhotoFunctionalSection photoFunctionalSection, rtf rtf, int i) {
            super(1);
            this.$this_registerFunctionalManager = view;
            this.this$0 = photoFunctionalSection;
            this.$direction = rtf;
            this.$viewId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Unit unit;
            Intrinsics.checkNotNullParameter(view, "it");
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                PhotoFunctionalSection photoFunctionalSection = this.this$0;
                rtf rtf = this.$direction;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
                Map<rtf, mtf> e0 = photoFunctionalSection.e0();
                String obj = rtf.toString();
                Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
                e0.put(rtf, new ia5(viewGroup, obj));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("PhotoFunctionalSection", null, new a(this.$direction, this.$viewId), 2);
            }
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class h implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14430a;

        public h(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14430a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14430a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14430a;
        }

        public final int hashCode() {
            return this.f14430a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14430a.invoke(obj);
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateRecycleBtnPosition] ivRecycleBtn not in ConstraintLayout? check code!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoFunctionalSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.l = LazyKt.lazy(new ouf(aoj));
        this.m = LazyKt.lazy(new utf(aoj));
    }

    public static final void a0(PhotoFunctionalSection photoFunctionalSection) {
        boolean z;
        PhotoItemViewData f2 = e7j.f(photoFunctionalSection.D().H());
        boolean z2 = true;
        int i2 = 0;
        if (f2 == null || !f2.n()) {
            z = false;
        } else {
            z = true;
        }
        boolean h0 = photoFunctionalSection.h0();
        cla<PageArch, PageViewModel> cla = photoFunctionalSection.f13946a;
        if (h0) {
            i2 = q.c(((PhotoViewModel) cla.B0()).S());
        } else {
            if (z) {
                PhotoInputArgumentsViewModel.c value = ((PhotoViewModel) cla.B0()).J().n.getValue();
                if (value == null || !value.b) {
                    z2 = false;
                }
                if (z2) {
                    i2 = ((Number) photoFunctionalSection.l.getValue()).intValue();
                }
            }
            if (z) {
                i2 = ((Number) photoFunctionalSection.m.getValue()).intValue();
            }
        }
        View view = photoFunctionalSection.f;
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2);
            if (!photoFunctionalSection.h0()) {
                if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new puf(view, i2, photoFunctionalSection));
                } else {
                    photoFunctionalSection.e.invoke((ztf) new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2));
                }
            }
            sum.a("[updateContainerPadding], bottomPadding=", i2, "PhotoFunctionalSection", null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b0(com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection r9) {
        /*
        // Method dump skipped, instructions count: 228
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.b0(com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z) {
        kg8.e("PhotoFunctionalSection", "[onBackPressed] btnRecycle not init or super.onBackPressed false", null);
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!g0()) {
            View findViewById = view.findViewById(R$id.pager_container);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            ((PhotoFragment) this.f13946a.w1()).getLayoutInflater().inflate(R$layout.concisephoto_section_menu, (ViewGroup) findViewById);
            Button button = (Button) view.findViewById(R$id.iv_section_menu_concise_recycle);
            this.k = button;
            if (button != null) {
                button.setOnClickListener(new j60(this, 2));
            }
        } else {
            this.f = view.findViewById(R$id.ll_functional_area);
            i0(view, rtf.c.f9619a, R$id.vs_functional_start);
            i0(view, rtf.a.f9617a, R$id.vs_functional_center);
            i0(view, rtf.b.f9618a, R$id.vs_functional_end);
            c0();
        }
        if (!g0()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(D()), Dispatchers.getMain().getImmediate(), null, new buf(this, null), 2, null);
            j H = D().H();
            Intrinsics.checkNotNullParameter(H, "<this>");
            u38.a((Flow) H.r().c.getValue(), this, new euf(this));
            D().S().A.observe(this, new h(new fuf(this)));
            return;
        }
        u38.a((Flow) this.n.getValue(), this, new iuf(this, view));
        u38.a((Flow) this.o.getValue(), this, new luf(this));
        D().S().X.observe(this, new h(new muf(this)));
        D().S().b0.observe(this, new h(new nuf(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        e0().clear();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        c0();
    }

    public final void c0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int i3;
        View view = this.f;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams == null) {
                kg8.c("PhotoFunctionalSection", 3, c.INSTANCE);
                return;
            }
            boolean g2 = zln.g(view);
            cla<PageArch, PageViewModel> cla = this.f13946a;
            if (g2) {
                i3 = ((zda) cla.w1()).k1(true);
                i2 = ((zda) cla.w1()).O0(true);
            } else {
                i3 = ((zda) cla.w1()).O0(true);
                i2 = ((zda) cla.w1()).k1(true);
            }
            if (!zln.r(view, i3, 0, i2, 0, 10)) {
                kg8.c("PhotoFunctionalSection", 3, d.INSTANCE);
            } else {
                kg8.c("PhotoFunctionalSection", 3, new e(i3, i2));
            }
        }
    }

    public final void d0(ntf ntf) {
        Unit unit;
        rtf.b bVar = rtf.b.f9618a;
        Intrinsics.checkNotNullParameter(bVar, MasterWatermarkJsonReader.BitmapChild.DIRECTION);
        Intrinsics.checkNotNullParameter(ntf, "content");
        kg8.i("PhotoFunctionalSection", new stf(bVar, ntf), 2);
        mtf mtf = e0().get(bVar);
        if (mtf != null) {
            mtf.a(ntf);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("PhotoFunctionalSection", null, new ttf(bVar), 2);
        }
        D().T().q("functional", false);
    }

    public final Map<rtf, mtf> e0() {
        return (Map) this.d.getValue();
    }

    public final boolean f0(ntf.c cVar) {
        boolean z;
        rtf.b bVar = rtf.b.f9618a;
        Intrinsics.checkNotNullParameter(bVar, MasterWatermarkJsonReader.BitmapChild.DIRECTION);
        Intrinsics.checkNotNullParameter(cVar, "content");
        mtf mtf = e0().get(bVar);
        if (mtf == null || !mtf.b(cVar)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        kg8.i("PhotoFunctionalSection", new xtf(bVar, cVar), 2);
        return false;
    }

    public final boolean g0() {
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            return value.w;
        }
        return true;
    }

    public final boolean h0() {
        PhotoInputArgumentsViewModel.c value = ((PhotoViewModel) this.f13946a.B0()).J().n.getValue();
        if (value == null || !value.v) {
            return false;
        }
        return true;
    }

    public final void i0(View view, rtf rtf, @IdRes int i2) {
        ViewGroup viewGroup;
        kg8.i("PhotoFunctionalSection", new f(rtf, i2), 2);
        View findViewById = view.findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) findViewById;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.f13946a.w1();
        g gVar = new g(view, this, rtf, i2);
        Intrinsics.checkNotNullParameter(viewStub, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(gVar, "onInflatedCallback");
        Context context = viewStub.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        kj8 kj8 = new kj8(context);
        int layoutResource = viewStub.getLayoutResource();
        ViewParent parent = viewStub.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        kj8.a(layoutResource, viewGroup, false, new qa1(viewStub, lifecycleOwner, gVar));
    }

    public final void j0(ntf ntf) {
        Unit unit;
        rtf.b bVar = rtf.b.f9618a;
        Intrinsics.checkNotNullParameter(bVar, MasterWatermarkJsonReader.BitmapChild.DIRECTION);
        Intrinsics.checkNotNullParameter(ntf, "content");
        mtf mtf = e0().get(bVar);
        if (mtf != null) {
            mtf.d(ntf);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("PhotoFunctionalSection", null, new auf(bVar, ntf), 2);
        }
        D().T().q("functional", true);
    }

    public final void k0(a aVar) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i2;
        Button button = this.k;
        if (button != null) {
            layoutParams = button.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 == null) {
            kg8.P("PhotoFunctionalSection", null, i.INSTANCE, 2);
            return;
        }
        int i3 = b.f14429a[aVar.ordinal()];
        if (i3 == 1) {
            i2 = -1;
        } else if (i3 == 2) {
            i2 = 0;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        layoutParams2.startToStart = i2;
        Button button2 = this.k;
        if (button2 != null) {
            button2.setLayoutParams(layoutParams2);
        }
    }
}
