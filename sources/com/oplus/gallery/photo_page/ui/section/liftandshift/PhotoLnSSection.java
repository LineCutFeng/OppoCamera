package com.oplus.gallery.photo_page.ui.section.liftandshift;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bnb;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cnb;
import com.oplus.aiunit.vision.d0g;
import com.oplus.aiunit.vision.e0g;
import com.oplus.aiunit.vision.f0g;
import com.oplus.aiunit.vision.fzf;
import com.oplus.aiunit.vision.g0g;
import com.oplus.aiunit.vision.h0g;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.isb;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kxf;
import com.oplus.aiunit.vision.mrb;
import com.oplus.aiunit.vision.msb;
import com.oplus.aiunit.vision.nxf;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.oqb;
import com.oplus.aiunit.vision.oxf;
import com.oplus.aiunit.vision.ozf;
import com.oplus.aiunit.vision.ppb;
import com.oplus.aiunit.vision.prb;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qqb;
import com.oplus.aiunit.vision.rqb;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.ryf;
import com.oplus.aiunit.vision.s1g;
import com.oplus.aiunit.vision.tkb;
import com.oplus.aiunit.vision.tob;
import com.oplus.aiunit.vision.txf;
import com.oplus.aiunit.vision.uxf;
import com.oplus.aiunit.vision.vij;
import com.oplus.aiunit.vision.vmb;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vxf;
import com.oplus.aiunit.vision.w5i;
import com.oplus.aiunit.vision.wob;
import com.oplus.aiunit.vision.wxf;
import com.oplus.aiunit.vision.xob;
import com.oplus.aiunit.vision.xrd;
import com.oplus.aiunit.vision.xxf;
import com.oplus.aiunit.vision.yrb;
import com.oplus.aiunit.vision.yxf;
import com.oplus.cutoutEffect.VFXTextureView;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus;
import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSMenuAction;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/liftandshift/PhotoLnSSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoLnSSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLnSSection.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/PhotoLnSSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,1429:1\n127#2:1430\n32#3:1431\n95#3,14:1432\n*S KotlinDebug\n*F\n+ 1 PhotoLnSSection.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/PhotoLnSSection\n*L\n159#1:1430\n966#1:1431\n966#1:1432,14\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoLnSSection extends AbstractPhotoSection {
    public static final long D = bq4.g("lns_short_long_press_time_out_in_ms", 0);
    public static final long E = bq4.g("olive_played_threshold_time_for_lns_show_in_ms", 0);
    public static final /* synthetic */ int F = 0;
    public final nxf e;
    public COUISnackBar f;
    public Job k;
    public kxf l;
    public tob m;
    public boolean n;
    public ValueAnimator p;
    public ValueAnimator q;
    public ValueAnimator r;
    public View v;
    public int w;
    public final Lazy d = LazyKt.lazy(new xxf(this));
    public final Lazy g = LazyKt.lazy(new wxf(this));
    public final Lazy h = LazyKt.lazy(new yxf(this));
    public final Lazy i = LazyKt.lazy(new fzf(this));
    public final msb j = new msb();
    public boolean o = true;
    public final vxf s = new vxf(this);
    public final Lazy t = LazyKt.lazy(uxf.INSTANCE);
    public final vij u = new vij(this);
    public final ryf x = new ryf(this);
    public final Lazy y = LazyKt.lazy(new d0g(this));
    public final ozf z = new ozf(this);
    public final g0g A = new g0g(this);
    public final txf B = new txf(this);
    public final oxf C = new oxf(this);

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14404a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[LnSDetectStatus.values().length];
            try {
                iArr[LnSDetectStatus.DETECT_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LnSDetectStatus.DETECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LnSDetectStatus.DETECT_RESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LnSDetectStatus.DETECT_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14404a = iArr;
            int[] iArr2 = new int[LnSMenuAction.values().length];
            try {
                iArr2[LnSMenuAction.SAVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LnSMenuAction.SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LnSMenuAction.COPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LnSMenuAction.STICKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[LnSSaveResultCode.values().length];
            try {
                iArr3[LnSSaveResultCode.NO_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[LnSSaveResultCode.SAVE_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[LnSSaveResultCode.PARAMS_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[LnSSaveResultCode.SAVE_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[LnSSaveResultCode.QUANTITY_LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            c = iArr3;
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fetchFrameExtractor] cannot find current presentation view.";
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("[hideLnSResultView] reason="), this.$reason, ' ');
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onViewCreated] why is pagerSection null, no config? CHECK CODE!";
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.pagemanagement.a $pageOperation;
        final /* synthetic */ boolean $shouldFreeze;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar, boolean z) {
            super(0);
            this.$pageOperation = aVar;
            this.$shouldFreeze = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestFreezePhoto], pageOperation=" + this.$pageOperation + ", shouldFreeze=" + this.$shouldFreeze;
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14405a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14405a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14405a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14405a;
        }

        public final int hashCode() {
            return this.f14405a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14405a.invoke(obj);
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ float $curAlpha;
        final /* synthetic */ String $from;
        final /* synthetic */ float $targetAlpha;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, float f, float f2) {
            super(0);
            this.$from = str;
            this.$curAlpha = f;
            this.$targetAlpha = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(this.$from);
            sb.append("> curAlpha=");
            sb.append(this.$curAlpha);
            sb.append(" < targetAlpha=");
            return j61.a(sb, this.$targetAlpha, ", need effect anim.");
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLnSActionMenuPresentLocation] post for one more try for repositioning menu, cause curPageContentRect is empty";
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLnSActionMenuPresentLocation] dismiss lnsActionMenu";
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLnSActionMenuPresentLocation] reposition menu fail, cause imageMatrix is null";
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLnSActionMenuPresentLocation] reposition menu fail, cause cannot find containerView for photoOverlay!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoLnSSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.e = new nxf(aoj, this);
    }

    public static final void b0(PhotoLnSSection photoLnSSection) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Boolean bool;
        long j2 = photoLnSSection.D().K().i;
        kg8 kg8 = kg8.f6299a;
        long currentTimeMillis = System.currentTimeMillis() - j2;
        if (currentTimeMillis < D) {
            kg8.i("PhotoLnSSection", new e0g(currentTimeMillis), 2);
            return;
        }
        yrb value = photoLnSSection.D().K().m.getValue();
        if (value != null) {
            ppb ppb = value.g.b;
            if (ppb != null) {
                bool = Boolean.valueOf(ppb.b(value.f));
            } else {
                bool = null;
            }
            z = Intrinsics.areEqual(bool, Boolean.FALSE);
        } else {
            z = false;
        }
        vnm vnm = vnm.f11351a;
        if (z) {
            kg8.P("PhotoLnSSection", null, f0g.INSTANCE, 2);
            h2h g0 = photoLnSSection.g0();
            g0.getClass();
            Intrinsics.checkNotNullParameter("no_tap_subject", "lnsResult");
            w5i w5i = g0.d;
            w5i.getClass();
            Intrinsics.checkNotNullParameter("no_tap_subject", "lnsResult");
            LiftShiftProductTracker liftShiftProductTracker = w5i.d;
            liftShiftProductTracker.getClass();
            Intrinsics.checkNotNullParameter("no_tap_subject", "lnsResult");
            if (bi8.G()) {
                kg8.i("LiftShiftProductTracker", new bnb(currentTimeMillis, "no_tap_subject"), 2);
            }
            PhotoItemViewData d2 = liftShiftProductTracker.d();
            if (d2 == null || (str5 = d2.f) == null) {
                str4 = "";
            } else {
                str4 = str5;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new cnb(liftShiftProductTracker, str4, liftShiftProductTracker.c(), "no_tap_subject", currentTimeMillis, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(photoLnSSection.D().K().q.getValue(), Boolean.TRUE)) {
            str = "success";
        } else {
            str = TrackHelper.KEY_CANCEL;
        }
        h2h g02 = photoLnSSection.g0();
        g02.getClass();
        Intrinsics.checkNotNullParameter(str, "lnsResult");
        w5i w5i2 = g02.d;
        w5i2.getClass();
        Intrinsics.checkNotNullParameter(str, "lnsResult");
        LiftShiftProductTracker liftShiftProductTracker2 = w5i2.d;
        liftShiftProductTracker2.getClass();
        Intrinsics.checkNotNullParameter(str, "lnsResult");
        if (bi8.G()) {
            kg8.i("LiftShiftProductTracker", new bnb(currentTimeMillis, str), 2);
        }
        PhotoItemViewData d3 = liftShiftProductTracker2.d();
        if (d3 == null || (str3 = d3.f) == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new cnb(liftShiftProductTracker2, str2, liftShiftProductTracker2.c(), str, currentTimeMillis, null), 3, null);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (bVar.f14055a.b() || bVar.b.b() || bVar.c.b() || bVar.d.b() || bVar.g.b() || bVar.e.b()) {
            D().K().m("onAppUiStateChanged");
            if (Intrinsics.areEqual(D().K().q.getValue(), Boolean.TRUE)) {
                g0().m(TrackHelper.KEY_CANCEL, d0().a());
            }
            h0("onAppUiStateChanged");
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z) {
        h0("onBackPressed");
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        d0().f11328a.a();
        rtb rtb = (rtb) this.d.getValue();
        if (rtb != null) {
            rtb.a(0);
        }
        COUISnackBar cOUISnackBar = this.f;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss();
        }
        this.f = null;
        tob tob = this.m;
        if (tob != null) {
            tob.a(0);
        }
        this.m = null;
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.p = null;
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.q = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        D().K().m("onPause");
        if (Intrinsics.areEqual(D().K().q.getValue(), Boolean.TRUE)) {
            g0().m(TrackHelper.KEY_CANCEL, d0().a());
        }
        D().K().k = null;
        h0("onPause");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.v = view;
        D().K().s.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.uzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                photoLnSSection.getClass();
                kg8.i("PhotoLnSSection", new oyf(z), 2);
                g0g g0g = photoLnSSection.A;
                ozf ozf = photoLnSSection.z;
                if (z) {
                    PhotoPagerSection e0 = photoLnSSection.e0();
                    if (e0 != null) {
                        e0.w0(ozf);
                    }
                    PhotoPagerSection e02 = photoLnSSection.e0();
                    if (e02 != null) {
                        e02.x0(g0g);
                        return;
                    }
                    return;
                }
                PhotoPagerSection e03 = photoLnSSection.e0();
                if (e03 != null) {
                    e03.F0(ozf);
                }
                PhotoPagerSection e04 = photoLnSSection.e0();
                if (e04 != null) {
                    e04.G0(g0g);
                }
            }
        }));
        D().K().m.observe(this, new f(new Function1<yrb, Unit>(this) { // from class: com.oplus.aiunit.vision.vzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(yrb yrb) {
                invoke(yrb);
                return Unit.INSTANCE;
            }

            public final void invoke(yrb yrb) {
                opb opb;
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                photoLnSSection.getClass();
                kg8.i("PhotoLnSSection", new iyf(yrb), 2);
                Activity activity = null;
                LnSDetectStatus lnSDetectStatus = (yrb == null || (opb = yrb.g) == null) ? null : opb.f8153a;
                int i3 = lnSDetectStatus == null ? -1 : PhotoLnSSection.a.f14404a[lnSDetectStatus.ordinal()];
                boolean z = true;
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    photoLnSSection.h0("lnSDetectStatus=" + lnSDetectStatus);
                } else if (i3 != 4) {
                    kg8.i("PhotoLnSSection", new nyf(yrb), 2);
                } else {
                    kg8.e("PhotoLnSSection", "[onLnSViewDataChanged] detect success, start collecting lns param", null);
                    osb osb = yrb.f;
                    Rect rect = yrb.e;
                    boolean z2 = photoLnSSection.w == 0;
                    boolean z3 = photoLnSSection.D().K().k != null;
                    PhotoItemViewData f2 = e7j.f(photoLnSSection.D().H());
                    boolean areEqual = Intrinsics.areEqual(yrb.c, f2 != null ? f2.c : null);
                    Boolean value = photoLnSSection.D().I().k.getValue();
                    Boolean bool = Boolean.TRUE;
                    boolean areEqual2 = Intrinsics.areEqual(value, bool);
                    boolean areEqual3 = Intrinsics.areEqual(photoLnSSection.D().I().l.getValue(), bool);
                    if (!areEqual || rect.isEmpty() || photoLnSSection.f0().c || !z2 || z3 || areEqual2 || areEqual3) {
                        z = false;
                    }
                    if (z) {
                        long currentTimeMillis = System.currentTimeMillis();
                        opb opb2 = yrb.g;
                        ppb ppb = opb2.b;
                        boolean b2 = ppb != null ? ppb.b(osb) : false;
                        kg8.i("PhotoLnSSection", new jyf(currentTimeMillis, b2, osb, rect), 2);
                        if (b2) {
                            Matrix matrix = yrb.d;
                            ppb ppb2 = opb2.b;
                            prb a2 = ppb2 != null ? ppb2.a(osb) : null;
                            opb opb3 = yrb.g;
                            int i4 = yrb.b;
                            Context B = photoLnSSection.B();
                            tkb tkb = new tkb(matrix, a2, opb3, rect, i4, osb, new WeakReference(B instanceof Activity ? (Activity) B : null));
                            b K = photoLnSSection.D().K();
                            K.getClass();
                            Intrinsics.checkNotNullParameter(tkb, "launchParams");
                            Job unused = BuildersKt__Builders_commonKt.launch$default(K, Dispatchers.getMain().getImmediate(), null, new o1g(K, tkb, null), 2, null);
                            b K2 = photoLnSSection.D().K();
                            long currentTimeMillis2 = System.currentTimeMillis() - photoLnSSection.D().K().i;
                            if (K2.j == 0) {
                                kg8.c("PhotoLnSViewModel", 3, new d2g(currentTimeMillis2));
                                K2.j = currentTimeMillis2;
                            }
                            Context P = photoLnSSection.f13946a.P();
                            if (P instanceof Activity) {
                                activity = (Activity) P;
                            }
                            if (activity != null) {
                                photoLnSSection.D().S().P(activity, false, "PhotoLnSSection DETECT_SUCCESS");
                            }
                            kg8.i("PhotoLnSSection", new kyf(yrb, tkb), 2);
                            return;
                        }
                        kg8.i("PhotoLnSSection", lyf.INSTANCE, 2);
                        photoLnSSection.h0("not hitTheSubject");
                        return;
                    }
                    kg8.c("PhotoLnSSection", 3, new myf(photoLnSSection, z2, z3, areEqual2, areEqual3));
                    photoLnSSection.h0("data changed");
                }
            }
        }));
        D().K().n.observe(this, new f(new Function1<tkb, Unit>(this) { // from class: com.oplus.aiunit.vision.wzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(tkb tkb) {
                invoke(tkb);
                return Unit.INSTANCE;
            }

            public final void invoke(tkb tkb) {
                LifecycleOwner lifecycleOwner;
                LifecycleCoroutineScope lifecycleScope;
                Intrinsics.checkNotNullParameter(tkb, "p0");
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                EffectState effectState = photoLnSSection.d0().f11328a.p;
                EffectState effectState2 = EffectState.HIDE;
                if (effectState != effectState2) {
                    Context B = photoLnSSection.B();
                    if (B == null) {
                        kg8.u("PhotoLnSSection", null, fyf.INSTANCE, 2);
                        return;
                    }
                    qch value = photoLnSSection.D().U().h.getValue();
                    if (value != null && value.g) {
                        kg8.P("PhotoLnSSection", null, gyf.INSTANCE, 2);
                        return;
                    }
                    if (photoLnSSection.D().K().k != null) {
                        kg8.P("PhotoLnSSection", null, hyf.INSTANCE, 2);
                        return;
                    }
                    VibratorUtils.e(B, VibratorUtils.EffectType.VIBRATE_TYPE_CUSTOMIZED_WEAK, false);
                    MutableLiveData<Boolean> mutableLiveData = photoLnSSection.D().K().q;
                    Boolean bool = Boolean.TRUE;
                    bd2.g(mutableLiveData, bool);
                    PhotoPagerSection e0 = photoLnSSection.e0();
                    if (e0 != null) {
                        e0.B0("showLnSResultView", false);
                    }
                    boolean z = !Intrinsics.areEqual(photoLnSSection.D().M().e.getValue(), bool);
                    kg8.i("PhotoLnSSection", gzf.INSTANCE, 2);
                    photoLnSSection.f0().h = new jxf(B, tkb, photoLnSSection.D(), new hzf(photoLnSSection, tkb), new izf(photoLnSSection), new jzf(photoLnSSection), new kzf(photoLnSSection, B, tkb), new lzf(photoLnSSection), new mzf(photoLnSSection, tkb));
                    vmb d0 = photoLnSSection.d0();
                    d0.getClass();
                    vij vij = photoLnSSection.u;
                    Intrinsics.checkNotNullParameter(vij, "subjectSelectStateChangeListener");
                    rqb rqb = d0.f11328a;
                    rqb.getClass();
                    Intrinsics.checkNotNullParameter(vij, "subjectSelectStateChangeListener");
                    rqb.w = vij;
                    vmb d02 = photoLnSSection.d0();
                    lxf lxf = new lxf(photoLnSSection, null);
                    d02.getClass();
                    Intrinsics.checkNotNullParameter(tkb, "launchParams");
                    Intrinsics.checkNotNullParameter(lxf, "responseCallback");
                    rqb rqb2 = d02.f11328a;
                    rqb2.getClass();
                    Intrinsics.checkNotNullParameter(tkb, "launchParams");
                    Intrinsics.checkNotNullParameter(lxf, "responseCallback");
                    kg8.i("LnSEffectImpl_Domestic", new crb(rqb2), 2);
                    EffectState effectState3 = rqb2.p;
                    if (effectState3 == effectState2 || effectState3 == EffectState.UNINIT) {
                        kg8.P("LnSEffectImpl_Domestic", null, drb.INSTANCE, 2);
                        lxf.a(false);
                        return;
                    }
                    rqb2.u = lxf;
                    if (effectState3 == EffectState.INIT_FINISHED) {
                        rqb2.i(tkb, z);
                        return;
                    }
                    VFXTextureView vFXTextureView = rqb2.f9577a;
                    if (vFXTextureView == null || (lifecycleOwner = ViewTreeLifecycleOwner.get(vFXTextureView)) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                        kg8.K("LnSEffectImpl_Domestic", "[show] lnsVFXView is null or detached", null);
                        lxf.a(false);
                        return;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new erb(rqb2, lxf, lifecycleScope, tkb, z, null), 2, null);
                }
            }
        }));
        D().K().u.observe(this, new f(new Function1<mrb, Unit>(this) { // from class: com.oplus.aiunit.vision.xzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(mrb mrb) {
                invoke(mrb);
                return Unit.INSTANCE;
            }

            public final void invoke(mrb mrb) {
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                photoLnSSection.getClass();
                if (mrb != null) {
                    int i3 = PhotoLnSSection.a.b[mrb.f7298a.ordinal()];
                    LnSSaveResultCode lnSSaveResultCode = mrb.c;
                    if (i3 != 1) {
                        cla<PageArch, PageViewModel> cla = photoLnSSection.f13946a;
                        if (i3 == 2) {
                            int i4 = PhotoLnSSection.a.c[lnSSaveResultCode.ordinal()];
                            if (i4 == 1) {
                                kim.g(R$string.photopage_lns_not_enough_storage_space_to_share);
                            } else if (i4 == 2 || i4 == 3) {
                                kim.g(R$string.photopage_lns_result_share_fail);
                                kg8.u("PhotoLnSSection", null, new vyf(mrb), 2);
                            } else if (i4 == 4) {
                                PhotoMenuControlViewModel.v(((PhotoViewModel) cla.B0()).L(), R$id.action_lns_result_menu, false, BundleKt.bundleOf(TuplesKt.to("key_menu_unlock_screen", Boolean.TRUE)), 2);
                            }
                        } else if (i3 == 3) {
                            int i5 = PhotoLnSSection.a.c[lnSSaveResultCode.ordinal()];
                            if (i5 == 1) {
                                kim.g(R$string.photopage_lns_not_enough_storage_space_to_copy);
                            } else if (i5 == 2 || i5 == 3) {
                                kim.g(R$string.photopage_lns_result_copy_fail);
                                kg8.u("PhotoLnSSection", null, new byf(mrb), 2);
                            } else if (i5 == 4) {
                                PhotoMenuControlViewModel.v(((PhotoViewModel) cla.B0()).L(), R$id.action_lns_result_menu, false, null, 6);
                            }
                        } else if (i3 == 4) {
                            int i6 = PhotoLnSSection.a.c[lnSSaveResultCode.ordinal()];
                            if (i6 == 1) {
                                kim.g(R$string.photopage_lns_not_enough_storage_space_to_save);
                                kg8.u("PhotoLnSSection", null, wyf.INSTANCE, 2);
                            } else if (i6 == 2) {
                                kim.g(com.oplus.gallery.basebiz.R$string.common_saving_failure);
                                kg8.u("PhotoLnSSection", null, new zyf(mrb), 2);
                            } else if (i6 == 3) {
                                kim.g(R$string.photopage_lns_photo_limitation_remind);
                                kg8.u("PhotoLnSSection", null, yyf.INSTANCE, 2);
                            } else if (i6 == 4) {
                                kim.c(R$string.photopage_lns_save_sticker_success);
                            } else if (i6 == 5) {
                                kim.g(R$string.photopage_lns_sticker_total_num_upper_limit_remind);
                                kg8.u("PhotoLnSSection", null, xyf.INSTANCE, 2);
                            }
                        }
                    } else {
                        int i7 = PhotoLnSSection.a.c[lnSSaveResultCode.ordinal()];
                        if (i7 == 1) {
                            kim.g(R$string.photopage_lns_not_enough_storage_space_to_save);
                            kg8.u("PhotoLnSSection", null, syf.INSTANCE, 2);
                        } else if (i7 == 2 || i7 == 3) {
                            kim.g(com.oplus.gallery.basebiz.R$string.common_saving_failure);
                            kg8.u("PhotoLnSSection", null, new tyf(mrb), 2);
                        } else if (i7 == 4) {
                            View view2 = photoLnSSection.v;
                            if (view2 != null) {
                                COUISnackBar cOUISnackBar = photoLnSSection.f;
                                if (cOUISnackBar != null) {
                                    cOUISnackBar.setOnAction((String) null, (View.OnClickListener) null);
                                }
                                COUISnackBar cOUISnackBar2 = photoLnSSection.f;
                                if (cOUISnackBar2 != null) {
                                    cOUISnackBar2.dismiss();
                                }
                                COUISnackBar make = COUISnackBar.make(view2, (String) photoLnSSection.i.getValue(), 2000, ((Number) photoLnSSection.g.getValue()).intValue());
                                make.setOnAction(com.oplus.gallery.basebiz.R$string.common_view, photoLnSSection.e);
                                make.show();
                                photoLnSSection.f = make;
                                return;
                            }
                            kg8.u("PhotoLnSSection", null, uyf.INSTANCE, 2);
                        }
                    }
                }
            }
        }));
        D().K().t.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.yzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                int i2 = PhotoLnSSection.F;
                ((PhotoLnSSection) this.receiver).j0(z);
            }
        }));
        D().K().l.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.zzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Unit unit;
                int i2 = PhotoLnSSection.F;
                rtb rtb = (rtb) ((PhotoLnSSection) this.receiver).d.getValue();
                if (rtb != null) {
                    kg8.i("PhotoLnSSection", new zxf(z), 2);
                    if (z) {
                        rtb.e(0);
                    } else {
                        rtb.a(0);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.P("PhotoLnSSection", null, ayf.INSTANCE, 2);
                }
            }
        }));
        D().K().o.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.a0g
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                if (z) {
                    Boolean value = photoLnSSection.D().M().e.getValue();
                    kg8.i("PhotoLnSSection", new dyf(value), 2);
                    if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
                        PhotoPageManagementViewModel.n(photoLnSSection.D().S(), true, null, 6);
                        h2h a0 = photoLnSSection.D().a0();
                        TriggerFuncOnLongPress triggerFuncOnLongPress = TriggerFuncOnLongPress.FUNC_LIFT_SHIFT;
                        a0.getClass();
                        Intrinsics.checkNotNullParameter(triggerFuncOnLongPress, "func");
                        a0.i = triggerFuncOnLongPress;
                        return;
                    }
                    photoLnSSection.k = BuildersKt__Builders_commonKt.launch$default(photoLnSSection.D().K(), null, null, new eyf(photoLnSSection, null), 3, null);
                    return;
                }
                photoLnSSection.getClass();
            }
        }));
        D().U().h.observe(this, new f(new Function1<qch, Unit>(this) { // from class: com.oplus.aiunit.vision.b0g
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qch qch) {
                invoke(qch);
                return Unit.INSTANCE;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
                if (r2.g == true) goto L_0x0012;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(com.oplus.aiunit.vision.qch r2) {
                /*
                    r1 = this;
                    java.lang.Object r1 = r1.receiver
                    com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection r1 = (com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection) r1
                    int r0 = com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection.F
                    r1.getClass()
                    if (r2 == 0) goto L_0x0011
                    boolean r2 = r2.g
                    r0 = 1
                    if (r2 != r0) goto L_0x0011
                    goto L_0x0012
                L_0x0011:
                    r0 = 0
                L_0x0012:
                    if (r0 == 0) goto L_0x0024
                    java.lang.Object r1 = r1.D()
                    com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r1
                    com.oplus.gallery.photo_page.viewmodel.liftandshift.b r1 = r1.K()
                    java.lang.String r2 = "the video is playing"
                    r1.m(r2)
                L_0x0024:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b0g.invoke(com.oplus.aiunit.vision.qch):void");
            }
        }));
        D().K().r.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.c0g
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                int i2 = PhotoLnSSection.F;
                if (z) {
                    photoLnSSection.h0("onShouldInterceptLnsView");
                } else {
                    photoLnSSection.getClass();
                }
            }
        }));
        D().K().v.observe(this, new f(new Function1<Float, Unit>(this) { // from class: com.oplus.aiunit.vision.tzf
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f2) {
                invoke(f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f2) {
                View view2;
                PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.receiver;
                kxf kxf = photoLnSSection.l;
                float alpha = (kxf == null || (view2 = kxf.f6512a) == null) ? 0.0f : view2.getAlpha();
                kg8.i("PhotoLnSSection", new cyf(alpha, f2), 2);
                if (alpha == f2) {
                    kg8.K("PhotoLnSSection", "<onEffectTargetAlphaChanged> curAlpha=targetAlpha <targetAlpha> no need animator. targetAlpha is:" + f2, null);
                    return;
                }
                ValueAnimator valueAnimator = photoLnSSection.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration((long) (Math.abs(f2 - alpha) * ((float) 300)));
                ofFloat.setInterpolator(new COUIEaseInterpolator());
                ofFloat.addUpdateListener(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0064: INVOKE  
                      (r1v5 'ofFloat' android.animation.ValueAnimator)
                      (wrap: com.oplus.aiunit.vision.mxf : 0x0061: CONSTRUCTOR  (r2v6 com.oplus.aiunit.vision.mxf A[REMOVE]) = 
                      (r5v2 'photoLnSSection' com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection)
                      (r6v0 'f2' float)
                      (r0v1 'alpha' float)
                     call: com.oplus.aiunit.vision.mxf.<init>(com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection, float, float):void type: CONSTRUCTOR)
                     type: VIRTUAL call: android.animation.ValueAnimator.addUpdateListener(android.animation.ValueAnimator$AnimatorUpdateListener):void in method: com.oplus.aiunit.vision.tzf.invoke(float):void, file: classes9.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.mxf, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 19 more
                    */
                /*
                    this = this;
                    java.lang.Object r5 = r5.receiver
                    com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection r5 = (com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection) r5
                    com.oplus.aiunit.vision.kxf r0 = r5.l
                    if (r0 == 0) goto L_0x0011
                    android.view.View r0 = r0.f6512a
                    if (r0 == 0) goto L_0x0011
                    float r0 = r0.getAlpha()
                    goto L_0x0012
                L_0x0011:
                    r0 = 0
                L_0x0012:
                    com.oplus.aiunit.vision.cyf r1 = new com.oplus.aiunit.vision.cyf
                    r1.<init>(r0, r6)
                    java.lang.String r2 = "PhotoLnSSection"
                    r3 = 2
                    com.oplus.aiunit.vision.kg8.i(r2, r1, r3)
                    int r1 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                    if (r1 != 0) goto L_0x0023
                    r1 = 1
                    goto L_0x0024
                L_0x0023:
                    r1 = 0
                L_0x0024:
                    if (r1 == 0) goto L_0x0039
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    java.lang.String r0 = "<onEffectTargetAlphaChanged> curAlpha=targetAlpha <targetAlpha> no need animator. targetAlpha is:"
                    r5.<init>(r0)
                    r5.append(r6)
                    java.lang.String r5 = r5.toString()
                    r6 = 0
                    com.oplus.aiunit.vision.kg8.K(r2, r5, r6)
                    goto L_0x006c
                L_0x0039:
                    android.animation.ValueAnimator r1 = r5.r
                    if (r1 == 0) goto L_0x0040
                    r1.cancel()
                L_0x0040:
                    float[] r1 = new float[r3]
                    r1 = {x006e: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
                    android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
                    float r2 = r6 - r0
                    float r2 = java.lang.Math.abs(r2)
                    r3 = 300(0x12c, double:1.48E-321)
                    float r3 = (float) r3
                    float r2 = r2 * r3
                    long r2 = (long) r2
                    r1.setDuration(r2)
                    com.coui.appcompat.animation.COUIEaseInterpolator r2 = new com.coui.appcompat.animation.COUIEaseInterpolator
                    r2.<init>()
                    r1.setInterpolator(r2)
                    com.oplus.aiunit.vision.mxf r2 = new com.oplus.aiunit.vision.mxf
                    r2.<init>(r5, r6, r0)
                    r1.addUpdateListener(r2)
                    r1.start()
                    r5.r = r1
                L_0x006c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tzf.invoke(float):void");
            }
        }));
        PhotoPagerSection e0 = e0();
        if (e0 != null) {
            e0.t0(this.B);
            e0.u0(this.x);
            e0.c0(this.C);
            return;
        }
        kg8.u("PhotoLnSSection", null, d.INSTANCE, 2);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        PhotoPagerSection e0 = e0();
        if (e0 != null) {
            e0.C0(this.B);
            e0.F0(this.z);
            e0.G0(this.A);
            e0.D0(this.x);
            e0.y0(this.C);
        }
    }

    public final void c0(Function1<? super isb, Unit> function1) {
        Unit unit;
        View h0;
        PhotoPagerSection e0 = e0();
        if (e0 == null || (h0 = e0.h0()) == null) {
            unit = null;
        } else {
            function1.invoke(new isb(D(), h0));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.P("PhotoLnSSection", null, b.INSTANCE, 2);
        }
    }

    public final vmb d0() {
        return (vmb) this.t.getValue();
    }

    public final PhotoPagerSection e0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final h0g f0() {
        return (h0g) this.y.getValue();
    }

    public final h2h g0() {
        return D().a0();
    }

    @MainThread
    public final void h0(String str) {
        float f2;
        kg8.i("PhotoLnSSection", new c(str), 2);
        d0().f11328a.w = null;
        tob tob = this.m;
        if (tob != null) {
            tob.a(0);
        }
        this.m = null;
        boolean z = true;
        this.o = true;
        com.oplus.gallery.photo_page.viewmodel.liftandshift.b K = D().K();
        K.j = 0;
        bd2.g(K.q, Boolean.FALSE);
        PhotoPagerSection e0 = e0();
        if (e0 != null) {
            e0.B0("hideLnSResultView", true);
        }
        PhotoPagerSection e02 = e0();
        if (e02 != null) {
            e02.B = false;
        }
        if (D().K().k == null) {
            z = false;
        }
        if (!z) {
            h0g f0 = f0();
            f0.h = null;
            f0.m = false;
        }
        vmb d0 = d0();
        xrd xrd = new xrd(this);
        d0.getClass();
        Intrinsics.checkNotNullParameter(xrd, "endListener");
        rqb rqb = d0.f11328a;
        rqb.getClass();
        Intrinsics.checkNotNullParameter(xrd, "endListener");
        kg8.i("LnSEffectImpl_Domestic", new oqb(rqb), 2);
        ArrayList<RectF> arrayList = rqb.c;
        if (arrayList != null) {
            arrayList.clear();
        }
        rqb.f.clear();
        rqb.r = null;
        rqb.u = null;
        if (rqb.p == EffectState.SHOW) {
            VFXTextureView vFXTextureView = rqb.f9577a;
            if (vFXTextureView != null) {
                f2 = vFXTextureView.getAlpha();
            } else {
                f2 = 0.0f;
            }
            rqb.g(rqb.g, 400);
            rqb.g(rqb.h, 400);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.setDuration(400L);
            ofFloat.setInterpolator(new COUIEaseInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(f2) { // from class: com.oplus.aiunit.vision.ypb
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    rqb rqb2 = rqb.this;
                    Intrinsics.checkNotNullParameter(rqb2, "this$0");
                    Intrinsics.checkNotNullParameter(valueAnimator, "it");
                    VFXTextureView vFXTextureView2 = rqb2.f9577a;
                    if (vFXTextureView2 != null) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        vFXTextureView2.setAlpha(((Float) animatedValue).floatValue() * this.b);
                    }
                }
            });
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new qqb(rqb, xrd));
            ofFloat.start();
            rqb.o = ofFloat;
        } else {
            rqb.b();
            xrd.a();
        }
        rqb.p = EffectState.HIDE;
        g0().d.d.b = false;
    }

    public final boolean i0() {
        int i2;
        opb opb;
        ppb ppb;
        List<prb> list;
        yrb value = D().K().m.getValue();
        if (value == null || (opb = value.g) == null || (ppb = opb.b) == null || (list = ppb.f8597a) == null) {
            i2 = 0;
        } else {
            i2 = list.size();
        }
        ArrayList a2 = d0().a();
        if (i2 <= 1 || a2.size() >= i2) {
            return false;
        }
        return true;
    }

    public final void j0(boolean z) {
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar;
        if (z) {
            aVar = a.i.b;
        } else {
            aVar = a.h.b;
        }
        kg8.i("PhotoLnSSection", new e(aVar, z), 2);
        PhotoPageManagementViewModel.K(D().S(), aVar, "operator_token_photo_lns_drag");
    }

    public final void k0(String str, Function0<Unit> function0) {
        float f2;
        View view;
        kxf kxf = this.l;
        if (kxf == null || (view = kxf.f6512a) == null) {
            f2 = 0.0f;
        } else {
            f2 = view.getAlpha();
        }
        if (f2 < 1.0f) {
            kg8.i("PhotoLnSSection", new g(str, f2, 1.0f), 2);
            function0.invoke();
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b K = D().K();
            K.getClass();
            Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
            kg8.c("PhotoLnSViewModel", 3, new s1g(1.0f, str));
            bd2.f(K.v, Float.valueOf(1.0f));
        }
    }

    public final void l0() {
        View view;
        Matrix matrix;
        boolean z;
        Menu menu;
        kxf kxf = this.l;
        if (kxf == null || (view = kxf.f6512a) == null) {
            kg8.u("PhotoLnSSection", null, k.INSTANCE, 2);
            return;
        }
        yrb value = D().K().m.getValue();
        if (value == null || (matrix = value.d) == null) {
            kg8.u("PhotoLnSSection", null, j.INSTANCE, 2);
            return;
        }
        ArrayList a2 = d0().a();
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.isEmpty()) {
            view.post(new ijl(this, 3));
        } else if (a2.isEmpty()) {
            kg8.i("PhotoLnSSection", i.INSTANCE, 2);
            tob tob = this.m;
            if (tob != null) {
                tob.a(200);
            }
        } else {
            D().K().getClass();
            Rect j2 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.j(a2, matrix);
            tob tob2 = this.m;
            if (tob2 != null) {
                if (tob2.e != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    boolean i0 = i0();
                    ActionMode actionMode = tob2.e;
                    if (actionMode != null) {
                        menu = actionMode.getMenu();
                    } else {
                        menu = null;
                    }
                    tob2.d(menu, i0);
                    Intrinsics.checkNotNullParameter(rect, "currentPageContentRect");
                    Intrinsics.checkNotNullParameter(j2, "curSelectedSubsContentRect");
                    if (j2.isEmpty()) {
                        kg8.u("LnSActionMenu", null, new wob(j2), 2);
                        return;
                    }
                    tob2.c.set(rect);
                    tob2.d.set(j2);
                    ActionMode actionMode2 = tob2.e;
                    if (actionMode2 != null) {
                        actionMode2.hide(0);
                        actionMode2.invalidateContentRect();
                        return;
                    }
                    kg8.u("LnSActionMenu", null, xob.INSTANCE, 2);
                    return;
                }
                tob2.c(rect, j2, i0());
                return;
            }
            tob tob3 = new tob(view, this.s);
            tob3.c(rect, j2, i0());
            this.m = tob3;
        }
    }
}
