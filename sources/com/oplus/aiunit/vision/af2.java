package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.provider.Settings;
import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.o7l;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.hdr.MaskAnimationManager;
import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import com.oplus.gallery.framework.abilities.hardware.localhdr.LocalHdrDecision;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BrightenSessionManager.kt */
@SourceDebugExtension({"SMAP\nBrightenSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenSessionManager.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BrightenSessionManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n215#2,2:364\n215#2:369\n216#2:373\n766#3:366\n857#3,2:367\n766#3:370\n857#3,2:371\n1855#3,2:374\n1855#3,2:376\n1#4:378\n*S KotlinDebug\n*F\n+ 1 BrightenSessionManager.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BrightenSessionManager\n*L\n115#1:364,2\n133#1:369\n133#1:373\n123#1:366\n123#1:367,2\n134#1:370\n134#1:371,2\n215#1:374,2\n218#1:376,2\n*E\n"})
/* loaded from: classes9.dex */
public final class af2 implements xla, a6a {

    /* renamed from: a  reason: collision with root package name */
    public final m7a f1905a;
    public final com.oplus.gallery.framework.abilities.hardware.hdr.g d;
    public Job e;
    public Job f;
    public final Lazy b = LazyKt.lazy(e.INSTANCE);
    public final Lazy c = LazyKt.lazy(d.INSTANCE);
    public final Lazy g = LazyKt.lazy(b.INSTANCE);
    public final Lazy h = LazyKt.lazy(c.INSTANCE);

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1906a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[IScreen.BrightenScene.values().length];
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR_THUMBNAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_EXIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_EDITOR_PAGE_HDR_TRANSITION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IScreen.BrightenScene.PICTURE_EDITOR_PAGE_HDR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IScreen.BrightenScene.VIDEO_EDITOR_PAGE_ENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_DOLBY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IScreen.BrightenScene.EDITOR_PAGE_DOLBY_ENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[IScreen.BrightenScene.EDITOR_PAGE_DOLBY_EXIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f1906a = iArr;
            int[] iArr2 = new int[IScreen.EdrScene.values().length];
            try {
                iArr2[IScreen.EdrScene.IMAGE_EDR_ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[IScreen.EdrScene.IMAGE_EDR_EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            b = iArr2;
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int j = fo7.j("ro.display.brightness.dobly.enter.rate", -1);
            if (j == -1) {
                j = fo7.j("sys.oplus.multibrightness", 8160);
            }
            return Integer.valueOf(j);
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("ro.display.brightness.dobly.exit.rate", GalleryProvider.VERSION_1500));
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<ConcurrentHashMap<Integer, CopyOnWriteArrayList<com.oplus.gallery.framework.abilities.hardware.screen.hdr.a>>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<com.oplus.gallery.framework.abilities.hardware.screen.hdr.a>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<ConcurrentHashMap<Integer, CopyOnWriteArrayList<xe2>>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<xe2>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function2<IScreen.BrightenScene, Integer, List<? extends xe2>> {
        public f(Object obj) {
            super(2, obj, af2.class, "getBrightenSessionList", "getBrightenSessionList$hardwareability_opporealmeDeviceallDomesticApilevelallRelease(Lcom/oplus/gallery/framework/abilities/hardware/IScreen$BrightenScene;I)Ljava/util/List;", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends xe2> invoke(IScreen.BrightenScene brightenScene, Integer num) {
            return invoke(brightenScene, num.intValue());
        }

        public final List<xe2> invoke(IScreen.BrightenScene brightenScene, int i) {
            return ((af2) this.receiver).n(brightenScene, i);
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $rate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$rate = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrRate] key:dolby_dynamic_enter_rate, rate:" + this.$rate;
        }
    }

    /* compiled from: BrightenSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $rate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$rate = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrRate] key:dolby_dynamic_exit_rate, rate:" + this.$rate;
        }
    }

    public af2(m7a m7a) {
        this.f1905a = m7a;
        this.d = new com.oplus.gallery.framework.abilities.hardware.hdr.g(new f(this), this, m7a);
    }

    public static void r(Context context, IScreen.EdrScene edrScene, int i) {
        int i2 = a.b[edrScene.ordinal()];
        if (i2 == 1) {
            kg8.H("BrightenSessionManager", 3, new g(i));
            Settings.Secure.putInt(context.getContentResolver(), "dolby_dynamic_enter_rate", i);
        } else if (i2 == 2) {
            kg8.H("BrightenSessionManager", 3, new h(i));
            Settings.Secure.putInt(context.getContentResolver(), "dolby_dynamic_exit_rate", i);
        }
    }

    @Override // com.oplus.aiunit.vision.xla
    public final void a(xe2 xe2) {
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(xe2, "session");
        CopyOnWriteArrayList<xe2> copyOnWriteArrayList = q().get(Integer.valueOf(xe2.h));
        if (copyOnWriteArrayList != null) {
            if (copyOnWriteArrayList.remove(xe2)) {
                kg8.A("BrightenSessionManager", "Remove the session " + xe2 + " result " + this);
            }
            if (copyOnWriteArrayList.isEmpty()) {
                q().remove(Integer.valueOf(xe2.h));
                kg8.A("BrightenSessionManager", "No session in surface " + xe2.h + ", remove from the map.");
            }
        }
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        int i = g.a.f14158a[xe2.f12072a.ordinal()];
        boolean z = false;
        if (i == 1) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) gVar.c(xe2, false));
            if (multiBrightenAreaStateMachine != null) {
                multiBrightenAreaStateMachine.f(MultiBrightenAreaStateMachine.BrightenMessage.PREVIEW_ENTER_SESSION_CLOSE.getWhat(), xe2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("MultiBrightenAreaScheduler", "No state machine when session " + xe2 + " close.", null);
            }
        } else if (i == 2) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine2 = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) gVar.c(xe2, false));
            if (multiBrightenAreaStateMachine2 != null) {
                multiBrightenAreaStateMachine2.f(MultiBrightenAreaStateMachine.BrightenMessage.PREVIEW_EXIT_SESSION_CLOSE.getWhat(), xe2);
                o7l.c cVar = multiBrightenAreaStateMachine2.b;
                if (cVar != null) {
                    cVar.sendMessage(cVar.obtainMessage(-1, o7l.c.r));
                }
                ConcurrentHashMap<Integer, MultiBrightenAreaStateMachine> concurrentHashMap = gVar.d;
                int i2 = multiBrightenAreaStateMachine2.f;
                concurrentHashMap.remove(Integer.valueOf(i2));
                gVar.e.a(i2);
                gVar.b.g(i2, IBrightenSession.ChannelState.RESET);
                kg8.A("MultiBrightenAreaScheduler", "Session " + xe2 + " closed, need quit and remove the StateMachine");
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                kg8.o("MultiBrightenAreaScheduler", "Can't find StateMachine instance when session " + xe2 + " closed.", null);
            }
        } else if (i == 3 || i == 4) {
            synchronized (xe2.f) {
                if (xe2.e != -1) {
                    z = !xe2.g;
                }
            }
            if (z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new dbd(xe2, gVar, null), 2, null);
                return;
            }
            kg8.A("MultiBrightenAreaScheduler", "Ignore recycle the session index " + xe2);
        }
    }

    @Override // com.oplus.aiunit.vision.xla
    public final boolean b(xe2 xe2, SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        this.d.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        int i = xe2.e;
        if (i == -1) {
            kg8.o("MultiBrightenAreaScheduler", "Session " + xe2 + " index is invalid, ignore set mask image.", null);
        } else {
            SurfaceControl surfaceControl = xe2.c;
            if (surfaceControl != null) {
                boolean c2 = rx6.c(surfaceControl, transaction, bitmap, i, px6);
                kg8.A("MultiBrightenAreaScheduler", "setMaskImage result " + c2 + " by session " + xe2);
                return c2;
            }
            StringBuilder sb = new StringBuilder("SurfaceControl is null when set mask image with scene ");
            sb.append(xe2.f12072a);
            sb.append(" and index ");
            gf2.a(sb, xe2.e, "MultiBrightenAreaScheduler", null);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.xla
    public final void c(xe2 xe2, IBrightenSession.SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        int i = g.a.b[sessionEvent.ordinal()];
        if (i == 1) {
            List<MultiBrightenAreaStateMachine> c2 = gVar.c(xe2, false);
            if (c2.size() != 1) {
                kg8.o("MultiBrightenAreaScheduler", "Current StateMachine list size " + c2.size() + " is invalid when session " + xe2 + " receive event " + sessionEvent, null);
                return;
            }
            ((MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) c2)).f(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_START_PRESENT.getWhat(), xe2);
        } else if (i == 2) {
            List<MultiBrightenAreaStateMachine> c3 = gVar.c(xe2, false);
            if (c3.size() != 1) {
                kg8.o("MultiBrightenAreaScheduler", "Current StateMachine list size " + c3.size() + " is invalid when session " + xe2 + " receive event " + sessionEvent, null);
                return;
            }
            ((MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) c3)).f(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_STOP_PRESENT.getWhat(), xe2);
        }
    }

    @Override // com.oplus.aiunit.vision.xla
    public final void d(xe2 xe2) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        this.d.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        SurfaceControl.Transaction E0 = xe2.E0();
        px6.c cVar = px6.c.f8729a;
        Intrinsics.checkNotNullParameter(E0, "transaction");
        Intrinsics.checkNotNullParameter(cVar, "edrApplyMode");
        Intrinsics.checkNotNullParameter(E0, "transaction");
        Intrinsics.checkNotNullParameter(cVar, "edrApplyMode");
        vx6.a(cVar, E0, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.xla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(com.oplus.aiunit.vision.xe2 r8, com.oplus.aiunit.vision.ux6 r9, android.view.SurfaceControl.Transaction r10, com.oplus.aiunit.vision.px6 r11) {
        /*
        // Method dump skipped, instructions count: 374
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.af2.e(com.oplus.aiunit.vision.xe2, com.oplus.aiunit.vision.ux6, android.view.SurfaceControl$Transaction, com.oplus.aiunit.vision.px6):boolean");
    }

    @Override // com.oplus.aiunit.vision.xla
    public final boolean f(xe2 xe2, EdrFlags edrFlags) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(edrFlags, "edrFlag");
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(edrFlags, "edrFlags");
        if (xe2.e == -1) {
            kg8.o("MultiBrightenAreaScheduler", "Session " + xe2 + " index is invalid, ignore set edr flags.", null);
            return false;
        }
        Intrinsics.checkNotNullParameter(edrFlags, "edrFlags");
        if ((edrFlags.getFlags() & 256) == 256) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            MaskAnimationManager maskAnimationManager = (MaskAnimationManager) gVar.f.getValue();
            MaskAnimationManager.AnimationCloseReason animationCloseReason = MaskAnimationManager.AnimationCloseReason.HDR_BRIGHTEN_SWITCH_CLOSE;
            maskAnimationManager.getClass();
            Intrinsics.checkNotNullParameter(xe2, "session");
            Intrinsics.checkNotNullParameter(animationCloseReason, "closeReason");
            SurfaceControl surfaceControl = xe2.c;
            if (surfaceControl != null) {
                i = xzb.e(surfaceControl);
            } else {
                i = 0;
            }
            maskAnimationManager.a(i, xe2.e, animationCloseReason);
        }
        SurfaceControl surfaceControl2 = xe2.c;
        if (surfaceControl2 != null) {
            boolean a2 = rx6.a(surfaceControl2, xe2.E0(), edrFlags.getFlags(), px6.c.f8729a);
            kg8.A("MultiBrightenAreaScheduler", "Set edrFlags " + edrFlags.getFlags() + " result " + a2 + ", for session " + xe2);
            return a2;
        }
        kg8.o("MultiBrightenAreaScheduler", "surfaceControl instance is null when set onSetEdrFlags with session " + xe2 + ' ', null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.a6a
    public final void g(int i, IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        CopyOnWriteArrayList<com.oplus.gallery.framework.abilities.hardware.screen.hdr.a> copyOnWriteArrayList = p().get(Integer.valueOf(i));
        if (copyOnWriteArrayList != null) {
            for (com.oplus.gallery.framework.abilities.hardware.screen.hdr.a aVar : copyOnWriteArrayList) {
                aVar.p(channelState);
            }
        }
        for (xe2 xe2 : n(null, i)) {
            xe2.getClass();
            Intrinsics.checkNotNullParameter(channelState, "state");
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.a aVar2 = xe2.b;
            if (aVar2 != null) {
                aVar2.p(channelState);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xla
    public final void h(xe2 xe2, v4a v4a) {
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(xe2, "session");
        if (xe2.h == 0) {
            kg8.A("BrightenSessionManager", "Surface key is invalid when session " + xe2 + " opened, will not add.");
        } else {
            CopyOnWriteArrayList<xe2> copyOnWriteArrayList = q().get(Integer.valueOf(xe2.h));
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                q().put(Integer.valueOf(xe2.h), copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(xe2);
        }
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        com.oplus.gallery.framework.abilities.hardware.hdr.h hVar = new com.oplus.gallery.framework.abilities.hardware.hdr.h(xe2, gVar, v4a);
        int i = g.a.f14158a[xe2.f12072a.ordinal()];
        y41 y41 = y41.f12395a;
        Unit unit3 = null;
        if (i == 1) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new uad(xe2, gVar, hVar, null), 2, null);
        } else if (i == 2) {
            List<MultiBrightenAreaStateMachine> b2 = gVar.b(xe2.h, false);
            if (b2.isEmpty() || b2.size() > 1) {
                kg8.o("MultiBrightenAreaScheduler", "Current StateMachine for session " + xe2 + " size is " + b2.size() + " when open", null);
                return;
            }
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = (MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) b2);
            multiBrightenAreaStateMachine.getClass();
            Intrinsics.checkNotNullParameter(xe2, "originalSession");
            k7l c2 = multiBrightenAreaStateMachine.c();
            MultiBrightenAreaStateMachine.e eVar = multiBrightenAreaStateMachine.l;
            if (Intrinsics.areEqual(c2, eVar)) {
                xe2 xe22 = eVar.d;
                if (xe22 != null) {
                    xe2.c(xe22);
                    eVar.d = null;
                    kg8.A("MultiBrightenAreaStateMachine", "In previewEnterState, Inherit session " + xe2 + " from " + xe22);
                }
            } else {
                MultiBrightenAreaStateMachine.g gVar2 = multiBrightenAreaStateMachine.n;
                if (Intrinsics.areEqual(c2, gVar2)) {
                    xe2 xe23 = gVar2.d;
                    if (xe23 != null) {
                        xe2.c(xe23);
                        gVar2.d = null;
                        kg8.A("MultiBrightenAreaStateMachine", "In thumbnailState, inherit session " + xe2 + " from " + xe23);
                        unit3 = Unit.INSTANCE;
                    }
                    if (unit3 == null) {
                        kg8.A("MultiBrightenAreaStateMachine", "thumbnailState inherited session is null, will inherit nothing.");
                    }
                } else {
                    MultiBrightenAreaStateMachine.b bVar = multiBrightenAreaStateMachine.p;
                    if (Intrinsics.areEqual(c2, bVar)) {
                        xe2 xe24 = bVar.d;
                        if (xe24 != null) {
                            xe2.c(xe24);
                            bVar.d = null;
                            kg8.A("MultiBrightenAreaStateMachine", "In photoInvalidateState, inherit session " + xe2 + " from " + xe24);
                            unit3 = Unit.INSTANCE;
                        }
                        if (unit3 == null) {
                            kg8.A("MultiBrightenAreaStateMachine", "photoInvalidateState inherited session is null, will inherit nothing.");
                        }
                    } else {
                        MultiBrightenAreaStateMachine.d dVar = multiBrightenAreaStateMachine.o;
                        if (Intrinsics.areEqual(c2, dVar)) {
                            xe2 xe25 = dVar.d;
                            if (xe25 != null) {
                                xe2.c(xe25);
                                xe2.reset();
                                kg8.A("MultiBrightenAreaStateMachine", "In photoState, Inherit session " + xe2 + " from " + xe25);
                            } else {
                                xe2 xe26 = dVar.e;
                                if (xe26 != null) {
                                    xe2.c(xe26);
                                    kg8.A("MultiBrightenAreaStateMachine", "Current presented photo session is null inherit session " + xe2 + " from " + xe26);
                                    unit2 = Unit.INSTANCE;
                                } else {
                                    unit2 = null;
                                }
                                if (unit2 == null) {
                                    kg8.o("MultiBrightenAreaStateMachine", "Current presented photo session and inherit session are all null, inherit nothing.", null);
                                }
                            }
                        } else {
                            MultiBrightenAreaStateMachine.c cVar = multiBrightenAreaStateMachine.q;
                            if (Intrinsics.areEqual(c2, cVar)) {
                                xe2 xe27 = cVar.d;
                                if (xe27 != null) {
                                    xe2.c(xe27);
                                    kg8.A("MultiBrightenAreaStateMachine", "Inherit session " + xe2 + " from " + xe27);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                if (unit == null) {
                                    kg8.o("MultiBrightenAreaStateMachine", "Current photoRecycleSession is null, inherit nothing.", null);
                                }
                            } else {
                                kg8.o("MultiBrightenAreaStateMachine", "Current state is " + multiBrightenAreaStateMachine.c() + " and presented photo session and inherit session are all null, inherit nothing.", null);
                            }
                        }
                    }
                }
            }
            hVar.invoke();
        } else if (i == 4) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new vad(gVar, xe2, hVar, null), 2, null);
        } else if (i == 6 || i == 7) {
            xe2.e = 0;
            hVar.invoke();
        } else {
            hVar.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.xla
    public final boolean i(xe2 xe2, IHdrMetadataPack iHdrMetadataPack) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metadataPack");
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metadataPack");
        if (iHdrMetadataPack instanceof LHdrMetadataPack) {
            return ((LocalHdrDecision) gVar.g.getValue()).c(((LHdrMetadataPack) iHdrMetadataPack).getMetadata());
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.xla
    public final boolean j(xe2 xe2, SurfaceControl.Transaction transaction, v9c v9c, px6 px6) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(v9c, "animationData");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = this.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(v9c, "animationData");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        boolean z = false;
        if (xe2.e == -1) {
            kg8.o("MultiBrightenAreaScheduler", "Session " + xe2 + " index is invalid, ignore set mask image animated.", null);
            return false;
        }
        MaskAnimationManager maskAnimationManager = (MaskAnimationManager) gVar.f.getValue();
        maskAnimationManager.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(v9c, "animationData");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        SurfaceControl surfaceControl = xe2.c;
        if (surfaceControl == null) {
            return false;
        }
        int e2 = xzb.e(surfaceControl);
        Lazy lazy = maskAnimationManager.f14150a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(e2));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) lazy.getValue()).put(Integer.valueOf(e2), concurrentHashMap);
        }
        Intrinsics.checkNotNull(concurrentHashMap);
        int i = xe2.e;
        com.oplus.gallery.framework.abilities.hardware.hdr.d dVar = (com.oplus.gallery.framework.abilities.hardware.hdr.d) concurrentHashMap.get(Integer.valueOf(i));
        if (dVar != null) {
            dVar.a();
            maskAnimationManager.b(e2, i);
            dVar.e = null;
            kg8.c("MaskAnimationManager", 3, new w9c(e2, i));
        }
        com.oplus.gallery.framework.abilities.hardware.hdr.d dVar2 = new com.oplus.gallery.framework.abilities.hardware.hdr.d(v9c);
        concurrentHashMap.put(Integer.valueOf(i), dVar2);
        dVar2.e = new com.oplus.gallery.framework.abilities.hardware.hdr.f(surfaceControl, transaction, i, px6, maskAnimationManager, e2);
        ValueAnimator valueAnimator = dVar2.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            z = true;
        }
        if (z) {
            kg8.H("BlendBitmapAnimation", 3, b62.INSTANCE);
        } else {
            fw4.a(y41.f12395a, new c62(dVar2));
        }
        kg8.c("MaskAnimationManager", 3, new x9c(e2, i));
        return true;
    }

    @Override // com.oplus.aiunit.vision.xla
    public final void k(xe2 xe2, Size size, SurfaceControl.Transaction transaction, px6 px6) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        this.d.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        int i = xe2.e;
        if (i == -1) {
            kg8.o("MultiBrightenAreaScheduler", "Session " + xe2 + " index is invalid, ignore set content size.", null);
            return;
        }
        SurfaceControl surfaceControl = xe2.c;
        IScreen.BrightenScene brightenScene = xe2.f12072a;
        if (surfaceControl != null) {
            AttachedSurfaceControl attachedSurfaceControl = xe2.d;
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Intrinsics.checkNotNullParameter(size, "contentSize");
            Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
            qi8.b(bic.a("setContentSize_", i), new qx6(new Ref.BooleanRef(), surfaceControl, attachedSurfaceControl, transaction, size, i, px6));
            StringBuilder sb = new StringBuilder("set content size ");
            sb.append(size);
            sb.append(" with scene ");
            sb.append(brightenScene);
            sb.append(", index ");
            d3c.a(sb, xe2.e, "MultiBrightenAreaScheduler", null);
            return;
        }
        StringBuilder sb2 = new StringBuilder("SurfaceControl is null when set image size with scene ");
        sb2.append(brightenScene);
        sb2.append(" and index ");
        gf2.a(sb2, xe2.e, "MultiBrightenAreaScheduler", null);
    }

    @Override // com.oplus.aiunit.vision.xla
    public final boolean l(xe2 xe2, SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metaDataPack");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        this.d.getClass();
        Intrinsics.checkNotNullParameter(xe2, "session");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metadataPack");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        if (xe2.e == -1) {
            kg8.o("MultiBrightenAreaScheduler", "onSetMetadata, Session " + xe2 + " index is invalid, ignore set metadata.", null);
        } else {
            SurfaceControl surfaceControl = xe2.c;
            if (surfaceControl != null) {
                if (iHdrMetadataPack instanceof LHdrMetadataPack) {
                    byte[] metadata = ((LHdrMetadataPack) iHdrMetadataPack).getMetadata();
                    int i = xe2.e;
                    Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
                    Intrinsics.checkNotNullParameter(transaction, "transaction");
                    Intrinsics.checkNotNullParameter(metadata, TtmlNode.TAG_METADATA);
                    Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    qi8.b(bic.a("setMetaData_", i), new sx6(booleanRef, surfaceControl, transaction, metadata, i, px6));
                    bool = Boolean.valueOf(booleanRef.element);
                    kg8.A("MultiBrightenAreaScheduler", "onSetMetadata, result " + bool.booleanValue() + " by session " + xe2);
                } else if (iHdrMetadataPack instanceof UHdrMetadataPack) {
                    UltraHdrInfo metadata2 = ((UHdrMetadataPack) iHdrMetadataPack).getMetadata();
                    int i2 = xe2.e;
                    Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
                    Intrinsics.checkNotNullParameter(transaction, "transaction");
                    Intrinsics.checkNotNullParameter(metadata2, "ultraHdrInfo");
                    Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    qi8.b(bic.a("setUHdrInfo_", i2), new tx6(booleanRef2, surfaceControl, transaction, metadata2, i2, px6));
                    bool = Boolean.valueOf(booleanRef2.element);
                    kg8.A("MultiBrightenAreaScheduler", "setUHdrInfo, result " + bool.booleanValue() + " by session " + xe2);
                } else {
                    bool = null;
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            StringBuilder sb = new StringBuilder("SurfaceControl is null when set meta data with scene ");
            sb.append(xe2.f12072a);
            sb.append(" and index ");
            gf2.a(sb, xe2.e, "MultiBrightenAreaScheduler", null);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.xla
    public final IBrightenSession.ChannelState m(xe2 xe2) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        return this.d.a(xe2);
    }

    @VisibleForTesting(otherwise = 2)
    public final List<xe2> n(IScreen.BrightenScene brightenScene, int i) {
        boolean z;
        List<xe2> list;
        boolean z2;
        if (brightenScene == null && i == 0) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, CopyOnWriteArrayList<xe2>> entry : q().entrySet()) {
                arrayList.addAll(entry.getValue());
            }
            return arrayList;
        } else if (brightenScene != null && i != 0) {
            CopyOnWriteArrayList<xe2> copyOnWriteArrayList = q().get(Integer.valueOf(i));
            if (copyOnWriteArrayList == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (((xe2) obj).f12072a == brightenScene) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } else if (brightenScene == null && i != 0) {
            CopyOnWriteArrayList<xe2> copyOnWriteArrayList2 = q().get(Integer.valueOf(i));
            if (copyOnWriteArrayList2 == null || (list = CollectionsKt.toList(copyOnWriteArrayList2)) == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        } else if (brightenScene == null || i != 0) {
            return CollectionsKt.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry<Integer, CopyOnWriteArrayList<xe2>> entry2 : q().entrySet()) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : entry2.getValue()) {
                    if (((xe2) obj2).f12072a == brightenScene) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList4.add(obj2);
                    }
                }
                arrayList3.addAll(arrayList4);
            }
            return arrayList3;
        }
    }

    public final int o(IScreen.EdrScene edrScene) {
        Intrinsics.checkNotNullParameter(edrScene, "scene");
        int i = a.b[edrScene.ordinal()];
        if (i == 1) {
            return ((Number) this.g.getValue()).intValue();
        }
        if (i == 2) {
            return ((Number) this.h.getValue()).intValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<com.oplus.gallery.framework.abilities.hardware.screen.hdr.a>> p() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<xe2>> q() {
        return (ConcurrentHashMap) this.b.getValue();
    }
}
