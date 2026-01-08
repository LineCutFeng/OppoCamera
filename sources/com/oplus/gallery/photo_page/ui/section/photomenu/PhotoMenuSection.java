package com.oplus.gallery.photo_page.ui.section.photomenu;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.oplus.aiunit.vision.adg;
import com.oplus.aiunit.vision.axf;
import com.oplus.aiunit.vision.cdg;
import com.oplus.aiunit.vision.ddg;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.edg;
import com.oplus.aiunit.vision.fdg;
import com.oplus.aiunit.vision.gdg;
import com.oplus.aiunit.vision.hdg;
import com.oplus.aiunit.vision.idg;
import com.oplus.aiunit.vision.j3g;
import com.oplus.aiunit.vision.j9g;
import com.oplus.aiunit.vision.jdg;
import com.oplus.aiunit.vision.k9g;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kia;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ldg;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.m1h;
import com.oplus.aiunit.vision.mdg;
import com.oplus.aiunit.vision.ndg;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.odg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pdg;
import com.oplus.aiunit.vision.qdg;
import com.oplus.aiunit.vision.qim;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.rdg;
import com.oplus.aiunit.vision.sdg;
import com.oplus.aiunit.vision.tdg;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.udg;
import com.oplus.aiunit.vision.vdg;
import com.oplus.aiunit.vision.wcg;
import com.oplus.aiunit.vision.x4a;
import com.oplus.aiunit.vision.xcg;
import com.oplus.aiunit.vision.y6f;
import com.oplus.aiunit.vision.ycg;
import com.oplus.aiunit.vision.zwf;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "b", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nPhotoMenuSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuSection.kt\ncom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 8 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 9 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 10 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,1080:1\n127#2:1081\n127#2:1102\n50#3:1082\n29#3:1083\n81#4:1084\n46#5,3:1085\n46#5,3:1088\n46#5,3:1092\n46#5,3:1095\n45#5,4:1098\n46#5,3:1103\n1#6:1091\n53#7:1106\n55#7:1110\n50#8:1107\n55#8:1109\n107#9:1108\n17#10,6:1111\n*S KotlinDebug\n*F\n+ 1 PhotoMenuSection.kt\ncom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuSection\n*L\n163#1:1081\n607#1:1102\n385#1:1082\n385#1:1083\n385#1:1084\n439#1:1085,3\n449#1:1088,3\n477#1:1092,3\n499#1:1095,3\n598#1:1098,4\n609#1:1103,3\n772#1:1106\n772#1:1110\n772#1:1107\n772#1:1109\n772#1:1108\n834#1:1111,6\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoMenuSection extends AbstractPhotoSection {
    public final k9g d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public String i;
    public Pair<Float, Float> l;
    public int n;
    public View o;
    public Function0<Unit> p;
    public Pair<? extends RectF, Boolean> r;
    public Pair<? extends RectF, Boolean> s;
    public final int t;
    public boolean u;
    public AiLightingGuideDialogBuilder v;
    public final ycg j = new ycg(this);
    public final a k = new a(0);
    public final adg m = new adg(this);
    public final a q = new a(this);

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Integer f14433a;
        public boolean b;
        public int c;
        public Size d;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14433a, aVar.f14433a) && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            Integer num = this.f14433a;
            int i2 = 0;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            int a2 = l65.a(this.c, rd5.a(this.b, i * 31, 31), 31);
            Size size = this.d;
            if (size != null) {
                i2 = size.hashCode();
            }
            return a2 + i2;
        }

        public final String toString() {
            return "RotationDependData(rotation=" + this.f14433a + ", isRotating=" + this.b + ", callCount=" + this.c + ", sizeOnRotate=" + this.d + ')';
        }

        public a(int i) {
            this.f14433a = null;
            this.b = false;
            this.c = 0;
            this.d = null;
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14434a;
        public final boolean b;

        public b() {
            this(false, false);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14434a == (bVar = (b) obj).f14434a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f14434a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransparentThemeCondition(isAllowed=");
            sb.append(this.f14434a);
            sb.append(", forceUse=");
            return lg2.c(sb, this.b, ')');
        }

        public b(boolean z, boolean z2) {
            this.f14434a = z;
            this.b = z2;
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoMenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoMenuSection photoMenuSection) {
            super(0);
            this.this$0 = photoMenuSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calcFocusAabbAndZoom] uses prePose: " + this.this$0.s;
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoMenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoMenuSection photoMenuSection) {
            super(0);
            this.this$0 = photoMenuSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.i0().d(true);
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14435a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14435a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14435a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14435a;
        }

        public final int hashCode() {
            return this.f14435a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14435a.invoke(obj);
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $bottomHalfImmersive;
        final /* synthetic */ twc $bottomMenuTheme;
        final /* synthetic */ Boolean $isBottomAboveMenu;
        final /* synthetic */ Boolean $isTopBelowMenu;
        final /* synthetic */ String $reason;
        final /* synthetic */ boolean $topHalfImmersive;
        final /* synthetic */ twc $topMenuTheme;
        final /* synthetic */ b $transparentThemeCondition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, twc twc, twc twc2, boolean z, boolean z2, b bVar, Boolean bool, Boolean bool2) {
            super(0);
            this.$reason = str;
            this.$topMenuTheme = twc;
            this.$bottomMenuTheme = twc2;
            this.$topHalfImmersive = z;
            this.$bottomHalfImmersive = z2;
            this.$transparentThemeCondition = bVar;
            this.$isTopBelowMenu = bool;
            this.$isBottomAboveMenu = bool2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMenuTheme] reason: " + this.$reason + ", topMenuTheme: " + this.$topMenuTheme + ", bottomMenuTheme: " + this.$bottomMenuTheme + " (topHalfImmersive: " + this.$topHalfImmersive + ", bottomHalfImmersive: " + this.$bottomHalfImmersive + ", transparentThemeCondition: " + this.$transparentThemeCondition + ", isTopBelowMenu: " + this.$isTopBelowMenu + ", isBottomAboveMenu: " + this.$isBottomAboveMenu + ')';
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ twc $bottomMenuTheme;
        final /* synthetic */ boolean $shouldInvalidate;
        final /* synthetic */ PhotoMenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PhotoMenuSection photoMenuSection, twc twc, boolean z) {
            super(0);
            this.this$0 = photoMenuSection;
            this.$bottomMenuTheme = twc;
            this.$shouldInvalidate = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            y6f g0 = this.this$0.g0();
            twc twc = this.$bottomMenuTheme;
            boolean z2 = this.$shouldInvalidate;
            g0.getClass();
            Intrinsics.checkNotNullParameter(twc, "theme");
            if (Intrinsics.areEqual(g0.r, twc)) {
                z = false;
            } else {
                g0.r = twc;
                if (z2) {
                    g0.b.invalidateMenu();
                }
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMenuSection(PhotoFragment photoFragment, axf axf, zwf zwf, k9g k9g) {
        super(photoFragment);
        int i;
        Intrinsics.checkNotNullParameter(photoFragment, "sectionPage");
        Intrinsics.checkNotNullParameter(axf, "photoTopMenu");
        Intrinsics.checkNotNullParameter(zwf, "photoBottomMenu");
        Intrinsics.checkNotNullParameter(k9g, "photoMenuExecutor");
        this.d = k9g;
        this.e = LazyKt.lazy(new tdg(photoFragment, this));
        this.f = LazyKt.lazy(new udg(photoFragment, axf, this));
        this.g = LazyKt.lazy(new wcg(photoFragment, zwf, this));
        this.h = LazyKt.lazy(new xcg(photoFragment));
        Float valueOf = Float.valueOf(-1.0f);
        this.l = new Pair<>(valueOf, valueOf);
        Context B = B();
        if (B != null) {
            i = ViewConfiguration.get(B).getScaledTouchSlop();
        } else {
            i = 1;
        }
        this.t = i;
    }

    public static final boolean a0(PhotoMenuSection photoMenuSection) {
        boolean z;
        if (!((Boolean) photoMenuSection.D().L().H.getValue()).booleanValue() || photoMenuSection.D().L().O) {
            return false;
        }
        PhotoPageManagementViewModel.PageTransitionState value = photoMenuSection.D().S().C.getValue();
        if (value == null || !value.isPresented()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return true;
        }
        return false;
    }

    public static final void c0(PhotoMenuSection photoMenuSection, String str) {
        String str2;
        photoMenuSection.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        String str3 = null;
        photoMenuSection.q0("invalidate", false, null);
        if (photoMenuSection.k0()) {
            photoMenuSection.j0().n(false);
        }
        if (photoMenuSection.f0()) {
            photoMenuSection.g0().b.invalidateMenu();
        }
        kg8.i("PhotoMenuSection", new vdg(System.currentTimeMillis() - currentTimeMillis, str), 2);
        PhotoItemViewData f2 = e7j.f(photoMenuSection.D().H());
        if (f2 != null) {
            str2 = f2.c;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, photoMenuSection.i)) {
            photoMenuSection.i0().b();
        }
        if (f2 != null) {
            str3 = f2.c;
        }
        photoMenuSection.i = str3;
        photoMenuSection.i0().d(true);
    }

    public static final twc r0(b bVar, PhotoMenuSection photoMenuSection, boolean z, Boolean bool) {
        boolean z2;
        if (bVar == null || !bVar.f14434a || (!Intrinsics.areEqual(bool, Boolean.TRUE) && !bVar.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            return twc.n;
        }
        if (!z2) {
            Lazy lazy = nj1.f7615a;
            return photoMenuSection.D().S().f.b.getValue().c;
        } else if (Intrinsics.areEqual(photoMenuSection.D().S().f.b.getValue(), klg.i)) {
            return twc.p;
        } else {
            return twc.o;
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        q0("screen_mode", false, null);
        if (f0()) {
            y6f g0 = g0();
            g0.getClass();
            Intrinsics.checkNotNullParameter(bVar, "config");
            g0.h.clear();
            g0.b.invalidateMenu();
            g0.e.c(bVar);
        }
        if (k0()) {
            m1h j0 = j0();
            d dVar = new d(this);
            j0.getClass();
            Intrinsics.checkNotNullParameter(dVar, TrackHelper.KEY_ACTION_NAME);
            j0.u.add(dVar);
            m1h j02 = j0();
            j02.getClass();
            Intrinsics.checkNotNullParameter(bVar, "config");
            j02.n(true);
            j02.g.c(bVar);
            COUIPopupListWindow cOUIPopupListWindow = j02.m;
            if (cOUIPopupListWindow != null) {
                cOUIPopupListWindow.dismiss();
            }
        }
        m0();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        PhotoMenuControlViewModel L = D().L();
        L.getClass();
        k9g k9g = this.d;
        Intrinsics.checkNotNullParameter(k9g, "executor");
        L.j = k9g;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        AlertDialog alertDialog;
        i0().destroy();
        Y().R1();
        AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder = this.v;
        if (!(aiLightingGuideDialogBuilder == null || (alertDialog = aiLightingGuideDialogBuilder.d) == null)) {
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        this.v = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i, int i2, Intent intent) {
        boolean z;
        PhotoMenuControlViewModel L = D().L();
        L.getClass();
        kg8.w("PhotoMenuControlViewModel", 3, "[notifyMenuHandleResult] action: " + i);
        k9g k9g = L.j;
        if (k9g != null) {
            kg8.z("PhotoMenuExecutor", null, new j9g(i));
            for (j3g j3g : k9g.c) {
                int[] iArr = j3g.d;
                if (iArr != null) {
                    z = ArraysKt.contains(iArr, i);
                } else {
                    z = false;
                }
                if (z) {
                    j3g.i(i, i2, intent);
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        D().J().q.observe(this, new e(new edg(this)));
        D().L().y.observe(this, new e(new mdg(this)));
        D().L().z.observe(this, new e(new ndg(this)));
        D().L().w.observe(this, new e(new odg(this)));
        D().S().C.observe(this, new e(new pdg(this)));
        D().L().t.observe(this, new e(new qdg(this)));
        D().J().h.observe(this, new e(new rdg(this)));
        D().P().h().f.observe(this, new e(new sdg(this)));
        D().S().z.observe(this, new e(new e(this)));
        u38.a(e7j.b(D().H()), this, new fdg(this));
        u38.a(new Flow<twc>(D().S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14431a;

            {
                this.f14431a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super twc> flowCollector, Continuation continuation) {
                Object collect = this.f14431a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0043
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                            com.oplus.aiunit.vision.twc r5 = r5.c
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0043
                            return r1
                        L_0x0043:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, this, new b(this));
        D().I().m.observe(this, new e(new c(this)));
        D().I().n.observe(this, new e(new gdg(this)));
        D().L().V.observe(this, new e(new hdg(this)));
        D().M().h.observe(this, new e(new d(this)));
        D().L().W.observe(this, new e(new idg(this)));
        D().S().g0.observe(this, new e(new jdg(this)));
        D().I().t.observe(this, new e(new ldg(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        this.u = true;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new cdg(this, null), 3, null);
        D().T().y.observe(this, new e(new ddg(this)));
        this.o = view;
        PhotoPagerSection h0 = h0();
        if (h0 != null) {
            h0.u0(this.j);
        }
        PhotoPagerSection h02 = h0();
        if (h02 != null) {
            h02.s0(this.q);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        PhotoPagerSection h0 = h0();
        if (h0 != null) {
            h0.D0(this.j);
        }
        PhotoPagerSection h02 = h0();
        if (h02 != null) {
            adg adg = this.m;
            Intrinsics.checkNotNullParameter(adg, "listener");
            h02.q.remove(adg);
        }
        PhotoPagerSection h03 = h0();
        if (h03 != null) {
            a aVar = this.q;
            Intrinsics.checkNotNullParameter(aVar, "listener");
            synchronized (h03.h) {
                h03.h.remove(aVar);
            }
        }
        this.o = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Size size;
        RectF first;
        RectF first2;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        ((x4a) this.h.getValue()).d();
        Integer value = D().S().n.getValue();
        a aVar = this.k;
        Size size2 = null;
        if (!Intrinsics.areEqual(aVar.f14433a, value)) {
            aVar.f14433a = value;
            aVar.b = true;
            Pair<RectF, Boolean> d0 = d0();
            if (!(d0 == null || (first2 = d0.getFirst()) == null)) {
                size2 = new Size((int) first2.width(), (int) first2.height());
            }
            aVar.d = size2;
            aVar.c = 1;
        } else if (aVar.b) {
            Pair<RectF, Boolean> d02 = d0();
            if (d02 == null || (first = d02.getFirst()) == null) {
                size = null;
            } else {
                size = new Size((int) first.width(), (int) first.height());
            }
            if (!Intrinsics.areEqual(aVar.d, size)) {
                aVar.b = false;
                q0(FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, true, null);
                p0();
                return;
            }
            int i = aVar.c + 1;
            aVar.c = i;
            if (i >= 2) {
                aVar.b = false;
            }
        }
    }

    /* JADX DEBUG: Type inference failed for r7v3. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.RectF, java.lang.Boolean>, kotlin.Pair<android.graphics.RectF, java.lang.Boolean> */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<android.graphics.RectF, java.lang.Boolean> d0() {
        /*
            r7 = this;
            kotlin.Pair<? extends android.graphics.RectF, java.lang.Boolean> r0 = r7.s
            r1 = 3
            java.lang.String r2 = "PhotoMenuSection"
            if (r0 == 0) goto L_0x0012
            com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$c r0 = new com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$c
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
            kotlin.Pair<? extends android.graphics.RectF, java.lang.Boolean> r7 = r7.s
            return r7
        L_0x0012:
            java.lang.Object r0 = r7.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            r3 = 0
            if (r0 != 0) goto L_0x0024
            goto L_0x0050
        L_0x0024:
            com.oplus.aiunit.vision.cla<PageArch, PageViewModel> r4 = r7.f13946a
            java.lang.Object r4 = r4.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r4 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r4
            com.oplus.gallery.foundation.arch.sectionpage.SectionSetManager r4 = r4.getSections()
            java.lang.Class<com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection> r5 = com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.class
            com.oplus.aiunit.vision.zka r4 = r4.a(r5)
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r4 = (com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection) r4
            if (r4 != 0) goto L_0x003b
            goto L_0x0050
        L_0x003b:
            int r0 = r0.b
            com.oplus.gallery.photopager.d r0 = r4.e0(r0)
            if (r0 == 0) goto L_0x0048
            com.oplus.aiunit.vision.ly8 r0 = r0.e()
            goto L_0x0049
        L_0x0048:
            r0 = r3
        L_0x0049:
            if (r0 != 0) goto L_0x0051
            java.lang.String r0 = "getOrLog: [getAnimationPropertiesProvider] provider is null."
            com.oplus.aiunit.vision.kg8.K(r2, r0, r3)
        L_0x0050:
            r0 = r3
        L_0x0051:
            if (r0 != 0) goto L_0x0054
            return r3
        L_0x0054:
            android.graphics.RectF r4 = r0.g()
            boolean r4 = com.oplus.aiunit.vision.xzb.f(r4)
            if (r4 == 0) goto L_0x00a1
            android.graphics.RectF r4 = r0.g()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0069
            goto L_0x00a1
        L_0x0069:
            android.util.Size r4 = r0.d()
            int r4 = com.oplus.aiunit.vision.xsk.d(r4)
            if (r4 > 0) goto L_0x0079
            java.lang.String r7 = "[updateFocusCurrentSize] provider.displaySize is invalid"
            com.oplus.aiunit.vision.kg8.G(r1, r2, r7)
            return r3
        L_0x0079:
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r1 = r7.h0()
            if (r1 == 0) goto L_0x00a0
            boolean r1 = com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.m0(r1)
            kotlin.Pair r2 = new kotlin.Pair
            android.graphics.RectF r0 = r0.g()
            android.graphics.RectF r3 = new android.graphics.RectF
            float r4 = r0.left
            float r5 = r0.top
            float r6 = r0.right
            float r0 = r0.bottom
            r3.<init>(r4, r5, r6, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r2.<init>(r3, r0)
            r7.r = r2
            return r2
        L_0x00a0:
            return r3
        L_0x00a1:
            java.lang.String r7 = "[updateFocusCurrentSize] provider.finalAabb is invalid"
            com.oplus.aiunit.vision.kg8.G(r1, r2, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection.d0():kotlin.Pair");
    }

    public final boolean e0() {
        if (((PhotoFragment) this.f13946a.w1()).k().c.f14056a.intValue() < 600) {
            return true;
        }
        return false;
    }

    public final boolean f0() {
        boolean z;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        boolean z2 = true;
        if (value != null) {
            z = value.w;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        h value2 = D().J().q.getValue();
        if (value2 == null || value2.b != 0) {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        return e0();
    }

    public final y6f g0() {
        return (y6f) this.g.getValue();
    }

    public final PhotoPagerSection h0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final kia i0() {
        return (kia) this.e.getValue();
    }

    public final m1h j0() {
        return (m1h) this.f.getValue();
    }

    public final boolean k0() {
        PhotoInputArgumentsViewModel.h value = D().J().h.getValue();
        if (value != null) {
            return value.b;
        }
        return false;
    }

    public final boolean l0() {
        boolean z;
        boolean z2;
        Pair<RectF, Boolean> d0 = d0();
        if (d0 == null) {
            kg8.K("PhotoMenuSection", "getOrLog: [subscribeLiveDataFromViewModel] calcFocusAabbAndZoom for photoBugAnimationEvent is null.", null);
            d0 = null;
        }
        if (d0 == null) {
            d0 = new Pair<>(new RectF(), Boolean.FALSE);
        }
        RectF component1 = d0.component1();
        Integer value = D().L().T.getValue();
        if (value == null || ((float) value.intValue()) >= component1.top) {
            z = false;
        } else {
            z = true;
        }
        Integer value2 = D().L().S.getValue();
        if (value2 == null) {
            value2 = 0;
        }
        int intValue = value2.intValue();
        Integer value3 = D().S().b0.getValue();
        if (value3 == null) {
            value3 = 0;
        }
        if (((float) ((ogj.d - intValue) - value3.intValue())) > component1.bottom) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003a, code lost:
        if (r0 != false) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel r0 = r0.L()
            boolean r1 = r4.f0()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.F
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.oplus.aiunit.vision.bd2.f(r0, r1)
            boolean r0 = r4.k0()
            if (r0 == 0) goto L_0x003d
            com.oplus.aiunit.vision.m1h r0 = r4.j0()
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r1 = r0.f7006a
            java.lang.Object r1 = r1.B0()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r1
            com.oplus.aiunit.vision.brf r1 = r1.I()
            boolean r1 = com.oplus.aiunit.vision.brf.j(r1)
            r2 = 1
            if (r1 != 0) goto L_0x0036
            r0 = r2
            goto L_0x003a
        L_0x0036:
            boolean r0 = r0.o()
        L_0x003a:
            if (r0 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r2 = 0
        L_0x003e:
            if (r2 == 0) goto L_0x0058
            com.oplus.aiunit.vision.m1h r0 = r4.j0()
            r0.getClass()
            com.oplus.aiunit.vision.b2h r1 = new com.oplus.aiunit.vision.b2h
            r1.<init>(r0)
            java.lang.String r2 = "PhotoTopMenuDecoration"
            r3 = 2
            com.oplus.aiunit.vision.kg8.i(r2, r1, r3)
            com.oplus.aiunit.vision.j1h r0 = r0.c
            r0.show()
            goto L_0x0061
        L_0x0058:
            com.oplus.aiunit.vision.m1h r0 = r4.j0()
            com.oplus.aiunit.vision.j1h r0 = r0.c
            r0.hide()
        L_0x0061:
            boolean r0 = r4.f0()
            com.oplus.aiunit.vision.y6f r4 = r4.g0()
            if (r0 == 0) goto L_0x0071
            com.oplus.aiunit.vision.v6f r4 = r4.b
            r4.show()
            goto L_0x0076
        L_0x0071:
            com.oplus.aiunit.vision.v6f r4 = r4.b
            r4.hide()
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection.m0():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0090  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Boolean, java.lang.Boolean> n0(android.graphics.RectF r6, boolean r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L_0x00d8
            java.lang.Object r7 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r7
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r7 = r7.S()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r7.U
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto L_0x001c
            goto L_0x00d8
        L_0x001c:
            java.lang.Object r7 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r7
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r7 = r7.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.menucontrol.h> r7 = r7.q
            java.lang.Object r7 = r7.getValue()
            com.oplus.gallery.photo_page.viewmodel.menucontrol.h r7 = (com.oplus.gallery.photo_page.viewmodel.menucontrol.h) r7
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L_0x0038
            boolean r7 = r7.d
            if (r7 != r1) goto L_0x0038
            r7 = r1
            goto L_0x0039
        L_0x0038:
            r7 = r2
        L_0x0039:
            if (r7 != 0) goto L_0x0043
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6, r6)
            return r5
        L_0x0043:
            java.lang.Object r7 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r7
            com.oplus.aiunit.vision.brf r7 = r7.I()
            boolean r7 = com.oplus.aiunit.vision.brf.j(r7)
            java.lang.Object r3 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r3
            com.oplus.aiunit.vision.brf r3 = r3.I()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus> r3 = r3.n
            java.lang.Object r3 = r3.getValue()
            com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus r3 = (com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus) r3
            if (r3 != 0) goto L_0x0066
            goto L_0x006e
        L_0x0066:
            if (r7 == 0) goto L_0x006a
            r7 = r2
            goto L_0x0086
        L_0x006a:
            com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus r7 = com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus.EnterStart
            if (r3 != r7) goto L_0x0070
        L_0x006e:
            r7 = r1
            goto L_0x0086
        L_0x0070:
            java.lang.Object r7 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r7
            com.oplus.aiunit.vision.brf r7 = r7.I()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r7.m
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
        L_0x0086:
            if (r7 != 0) goto L_0x0090
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6, r6)
            return r5
        L_0x0090:
            android.view.View r7 = r5.o
            r3 = 0
            if (r7 == 0) goto L_0x009e
            int r7 = r7.getHeight()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L_0x009f
        L_0x009e:
            r7 = r3
        L_0x009f:
            if (r7 != 0) goto L_0x00a9
            java.lang.String r7 = "PhotoMenuSection"
            java.lang.String r4 = "getOrLog: rootView.height is null."
            com.oplus.aiunit.vision.kg8.K(r7, r4, r3)
            goto L_0x00aa
        L_0x00a9:
            r3 = r7
        L_0x00aa:
            if (r3 == 0) goto L_0x00d0
            int r7 = r3.intValue()
            float r6 = r6.height()
            int r5 = r5.n
            int r5 = r5 * 2
            int r7 = r7 - r5
            float r5 = (float) r7
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00bf
            goto L_0x00c0
        L_0x00bf:
            r1 = r2
        L_0x00c0:
            if (r1 != 0) goto L_0x00ca
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6, r6)
            return r5
        L_0x00ca:
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r0, r0)
            return r5
        L_0x00d0:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6, r6)
            return r5
        L_0x00d8:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection.n0(android.graphics.RectF, boolean):kotlin.Pair");
    }

    public final Pair<Boolean, Boolean> o0() {
        Pair<RectF, Boolean> d0 = d0();
        if (d0 == null) {
            kg8.K("PhotoMenuSection", "getOrLog: calcFocusAabbAndZoom is null is null.", null);
            d0 = null;
        }
        if (d0 != null) {
            return n0(d0.component1(), d0.component2().booleanValue());
        }
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    public final void p0() {
        View view = this.o;
        if (view != null) {
            view.post(new qim(this, 6));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0163  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q0(java.lang.String r17, boolean r18, com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection.b r19) {
        /*
        // Method dump skipped, instructions count: 508
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection.q0(java.lang.String, boolean, com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection$b):void");
    }

    public final void s0(Boolean bool) {
        q0("transition_anim", true, new b(!Intrinsics.areEqual(bool, Boolean.FALSE), Intrinsics.areEqual(bool, Boolean.TRUE)));
    }
}
