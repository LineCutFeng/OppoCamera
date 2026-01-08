package com.oplus.gallery.photo_page.ui.section.details;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;
import androidx.core.util.Pools;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.c5b;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.d5b;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.gqf;
import com.oplus.aiunit.vision.h9c;
import com.oplus.aiunit.vision.hqf;
import com.oplus.aiunit.vision.hvg;
import com.oplus.aiunit.vision.i9c;
import com.oplus.aiunit.vision.ioe;
import com.oplus.aiunit.vision.ivg;
import com.oplus.aiunit.vision.j9c;
import com.oplus.aiunit.vision.jqf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kqf;
import com.oplus.aiunit.vision.lim;
import com.oplus.aiunit.vision.lj5;
import com.oplus.aiunit.vision.lpf;
import com.oplus.aiunit.vision.lqf;
import com.oplus.aiunit.vision.mqf;
import com.oplus.aiunit.vision.nim;
import com.oplus.aiunit.vision.npg;
import com.oplus.aiunit.vision.nqf;
import com.oplus.aiunit.vision.oe5;
import com.oplus.aiunit.vision.oqf;
import com.oplus.aiunit.vision.pe5;
import com.oplus.aiunit.vision.pqf;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.ql2;
import com.oplus.aiunit.vision.qqf;
import com.oplus.aiunit.vision.re5;
import com.oplus.aiunit.vision.rqf;
import com.oplus.aiunit.vision.sc8;
import com.oplus.aiunit.vision.se5;
import com.oplus.aiunit.vision.sqf;
import com.oplus.aiunit.vision.tc8;
import com.oplus.aiunit.vision.tqf;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.une;
import com.oplus.aiunit.vision.uqf;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.ve5;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vqf;
import com.oplus.aiunit.vision.we5;
import com.oplus.aiunit.vision.wqf;
import com.oplus.aiunit.vision.xmf;
import com.oplus.aiunit.vision.xqf;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.yug;
import com.oplus.aiunit.vision.ze5;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoDetailsPanelSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsPanelSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsPanelSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsPanelSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsPanelSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,413:1\n127#2:414\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsPanelSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsPanelSection\n*L\n77#1:414\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsPanelSection extends AbstractPhotoSection {
    public AlertDialog i;
    public int k;
    public int l;
    public Integer m;
    public AVController.LoadingState n;
    public final Lazy q;
    public final List<b.e> d = CollectionsKt.listOf(new b.e(lpf.class, new oqf(this), new pqf(this)));
    public final hqf e = new hqf(this, 0);
    public final rqf f = new rqf(this);
    public final qqf g = new qqf(this);
    public final mqf h = new mqf(this);
    public final Lazy j = LazyKt.lazy(new jqf(this));
    public int o = -1;
    public final Lazy p = LazyKt.lazy(new lqf(this));

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;
        final /* synthetic */ qch $info;
        final /* synthetic */ boolean $isPrepared;
        final /* synthetic */ PhotoDetailsPanelSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, boolean z, qch qch, PhotoDetailsPanelSection photoDetailsPanelSection) {
            super(0);
            this.$from = str;
            this.$isPrepared = z;
            this.$info = qch;
            this.this$0 = photoDetailsPanelSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<fireOnVideoPreparedIfNeeded> from=");
            sb.append(this.$from);
            sb.append(" isPrepared=");
            sb.append(this.$isPrepared);
            sb.append(" playbackState=");
            qch qch = this.$info;
            AVController.LoadingState loadingState = null;
            sb.append(qch != null ? qch.s : null);
            sb.append("\nlastPlayedPlayerToken=");
            sb.append(this.this$0.m);
            sb.append(" playerToken=");
            qch qch2 = this.$info;
            sb.append(qch2 != null ? Integer.valueOf(qch2.e) : null);
            sb.append(" \nlastLoadingState=");
            sb.append(this.this$0.n);
            sb.append(" loadingState=");
            qch qch3 = this.$info;
            if (qch3 != null) {
                loadingState = qch3.p;
            }
            sb.append(loadingState);
            sb.append(" \nidledSlot=");
            sb.append(this.this$0.o);
            sb.append(" currentFocus=");
            sb.append(this.this$0.W());
            sb.append(" \nisInDetailsMode=");
            sb.append(this.this$0.g0());
            sb.append(" transitionStatus=");
            sb.append(PhotoDetailsPanelSection.c0(this.this$0).I().n.getValue());
            return sb.toString();
        }
    }

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $config;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AppUiResponder.b bVar) {
            super(0);
            this.$config = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAppUiStateChanged] config = " + this.$config;
        }
    }

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14358a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14358a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14358a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14358a;
        }

        public final int hashCode() {
            return this.f14358a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14358a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoDetailsPanelSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.q = LazyKt.lazy(new nqf(aoj));
    }

    public static final void a0(PhotoDetailsPanelSection photoDetailsPanelSection) {
        boolean z;
        Pair pair;
        PhotoItemViewData a2;
        PhotoPagerSection f0 = photoDetailsPanelSection.f0();
        if (f0 == null || f0.e0(photoDetailsPanelSection.W()) == null) {
            kg8.H("PhotoDetailsPanelSection", 3, kqf.INSTANCE);
            return;
        }
        re5 e0 = photoDetailsPanelSection.e0();
        j9c j9c = (j9c) e0.d.getValue();
        int b2 = e0.b();
        j9c.getClass();
        kg8.e("MapWindowFocusManager", "focusChange this " + j9c + " inputFocus " + b2 + ", lastFocusIndex " + j9c.b + " START", null);
        int i = j9c.b;
        boolean z2 = true;
        if (b2 != i) {
            z = true;
        } else {
            z = false;
        }
        if (i == -1) {
            kg8.e("MapWindowFocusManager", "focusChange this " + j9c + " first change, return 2 empty list", null);
            j9c.b = b2;
            pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        } else if (z) {
            int i2 = j9c.f5812a;
            int i3 = j9c.c;
            IntRange b3 = j9c.b(i, i2, i3);
            IntRange b4 = j9c.b(b2, i2, i3);
            List<IntRange> a3 = j9c.a(b3, b4);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a3, 10));
            for (IntRange intRange : a3) {
                arrayList.add(CollectionsKt.sortedWith(intRange, new h9c(b2)));
            }
            List flatten = CollectionsKt.flatten(arrayList);
            List<IntRange> a4 = j9c.a(b4, b3);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a4, 10));
            for (IntRange intRange2 : a4) {
                arrayList2.add(CollectionsKt.sortedWith(intRange2, new i9c(b2)));
            }
            List flatten2 = CollectionsKt.flatten(arrayList2);
            kg8.e("MapWindowFocusManager", "focusChange this " + j9c + " end outWindowRanges " + flatten + ", inWindowRanges " + flatten2, null);
            j9c.b = b2;
            pair = new Pair(flatten, flatten2);
        } else {
            kg8.e("MapWindowFocusManager", "focusChange this " + j9c + " not changed, return empty ", null);
            j9c.b = b2;
            pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        List<Number> list = (List) pair.getFirst();
        e0.c = CollectionsKt.toMutableList((Collection) list);
        for (Number number : list) {
            int intValue = number.intValue();
            lpf a5 = e0.a(intValue);
            if (a5 != null) {
                a5.r(intValue, "notifyOverlayFocusChanged");
            }
        }
        for (Number number2 : (List) pair.getSecond()) {
            int intValue2 = number2.intValue();
            lpf a6 = e0.a(intValue2);
            if (a6 != null) {
                kg8.b("PhotoDetailsOverlay", 3, "processInMapWindow this " + a6 + " inputSlot " + intValue2 + ", overlaySlot " + a6.o());
                a6.h().k();
            }
        }
        e0.d(e0.b(), we5.INSTANCE);
        v2h i4 = e7j.i(photoDetailsPanelSection.D().H());
        if (i4 == null || (a2 = i4.a(photoDetailsPanelSection.W())) == null || !a2.n()) {
            z2 = false;
        }
        if (!z2) {
            photoDetailsPanelSection.m = null;
            photoDetailsPanelSection.n = null;
        } else if (photoDetailsPanelSection.o != photoDetailsPanelSection.W()) {
            photoDetailsPanelSection.m = null;
            photoDetailsPanelSection.d0(photoDetailsPanelSection.D().U().h.getValue(), "doOnFocusIdleRendered");
        }
        photoDetailsPanelSection.o = photoDetailsPanelSection.W();
    }

    public static final gqf b0(PhotoDetailsPanelSection photoDetailsPanelSection) {
        lpf a2 = photoDetailsPanelSection.e0().a(photoDetailsPanelSection.W());
        if (a2 != null) {
            return (gqf) a2.f.getValue();
        }
        return null;
    }

    public static final /* synthetic */ PhotoViewModel c0(PhotoDetailsPanelSection photoDetailsPanelSection) {
        return photoDetailsPanelSection.D();
    }

    public static void h0(PhotoDetailsPanelSection photoDetailsPanelSection, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = photoDetailsPanelSection.k;
        }
        if ((i3 & 2) != 0) {
            i2 = photoDetailsPanelSection.l;
        }
        if (i != photoDetailsPanelSection.k || i2 != photoDetailsPanelSection.l) {
            photoDetailsPanelSection.k = i;
            photoDetailsPanelSection.l = i2;
            re5 e0 = photoDetailsPanelSection.e0();
            e0.d(e0.b(), ve5.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        kg8.u("PhotoDetailsPanelSection", null, new b(bVar), 2);
        re5 e0 = e0();
        e0.getClass();
        Intrinsics.checkNotNullParameter(bVar, "config");
        ((ioe) e0.f.getValue()).c();
        e0.d(e0.b(), new se5(bVar));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        PhotoPagerSection f0 = f0();
        if (f0 != null) {
            f0.w0(this.f);
            qqf qqf = this.g;
            Intrinsics.checkNotNullParameter(qqf, "listener");
            synchronized (f0.m) {
                if (!f0.m.contains(qqf)) {
                    f0.m.add(qqf);
                }
                Unit unit = Unit.INSTANCE;
            }
            f0.u0(this.h);
        }
        u38.a((Flow) this.j.getValue(), this, (FlowCollector) this.p.getValue());
        D().I().l.observe(this, this.e);
        D().S().C.observe(this, new c(new sqf(this)));
        D().U().h.observe(this, new c(new tqf(this)));
        D().L().T.observe(this, new c(new uqf(this)));
        D().L().S.observe(this, new c(new vqf(this)));
        D().S().H.observe(this, new c(new wqf(this)));
        D().T().w.observe(this, new c(new xqf(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        re5 e0 = e0();
        e0.getClass();
        kg8.b("DetailOverlayManger", 3, "release");
        une une = (une) e0.b.getValue();
        une.c = new Pools.SynchronizedPool(une.f10898a);
        pe5 pe5 = (pe5) e0.e.getValue();
        int a2 = pe5.a();
        synchronized (pe5) {
            for (oe5 oe5 : pe5.b) {
                oe5.c();
                oe5.d();
            }
            pe5.b.clear();
            Unit unit = Unit.INSTANCE;
        }
        kg8.b("DetailMapPageManagerPool", 3, "clear this " + pe5 + " beforeSize " + a2 + ", after poolsize " + pe5.a());
        Iterator<Integer> it = re5.e(e0.b(), e7j.j(e0.f9392a.B0().H()), e0.c() / 2).iterator();
        while (it.hasNext()) {
            lpf a3 = e0.a(((IntIterator) it).nextInt());
            if (a3 != null) {
                a3.k().getClass();
                xmf xmf = a3.i;
                if (xmf != null) {
                    xmf.g = null;
                }
                a3.i = null;
                a3.t.set(-1);
                PhotoIntelliFuncComponent n = a3.n();
                if (n != null) {
                    d5b d5b = n.f14393a.B0().a0().d.f;
                    d5b.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new c5b(d5b, null), 3, null);
                    tc8 tc8 = n.d;
                    if (tc8 != null) {
                        AtomicBoolean atomicBoolean = tc8.c;
                        if (atomicBoolean.get()) {
                            kg8.c("FuncFadeAnimator", 3, sc8.INSTANCE);
                            atomicBoolean.set(false);
                            ConcurrentHashMap<String, COUISpringAnimation> concurrentHashMap = tc8.f.f7197a;
                            concurrentHashMap.forEach(new lim(nim.INSTANCE));
                            concurrentHashMap.clear();
                        }
                        tc8.f10287a = null;
                    }
                }
                a3.h().m();
            }
        }
        PhotoPagerSection f0 = f0();
        if (f0 != null) {
            f0.F0(this.f);
            qqf qqf = this.g;
            Intrinsics.checkNotNullParameter(qqf, "listener");
            synchronized (f0.m) {
                f0.m.remove(qqf);
            }
            f0.D0(this.h);
        }
        D().I().l.removeObserver(this.e);
        this.i = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean K() {
        boolean z;
        v2h v2h;
        if (!g0()) {
            return false;
        }
        lj5 value = D().H().g.getValue();
        if (value == null || (v2h = value.c) == null || v2h.f11076a.b != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            D().I().h(false, false);
            return false;
        }
        D().I().h(false, true);
        return true;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        PhotoIntelliFuncComponent n;
        boolean z;
        String str;
        lpf a2 = e0().a(W());
        if (a2 != null && (n = a2.n()) != null) {
            if (y11.f.e().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str2 = n.g;
            if (z) {
                kg8.G(3, str2, "exitTranslate, translate package is not exit");
                return;
            }
            kg8.b(str2, 3, "exitTranslate, do translate exit");
            Intent intent = new Intent("oplus.intent.action.GLOBAL_TRANSLATION_EXIT");
            intent.setPackage(y11.f.e());
            cla<PhotoFragment, PhotoViewModel> cla = n.f14393a;
            Context P = cla.P();
            if (P != null) {
                str = P.getPackageName();
            } else {
                str = null;
            }
            intent.putExtra("extra_from_package", str);
            Context P2 = cla.P();
            if (P2 != null) {
                P2.sendBroadcast(intent);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i, int i2, Intent intent) {
        PhotoIntelliFuncComponent n;
        lpf a2 = e0().a(W());
        if (a2 != null && (n = a2.n()) != null && i2 == -1) {
            n.e = null;
            n.b(false);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        re5 e0 = e0();
        e0.d(e0.b(), ze5.INSTANCE);
    }

    @Override // com.oplus.gallery.photo_page.ui.AbstractPhotoSection
    public final List<b.e> X() {
        return this.d;
    }

    public final void d0(qch qch, String str) {
        AVController.PlaybackState playbackState;
        boolean z;
        boolean z2;
        AVController.LoadingState loadingState;
        lpf a2;
        yug yug;
        d p;
        PhotoItemViewData invoke;
        int i;
        boolean z3;
        Double d;
        Integer num = null;
        if (qch != null) {
            playbackState = qch.s;
        } else {
            playbackState = null;
        }
        if (playbackState == AVController.PlaybackState.PREPARED) {
            z = true;
        } else {
            z = false;
        }
        if (bi8.f2380a) {
            z2 = ((Boolean) ci8.W2.getValue()).booleanValue();
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.c("PhotoDetailsPanelSection", 3, new a(str, z, qch, this));
        }
        if (z) {
            if (qch != null) {
                loadingState = qch.p;
            } else {
                loadingState = null;
            }
            AVController.LoadingState loadingState2 = AVController.LoadingState.LOADED;
            if (loadingState == loadingState2) {
                Integer num2 = this.m;
                int i2 = qch.e;
                if (num2 == null || num2.intValue() != i2 || this.n != loadingState2) {
                    if (!((!g0() && D().I().n.getValue() != DetailsPanelTransitionStatus.ExitStart) || (a2 = e0().a(W())) == null || (p = (yug = (yug) a2.o.getValue()).p()) == null || (invoke = yug.c.invoke()) == null)) {
                        if (p.c == null) {
                            i = 8;
                        } else {
                            i = p.f().getThumbnailVisibility();
                        }
                        if (i == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        kg8.c("PhotoSlotContract", 3, new hvg(p, z3, invoke.j()));
                        if (z3) {
                            p.r(0);
                            qch value = yug.q().U().h.getValue();
                            if (value != null) {
                                d = Double.valueOf(value.j);
                            } else {
                                d = null;
                            }
                            if (!Intrinsics.areEqual(d, 0.0d)) {
                                npg npg = yug.q().U().D;
                                npg.e.a(RangesKt.coerceIn(0L, 0L, npg.e.getDuration()), null);
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat.setDuration(300L);
                            ofFloat.setInterpolator(new COUIEaseInterpolator());
                            ofFloat.addUpdateListener(new ql2(p, 1));
                            Intrinsics.checkNotNull(ofFloat);
                            ofFloat.addListener(new ivg(p, yug));
                            ofFloat.start();
                            yug.j = ofFloat;
                        }
                    }
                    qch value2 = D().U().h.getValue();
                    if (value2 != null) {
                        num = Integer.valueOf(value2.e);
                    }
                    this.m = num;
                }
            }
        }
    }

    public final re5 e0() {
        return (re5) this.q.getValue();
    }

    public final PhotoPagerSection f0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final boolean g0() {
        return Intrinsics.areEqual(D().I().l.getValue(), Boolean.TRUE);
    }
}
