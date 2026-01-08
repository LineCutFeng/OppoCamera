package com.oplus.gallery.photo_page.ui.section.playback;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.PathInterpolator;
import androidx.annotation.ColorRes;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.aig;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.arg;
import com.oplus.aiunit.vision.bqg;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.brg;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.crg;
import com.oplus.aiunit.vision.dig;
import com.oplus.aiunit.vision.dqg;
import com.oplus.aiunit.vision.drg;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.eig;
import com.oplus.aiunit.vision.erg;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.grg;
import com.oplus.aiunit.vision.irg;
import com.oplus.aiunit.vision.jqg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.kqg;
import com.oplus.aiunit.vision.lqg;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.nq0;
import com.oplus.aiunit.vision.oqg;
import com.oplus.aiunit.vision.ppa;
import com.oplus.aiunit.vision.pqg;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qha;
import com.oplus.aiunit.vision.qmf;
import com.oplus.aiunit.vision.qqg;
import com.oplus.aiunit.vision.rqg;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.sqg;
import com.oplus.aiunit.vision.tqg;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.udh;
import com.oplus.aiunit.vision.uqg;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vqg;
import com.oplus.aiunit.vision.wqg;
import com.oplus.aiunit.vision.x5a;
import com.oplus.aiunit.vision.xqg;
import com.oplus.aiunit.vision.yqg;
import com.oplus.aiunit.vision.zqg;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.widget.GalleryHorizontalScrollView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.playback.PlaybackThumbLineUIController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: PhotoPlaybackSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 Section.kt\ncom/oplus/gallery/foundation/arch/sectionpage/AbsSection\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 7 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1308:1\n127#2:1309\n206#3:1310\n206#3:1311\n206#3:1312\n206#3:1313\n206#3:1314\n260#4:1315\n262#4,2:1317\n262#4,2:1319\n260#4:1321\n315#4:1322\n329#4,4:1323\n316#4:1327\n162#4,8:1330\n1#5:1316\n29#6:1328\n81#7:1329\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection\n*L\n211#1:1309\n338#1:1310\n341#1:1311\n344#1:1312\n345#1:1313\n348#1:1314\n617#1:1315\n642#1:1317,2\n649#1:1319,2\n768#1:1321\n773#1:1322\n773#1:1323,4\n773#1:1327\n851#1:1330,8\n1049#1:1328\n1049#1:1329\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoPlaybackSection extends AbstractPhotoSection {
    public static final /* synthetic */ int B = 0;
    public b d;
    public View e;
    public View f;
    public View g;
    public ViewGroup h;
    public View i;
    public boolean j;
    public int l;
    public qch m;
    public Boolean n;
    public float o;
    public Job p;
    public Boolean r;
    public qmf t;
    public AlterPlaybackThumbProgressController u;
    public final Lazy v;
    public AlertDialog x;
    public final Lazy y;
    public final Lazy k = LazyKt.lazy(new e(this));
    public final lqg q = new lqg(this);
    public final g31 s = new g31(this, 5);
    public final bqg w = new bqg(this);
    public final List<b.e> z = CollectionsKt.listOf(new b.e(PhotoPlaybackOverlay.class, new Object() { // from class: com.oplus.aiunit.vision.mqg
        @Override // com.oplus.gallery.photo_page.ui.b.c
        public final void a(Context context, int i2, b.f fVar) {
            Intrinsics.checkNotNullParameter(context, "p0");
            Intrinsics.checkNotNullParameter(fVar, "p2");
            int i3 = PhotoPlaybackSection.B;
            PhotoPlaybackSection photoPlaybackSection = PhotoPlaybackSection.this;
            Job unused = BuildersKt__Builders_commonKt.launch$default(photoPlaybackSection.D(), tfj.h(Dispatchers.INSTANCE), null, new cqg(context, photoPlaybackSection, fVar, null), 2, null);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b.c) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(3, PhotoPlaybackSection.this, PhotoPlaybackSection.class, "createOverlay", "createOverlay(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }, b.a.f14314a));
    public final Lazy A = LazyKt.lazy(jqg.INSTANCE);

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a();

        void b(klg klg);

        void c(d dVar);

        void d(@ColorRes int i);

        void detach();

        void e(PhotoPageManagementViewModel.PageTransitionState pageTransitionState);

        void f(qch qch, qch qch2);
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public final class c implements a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final void a() {
            PhotoPlaybackViewModel U = PhotoPlaybackSection.a0(PhotoPlaybackSection.this).U();
            IAudioVolumeController m = U.m();
            if (m != null) {
                m.a();
            }
            IAudioVolumeController m2 = U.m();
            if (m2 != null) {
                m2.g();
            }
            ppa.a(U.c.a0(), U.D.e.g(), null, "ACTION_UNMUTE", null, null, null, 58);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final void b() {
            PhotoPlaybackViewModel U = PhotoPlaybackSection.a0(PhotoPlaybackSection.this).U();
            IAudioVolumeController m = U.m();
            if (m != null) {
                m.b();
            }
            ppa.a(U.c.a0(), U.D.e.g(), null, "ACTION_MUTE", null, null, null, 58);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final void c(e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "seekEvent");
            boolean z = eVar instanceof e.c;
            PhotoPlaybackSection photoPlaybackSection = PhotoPlaybackSection.this;
            if (z) {
                PhotoPlaybackSection.a0(photoPlaybackSection).U().D.e.m();
            } else if (eVar instanceof e.a) {
                PhotoPlaybackSection.a0(photoPlaybackSection).U().D.e.e();
            } else if (eVar instanceof e.b) {
                PhotoPlaybackSection.a0(photoPlaybackSection).U().A(((e.b) eVar).f14459a);
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final qch getPlaybackInfo() {
            int i = PhotoPlaybackSection.B;
            return PhotoPlaybackSection.this.e0();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final void pause() {
            PhotoPlaybackSection.a0(PhotoPlaybackSection.this).U().w();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
        public final void play() {
            PhotoPlaybackSection photoPlaybackSection = PhotoPlaybackSection.this;
            PhotoPlaybackSection.a0(photoPlaybackSection).U().x((FragmentActivity) photoPlaybackSection.d0());
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static abstract class d {

        /* compiled from: PhotoPlaybackSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends d {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f14457a;

            public a(boolean z) {
                this.f14457a = z;
            }
        }

        /* compiled from: PhotoPlaybackSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends d {
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static abstract class e {

        /* compiled from: PhotoPlaybackSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends e {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14458a = new a();
        }

        /* compiled from: PhotoPlaybackSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends e {

            /* renamed from: a  reason: collision with root package name */
            public final double f14459a;

            public b(double d) {
                this.f14459a = d;
            }
        }

        /* compiled from: PhotoPlaybackSection.kt */
        /* loaded from: classes9.dex */
        public static final class c extends e {

            /* renamed from: a  reason: collision with root package name */
            public static final c f14460a = new c();
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14461a;

        static {
            int[] iArr = new int[DynamicVisibility.values().length];
            try {
                iArr[DynamicVisibility.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DynamicVisibility.HIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DynamicVisibility.SHOW_IMMEDIATELY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DynamicVisibility.HIDE_IMMEDIATELY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14461a = iArr;
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "View is not initialed or destroyed, should ignore.";
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onWindowInsetsChanged]";
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class i implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14462a;

        public i(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14462a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14462a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14462a;
        }

        public final int hashCode() {
            return this.f14462a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14462a.invoke(obj);
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicVisibility $dynamicVisibility;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(DynamicVisibility dynamicVisibility) {
            super(0);
            this.$dynamicVisibility = dynamicVisibility;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPlaybackVisible: isVisible:" + this.$dynamicVisibility;
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNotScrolling;
        final /* synthetic */ boolean $isPageTransitionFinish;
        final /* synthetic */ boolean $isPlaying;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$isPlaying = z;
            this.$isNotScrolling = z2;
            this.$isPageTransitionFinish = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldRefreshFrameRate] isPlaying=" + this.$isPlaying + ", isNotScrolling=" + this.$isNotScrolling + ", isPageTransitionFinish=" + this.$isPageTransitionFinish;
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateFreshRateIfNeeded] ignored, destroyed!";
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateFreshRateIfNeeded] no activity!";
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNotDestroyed;
        final /* synthetic */ boolean $isPlaying;
        final /* synthetic */ boolean $shouldKeepScreenOn;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$shouldKeepScreenOn = z;
            this.$isNotDestroyed = z2;
            this.$isPlaying = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupKeepScreenOn] shouldKeepScreenOn=" + this.$shouldKeepScreenOn + ", isNotDestroyed=" + this.$isNotDestroyed + ", isPlaying=" + this.$isPlaying;
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupKeepScreenOn] no window";
        }
    }

    static {
        new PathInterpolator(0.4f, 0.0f, 0.51f, 1.0f);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPlaybackSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.v = LazyKt.lazy(new dqg(aoj));
        this.y = LazyKt.lazy(new irg(aoj));
    }

    public static final /* synthetic */ PhotoViewModel a0(PhotoPlaybackSection photoPlaybackSection) {
        return photoPlaybackSection.D();
    }

    public static final void b0(PhotoPlaybackSection photoPlaybackSection) {
        Boolean bool;
        Boolean bool2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        int g2;
        zv5<View, Drawable> zv5;
        com.oplus.gallery.photopager.d e0;
        boolean z;
        qch e02 = photoPlaybackSection.e0();
        qha qha = null;
        if (e02 != null) {
            bool = Boolean.valueOf(e02.g);
        } else {
            bool = null;
        }
        qch qch = photoPlaybackSection.m;
        if (qch != null) {
            bool2 = Boolean.valueOf(qch.g);
        } else {
            bool2 = null;
        }
        if (!Intrinsics.areEqual(bool, bool2)) {
            photoPlaybackSection.k0();
            photoPlaybackSection.l0();
        }
        photoPlaybackSection.q0();
        qch e03 = photoPlaybackSection.e0();
        boolean z2 = true;
        if (e03 == null) {
            photoPlaybackSection.n = null;
        } else {
            if (!e03.k || Intrinsics.areEqual(photoPlaybackSection.D().P().h().e.getValue(), Boolean.TRUE)) {
                z = false;
            } else {
                z = true;
            }
            if (!Intrinsics.areEqual(Boolean.valueOf(z), photoPlaybackSection.n)) {
                photoPlaybackSection.n = Boolean.valueOf(z);
                d.a aVar = new d.a(z);
                b bVar = photoPlaybackSection.d;
                if (bVar != null) {
                    bVar.c(aVar);
                }
            }
        }
        b bVar2 = photoPlaybackSection.d;
        if (bVar2 != null) {
            bVar2.f(photoPlaybackSection.e0(), photoPlaybackSection.m);
        }
        qch e04 = photoPlaybackSection.e0();
        if (e04 != null) {
            num = Integer.valueOf(e04.e);
        } else {
            num = null;
        }
        qch qch2 = photoPlaybackSection.m;
        if (qch2 != null) {
            num2 = Integer.valueOf(qch2.e);
        } else {
            num2 = null;
        }
        if (!Intrinsics.areEqual(num, num2)) {
            photoPlaybackSection.j = true;
        }
        if (photoPlaybackSection.j) {
            qch e05 = photoPlaybackSection.e0();
            if (e05 == null || !e05.l) {
                z2 = false;
            }
            if (z2) {
                qch e06 = photoPlaybackSection.e0();
                if (e06 != null) {
                    num3 = Integer.valueOf(e06.e);
                } else {
                    num3 = null;
                }
                qch value = photoPlaybackSection.D().U().h.getValue();
                if (value != null) {
                    num4 = Integer.valueOf(value.e);
                } else {
                    num4 = null;
                }
                if (Intrinsics.areEqual(num3, num4) && (g2 = e7j.g(photoPlaybackSection.D().H())) != -1) {
                    PhotoPagerSection f0 = photoPlaybackSection.f0();
                    if (f0 == null || (e0 = f0.e0(g2)) == null) {
                        zv5 = null;
                    } else {
                        zv5 = e0.k;
                    }
                    if (zv5 instanceof qha) {
                        qha = (qha) zv5;
                    }
                    if (qha != null) {
                        qha.d();
                    }
                    photoPlaybackSection.j = false;
                }
            }
        }
        photoPlaybackSection.m = photoPlaybackSection.e0();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        k0();
        c0();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        l0();
        PhotoPagerSection f0 = f0();
        if (f0 != null) {
            f0.D0(this.q);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean L(int i2) {
        sig h2 = D().P().h();
        h2.getClass();
        if (i2 == 25 || i2 == 24) {
            Boolean value = h2.e.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(h2.f.getValue(), bool) && h2.r) {
                if (i2 == 25) {
                    x5a j6 = h2.j6();
                    if (j6 != null) {
                        udh.a aVar = new udh.a();
                        aVar.b(PlayerOperation.VOLUME_DOWN);
                        j6.C6(aVar.a(), null);
                    }
                    x5a j62 = h2.j6();
                    if (j62 != null) {
                        return j62.m5("feature_intercept_on_keycode_volume_down_when_video");
                    }
                } else {
                    x5a j63 = h2.j6();
                    if (j63 != null) {
                        udh.a aVar2 = new udh.a();
                        aVar2.b(PlayerOperation.VOLUME_UP);
                        j63.C6(aVar2.a(), null);
                    }
                    x5a j64 = h2.j6();
                    if (j64 != null) {
                        return j64.m5("feature_intercept_on_keycode_volume_up_when_video");
                    }
                }
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        AlterPlaybackThumbProgressController alterPlaybackThumbProgressController;
        View inflate;
        GalleryHorizontalScrollView galleryHorizontalScrollView;
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = view;
        int i2 = R$id.navibar_placeholder;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        n0();
        this.e = (View) cla.U0(i2);
        View view2 = (View) cla.U0(R$id.bottom_bar_container);
        view2.addOnLayoutChangeListener(this.w);
        this.f = view2;
        this.g = (View) cla.U0(com.oplus.supertext.ostatic.R$id.bottom_bar);
        this.h = (ViewGroup) cla.U0(R$id.fl_playback_container);
        PhotoPagerSection f0 = f0();
        if (f0 != null) {
            f0.u0(this.q);
        }
        ViewStub viewStub = (ViewStub) cla.U0(R$id.vs_half_immersive_playback_progress);
        if (!(viewStub == null || (inflate = viewStub.inflate()) == null || (galleryHorizontalScrollView = (GalleryHorizontalScrollView) inflate.findViewById(R$id.hsv_playback_progress_container)) == null)) {
            Intrinsics.checkNotNull(galleryHorizontalScrollView);
            ThumbnailSeekBar thumbnailSeekBar = (ThumbnailSeekBar) inflate.findViewById(R$id.tsb_playback_progress);
            if (thumbnailSeekBar != null) {
                Intrinsics.checkNotNull(thumbnailSeekBar);
                alterPlaybackThumbProgressController = new AlterPlaybackThumbProgressController(this.f13946a, galleryHorizontalScrollView, thumbnailSeekBar, (a) this.k.getValue(), new d(this));
                this.u = alterPlaybackThumbProgressController;
                D().U().n.observe(this, new i(new h(this)));
                D().S().C.observe(this, new i(new zqg(this)));
                D().U().h.observe(this, new i(new arg(this)));
                D().U().i.observe(this, new i(new brg(this)));
                D().U().k.observe(this, new i(new crg(this)));
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new drg(this, null), 3, null);
                D().L().F.observe(this, new i(new erg(this)));
                D().S().z.observe(this, new i(new frg(this)));
                u38.a(e7j.b(D().H()), this, new grg(this));
                u38.a((Flow) this.v.getValue(), this, new oqg(this));
                D().S().A.observe(this, new i(new pqg(this)));
                D().U().o.observe(this, new i(new qqg(this)));
                D().S().b0.observe(this, new i(new rqg(this)));
                u38.a(D().S().f.b, this, new g(this));
                D().I().t.observe(this, new i(new sqg(this)));
                D().S().f0.observe(this, new i(new tqg(this)));
                u38.a(D().U().E, this, new uqg(this));
                D().U().l.observe(this, new i(new vqg(this)));
                D().I().o.observe(this, new i(new wqg(this)));
                com.oplus.gallery.photo_page.viewmodel.dataloading.j H = D().H();
                Intrinsics.checkNotNullParameter(H, "<this>");
                u38.a((Flow) H.r().f14559a.getValue(), this, new xqg(this));
                u38.a(D().L().q(), this, new i(this));
                D().U().m.observe(this, new i(new yqg(this)));
            }
        }
        alterPlaybackThumbProgressController = null;
        this.u = alterPlaybackThumbProgressController;
        D().U().n.observe(this, new i(new h(this)));
        D().S().C.observe(this, new i(new zqg(this)));
        D().U().h.observe(this, new i(new arg(this)));
        D().U().i.observe(this, new i(new brg(this)));
        D().U().k.observe(this, new i(new crg(this)));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new drg(this, null), 3, null);
        D().L().F.observe(this, new i(new erg(this)));
        D().S().z.observe(this, new i(new frg(this)));
        u38.a(e7j.b(D().H()), this, new grg(this));
        u38.a((Flow) this.v.getValue(), this, new oqg(this));
        D().S().A.observe(this, new i(new pqg(this)));
        D().U().o.observe(this, new i(new qqg(this)));
        D().S().b0.observe(this, new i(new rqg(this)));
        u38.a(D().S().f.b, this, new g(this));
        D().I().t.observe(this, new i(new sqg(this)));
        D().S().f0.observe(this, new i(new tqg(this)));
        u38.a(D().U().E, this, new uqg(this));
        D().U().l.observe(this, new i(new vqg(this)));
        D().I().o.observe(this, new i(new wqg(this)));
        com.oplus.gallery.photo_page.viewmodel.dataloading.j H = D().H();
        Intrinsics.checkNotNullParameter(H, "<this>");
        u38.a((Flow) H.r().f14559a.getValue(), this, new xqg(this));
        u38.a(D().L().q(), this, new i(this));
        D().U().m.observe(this, new i(new yqg(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        qmf qmf = this.t;
        if (qmf != null) {
            qmf.a();
        }
        this.t = null;
        AlterPlaybackThumbProgressController alterPlaybackThumbProgressController = this.u;
        if (alterPlaybackThumbProgressController != null) {
            alterPlaybackThumbProgressController.j = 0;
            MutableLiveData<qch> mutableLiveData = alterPlaybackThumbProgressController.b().U().h;
            nq0 nq0 = alterPlaybackThumbProgressController.m;
            mutableLiveData.removeObserver(nq0);
            GalleryHorizontalScrollView galleryHorizontalScrollView = alterPlaybackThumbProgressController.b;
            galleryHorizontalScrollView.setOnScrollStateChangeListener(null);
            galleryHorizontalScrollView.setOnScrollChangeListener(null);
            alterPlaybackThumbProgressController.b().U().h.removeObserver(nq0);
            alterPlaybackThumbProgressController.c.setOnSeekBarChangeListener(null);
            ((Bitmap) alterPlaybackThumbProgressController.i.getValue()).recycle();
        }
        this.u = null;
        View view = this.f;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.w);
        }
        this.f = null;
        View view2 = this.i;
        if (view2 != null) {
            view2.removeCallbacks(this.s);
        }
        this.i = null;
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            D().S().B(activity.getWindow(), PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_DEFAULT);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void U(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        aig O = D().O();
        O.g = z;
        boolean z6 = false;
        if (z) {
            if (!vid.d() || ((!NetworkMonitor.d() && (!NetworkMonitor.b() || !aig.j)) || !O.n())) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5 && O.e && !O.j().q()) {
                O.j().x(null);
            }
            kg8.i("PhotoOnlinePlayerViewModel", new dig(O, z5), 2);
            O.f = false;
        } else {
            if (!O.j().q()) {
                qch value = O.j().h.getValue();
                if (value == null || !value.d) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    z2 = false;
                    if (!O.f || z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    O.f = z3;
                    kg8.i("PhotoOnlinePlayerViewModel", new eig(O, z2), 2);
                }
            }
            z2 = true;
            if (!O.f) {
            }
            z3 = true;
            O.f = z3;
            kg8.i("PhotoOnlinePlayerViewModel", new eig(O, z2), 2);
        }
        cla<PageArch, PageViewModel> cla = this.f13946a;
        boolean booleanValue = ((PhotoFragment) cla.w1()).k().h.f14056a.booleanValue();
        boolean booleanValue2 = ((PhotoFragment) cla.w1()).k().i.f14056a.booleanValue();
        boolean isAtLeast = ((PhotoFragment) cla.w1()).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
        if ((booleanValue || booleanValue2) && isAtLeast) {
            z6 = true;
        }
        D().U().D.e.p(z, z6);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        kg8.i("PhotoPlaybackSection", h.INSTANCE, 2);
        c0();
    }

    @Override // com.oplus.gallery.photo_page.ui.AbstractPhotoSection
    public final List<b.e> X() {
        return this.z;
    }

    public final void c0() {
        View view = this.i;
        if (view != null) {
            view.post(new e31(this, 4));
        }
    }

    public final Activity d0() {
        Context P = this.f13946a.P();
        if (P instanceof BaseActivity) {
            return (BaseActivity) P;
        }
        return null;
    }

    public final qch e0() {
        PhotoItemViewData f2 = e7j.f(D().H());
        boolean z = false;
        if (f2 != null && f2.n()) {
            z = true;
        }
        if (z) {
            return D().U().h.getValue();
        }
        return null;
    }

    public final PhotoPagerSection f0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final void g0(PlaybackDefaultUIController playbackDefaultUIController) {
        boolean z;
        PhotoPageManagementViewModel.PageTransitionState value;
        b bVar = this.d;
        if (bVar == null) {
            z = true;
        } else {
            z = false;
        }
        if (bVar != null) {
            bVar.detach();
        }
        this.d = playbackDefaultUIController;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            playbackDefaultUIController.h(D(), (a) this.k.getValue(), viewGroup);
        }
        if (z && (value = D().S().C.getValue()) != null) {
            kg8.H("PhotoPlaybackSection", 3, new f(value));
            b bVar2 = this.d;
            if (bVar2 != null) {
                bVar2.e(value);
            }
            k0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0(com.oplus.gallery.photo_page.ui.DynamicVisibility r13) {
        /*
        // Method dump skipped, instructions count: 254
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.h0(com.oplus.gallery.photo_page.ui.DynamicVisibility):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0099 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009a A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i0() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r0 = r0.U()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.qch> r0 = r0.h
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.qch r0 = (com.oplus.aiunit.vision.qch) r0
            r1 = 0
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.r
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            if (r0 != 0) goto L_0x001c
            return r1
        L_0x001c:
            java.lang.Object r0 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r0 = r0.U()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.qch> r0 = r0.h
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.qch r0 = (com.oplus.aiunit.vision.qch) r0
            if (r0 == 0) goto L_0x0033
            float r0 = r0.c
            goto L_0x0034
        L_0x0033:
            r0 = 0
        L_0x0034:
            r2 = 1121714176(0x42dc0000, float:110.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x003b
            return r1
        L_0x003b:
            java.lang.Object r6 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r6
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r6 = r6.S()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$RefreshRateRequest r0 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_HIGH
            r6.getClass()
            java.lang.String r2 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            kotlin.Lazy r6 = r6.e
            java.lang.Object r6 = r6.getValue()
            com.oplus.aiunit.vision.pba r6 = (com.oplus.aiunit.vision.pba) r6
            r2 = 1
            if (r6 == 0) goto L_0x008e
            com.oplus.gallery.framework.abilities.hardware.f r6 = r6.v5()
            if (r6 != 0) goto L_0x0062
            goto L_0x008e
        L_0x0062:
            java.util.List r6 = r6.o()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x006c:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L_0x0089
            java.lang.Object r3 = r6.next()
            r4 = r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r5 = r0.getFreshRate()
            if (r4 != r5) goto L_0x0085
            r4 = r2
            goto L_0x0086
        L_0x0085:
            r4 = r1
        L_0x0086:
            if (r4 == 0) goto L_0x006c
            goto L_0x008a
        L_0x0089:
            r3 = 0
        L_0x008a:
            if (r3 == 0) goto L_0x0096
            r6 = r2
            goto L_0x0097
        L_0x008e:
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.g r6 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.g.INSTANCE
            java.lang.String r0 = "PhotoPageManagementViewModel"
            r3 = 3
            com.oplus.aiunit.vision.kg8.H(r0, r3, r6)
        L_0x0096:
            r6 = r1
        L_0x0097:
            if (r6 != 0) goto L_0x009a
            return r1
        L_0x009a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.i0():boolean");
    }

    public final boolean j0() {
        boolean z;
        boolean z2;
        boolean z3;
        qch e0 = e0();
        if (e0 == null || !e0.g) {
            z = false;
        } else {
            z = true;
        }
        if (this.l == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (D().S().C.getValue() == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
            z3 = true;
        } else {
            z3 = false;
        }
        kg8.c("PhotoPlaybackSection", 5, new k(z, z2, z3));
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }

    public final void k0() {
        PhotoPageManagementViewModel.RefreshRateRequest refreshRateRequest;
        boolean z;
        float f2;
        Activity d0 = d0();
        if (d0 == null) {
            kg8.P("PhotoPlaybackSection", null, m.INSTANCE, 2);
        } else if (!this.b.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            kg8.P("PhotoPlaybackSection", null, l.INSTANCE, 2);
        } else {
            boolean i0 = i0();
            if (!j0()) {
                refreshRateRequest = PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_DEFAULT;
            } else if (i0) {
                refreshRateRequest = PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_HIGH;
            } else {
                refreshRateRequest = PhotoPageManagementViewModel.RefreshRateRequest.REQUEST_LOW;
            }
            boolean z2 = false;
            if (d0.isDestroyed() || d0.isFinishing() || d0.isRestricted()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                D().S().B(d0.getWindow(), refreshRateRequest);
                if (!j0() || !i0) {
                    f2 = 0.0f;
                } else {
                    f2 = 120.0f;
                }
                if (this.o == f2) {
                    z2 = true;
                }
                if (!z2) {
                    Job job = this.p;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.p = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(D()), null, null, new kqg(this, f2, null), 3, null);
                }
            }
        }
    }

    public final void l0() {
        Window window;
        boolean z;
        Activity d0 = d0();
        if (d0 != null) {
            window = d0.getWindow();
        } else {
            window = null;
        }
        if (window == null) {
            kg8.P("PhotoPlaybackSection", null, o.INSTANCE, 2);
            return;
        }
        qch e0 = e0();
        boolean z2 = false;
        if (e0 != null) {
            z = e0.g;
        } else {
            z = false;
        }
        boolean isAtLeast = this.b.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED);
        if (z && isAtLeast) {
            z2 = true;
        }
        kg8.i("PhotoPlaybackSection", new n(z2, isAtLeast, z), 2);
        D().U().v(window, z2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0() {
        /*
            r6 = this;
            com.oplus.aiunit.vision.cla<PageArch, PageViewModel> r0 = r6.f13946a
            java.lang.Object r1 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r1 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r1
            android.view.View r2 = r6.f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0021
            int r5 = r2.getHeight()
            if (r5 <= 0) goto L_0x0021
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L_0x001c
            r2 = r3
            goto L_0x001d
        L_0x001c:
            r2 = r4
        L_0x001d:
            if (r2 == 0) goto L_0x0021
            r2 = r3
            goto L_0x0022
        L_0x0021:
            r2 = r4
        L_0x0022:
            java.lang.Object r5 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r5 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r5
            boolean r5 = r5.D3()
            if (r5 != 0) goto L_0x003d
            java.lang.Object r0 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r0 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r0
            boolean r0 = r0.o1()
            if (r0 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r0 = r4
            goto L_0x003e
        L_0x003d:
            r0 = r3
        L_0x003e:
            if (r2 != 0) goto L_0x0044
            if (r0 == 0) goto L_0x0044
            r0 = r3
            goto L_0x0045
        L_0x0044:
            r0 = r4
        L_0x0045:
            if (r0 == 0) goto L_0x004c
            int r0 = r1.i1(r3)
            goto L_0x004d
        L_0x004c:
            r0 = r4
        L_0x004d:
            android.view.View r1 = r6.e
            if (r1 == 0) goto L_0x0059
            int r1 = r1.getHeight()
            if (r1 != r0) goto L_0x0059
            r1 = r3
            goto L_0x005a
        L_0x0059:
            r1 = r4
        L_0x005a:
            if (r1 != 0) goto L_0x008c
            android.view.View r1 = r6.e
            if (r1 == 0) goto L_0x0079
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L_0x0071
            if (r0 <= 0) goto L_0x006a
            r5 = r0
            goto L_0x006b
        L_0x006a:
            r5 = -5
        L_0x006b:
            r2.height = r5
            r1.setLayoutParams(r2)
            goto L_0x0079
        L_0x0071:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r6.<init>(r0)
            throw r6
        L_0x0079:
            java.lang.Object r1 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r1
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r1 = r1.S()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r1.a0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.I(r1, r2)
        L_0x008c:
            android.view.View r1 = r6.e
            if (r1 != 0) goto L_0x0091
            goto L_0x00a5
        L_0x0091:
            if (r0 <= 0) goto L_0x0094
            goto L_0x00a2
        L_0x0094:
            int r0 = r1.getHeight()
            if (r0 != 0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r3 = r4
        L_0x009c:
            if (r3 == 0) goto L_0x00a1
            r4 = 8
            goto L_0x00a2
        L_0x00a1:
            r4 = 4
        L_0x00a2:
            r1.setVisibility(r4)
        L_0x00a5:
            r6.n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.m0():void");
    }

    public final void n0() {
        View view;
        ColorDrawable colorDrawable;
        if (D().I().n.getValue() != DetailsPanelTransitionStatus.EnterStart && (view = this.e) != null) {
            Drawable background = view.getBackground();
            Integer num = null;
            if (background instanceof ColorDrawable) {
                colorDrawable = (ColorDrawable) background;
            } else {
                colorDrawable = null;
            }
            if (colorDrawable != null) {
                num = Integer.valueOf(colorDrawable.getColor());
            }
            Context context = view.getContext();
            Lazy lazy = nj1.f7615a;
            int color = context.getColor(D().L().q().getValue().getSecond().c);
            if (num == null || num.intValue() != color) {
                view.setBackgroundColor(color);
            }
        }
    }

    public final void o0(float f2) {
        View view;
        PhotoPlaybackViewModel.PlaybackUiStyle value = D().U().n.getValue();
        if (value != null && value != PhotoPlaybackViewModel.PlaybackUiStyle.THUMB_LINE && (view = this.e) != null) {
            view.setAlpha(f2);
        }
    }

    public final void p0() {
        PlaybackThumbLineUIController playbackThumbLineUIController;
        b bVar = this.d;
        if (bVar instanceof PlaybackThumbLineUIController) {
            playbackThumbLineUIController = (PlaybackThumbLineUIController) bVar;
        } else {
            playbackThumbLineUIController = null;
        }
        if (playbackThumbLineUIController != null) {
            playbackThumbLineUIController.J();
        }
    }

    public final void q0() {
        boolean z;
        boolean z2;
        DynamicVisibility dynamicVisibility;
        qch e0 = e0();
        boolean z3 = false;
        boolean z4 = true;
        if (e0 == null) {
            PhotoItemViewData f2 = e7j.f(D().H());
            if (f2 != null && f2.n()) {
                z3 = true;
            }
            if (!z3) {
                h0(DynamicVisibility.HIDE_IMMEDIATELY);
                D().T().q("playback", true);
                return;
            }
            return;
        }
        boolean isNotReady = e0.m.isNotReady();
        Boolean value = D().U().k.getValue();
        if (value == null) {
            value = Boolean.TRUE;
        }
        if (value.booleanValue() && !D().O().p() && !D().O().o()) {
            z = true;
        } else {
            z = false;
        }
        Boolean value2 = D().P().h().f.getValue();
        Boolean bool = Boolean.TRUE;
        boolean areEqual = Intrinsics.areEqual(value2, bool);
        boolean areEqual2 = Intrinsics.areEqual(D().S().A.getValue(), bool);
        boolean j2 = brf.j(((PhotoViewModel) this.f13946a.B0()).I());
        if (areEqual || ((z && !isNotReady) || e0.h || e0.g || e0.j > 0.0d)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || j2) {
            if (j2) {
                dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
            } else {
                dynamicVisibility = DynamicVisibility.HIDE;
            }
            h0(dynamicVisibility);
            D().T().q("playback", true);
            return;
        }
        if (areEqual2 && !areEqual) {
            z4 = false;
        }
        if (z4) {
            h0(DynamicVisibility.SHOW);
            D().T().q("playback", false);
        }
    }

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a();

        void b();

        void c(e eVar);

        qch getPlaybackInfo();

        void pause();

        void play();

        /* compiled from: PhotoPlaybackSection.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0851a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0852a f14455a = new C0852a();

            /* compiled from: PhotoPlaybackSection.kt */
            /* renamed from: com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0852a implements a {
                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final void c(e eVar) {
                    Intrinsics.checkNotNullParameter(eVar, "seekEvent");
                }

                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final qch getPlaybackInfo() {
                    return null;
                }

                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final void a() {
                }

                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final void b() {
                }

                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final void pause() {
                }

                @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.a
                public final void play() {
                }
            }
        }
    }
}
