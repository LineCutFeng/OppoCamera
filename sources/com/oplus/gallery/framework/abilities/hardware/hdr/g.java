package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.view.SurfaceControl;
import com.oplus.aiunit.vision.a6a;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.bbd;
import com.oplus.aiunit.vision.cbd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.rx6;
import com.oplus.aiunit.vision.xe2;
import com.oplus.aiunit.vision.ze2;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiBrightenAreaScheduler.kt */
@SourceDebugExtension({"SMAP\nMultiBrightenAreaScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaScheduler.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaScheduler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,751:1\n1855#2,2:752\n1855#2,2:754\n1855#2,2:756\n1855#2,2:758\n1855#2,2:760\n1855#2,2:762\n1855#2,2:764\n1855#2,2:766\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaScheduler.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaScheduler\n*L\n198#1:752,2\n204#1:754,2\n250#1:756,2\n256#1:758,2\n425#1:760,2\n492#1:762,2\n504#1:764,2\n517#1:766,2\n*E\n"})
/* loaded from: classes9.dex */
public final class g implements a6a {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<IScreen.BrightenScene, Integer, List<xe2>> f14157a;
    public final a6a b;
    public final m7a c;
    public final ConcurrentHashMap<Integer, MultiBrightenAreaStateMachine> d = new ConcurrentHashMap<>();
    public final ze2 e = new ze2();
    public final Lazy f = LazyKt.lazy(cbd.INSTANCE);
    public final Lazy g = LazyKt.lazy(new bbd(this));

    /* compiled from: MultiBrightenAreaScheduler.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14158a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[IScreen.BrightenScene.values().length];
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR_THUMBNAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IScreen.BrightenScene.VIDEO_EDITOR_PAGE_ENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_EDITOR_PAGE_HDR_TRANSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IScreen.BrightenScene.PICTURE_EDITOR_PAGE_HDR.ordinal()] = 7;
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
            f14158a = iArr;
            int[] iArr2 = new int[IBrightenSession.SessionEvent.values().length];
            try {
                iArr2[IBrightenSession.SessionEvent.START_PRESENTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.STOP_PRESENTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.PHOTO_INVALIDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.PHOTO_RECYCLING.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.DISABLE_DOLBY_VISION.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.PHOTO_FOCUS_CHANGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.RELEASE.ordinal()] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.CREATE.ordinal()] = 9;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE_SURFACE.ordinal()] = 10;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.ENTER_EDIT_PAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.EXIT_EDIT_PAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.FORCE_RENDERING_BY_GPU.ordinal()] = 13;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[IBrightenSession.SessionEvent.RESTORE_DEFAULT_RENDERING_TYPE.ordinal()] = 14;
            } catch (NoSuchFieldError unused24) {
            }
            b = iArr2;
        }
    }

    public g(af2.f fVar, a6a a6a, m7a m7a) {
        Intrinsics.checkNotNullParameter(fVar, "sessionGetter");
        Intrinsics.checkNotNullParameter(a6a, "channelStateChangeNotifier");
        this.f14157a = fVar;
        this.b = a6a;
        this.c = m7a;
    }

    public static void d(SurfaceControl surfaceControl, EdrFlags edrFlags) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            boolean a2 = rx6.a(surfaceControl, transaction, edrFlags.getFlags(), px6.c.f8729a);
            kg8.A("MultiBrightenAreaScheduler", "setEdrFlags, Disable local HDR effect success? = " + a2);
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final IBrightenSession.ChannelState a(xe2 xe2) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        List<MultiBrightenAreaStateMachine> c = c(xe2, false);
        int size = c.size();
        if (size == 0) {
            kg8.o("MultiBrightenAreaScheduler", "No StateMachine instance when session " + xe2 + " request channel state.", null);
            return IBrightenSession.ChannelState.INITIAL;
        } else if (size == 1) {
            return ((MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) c)).j;
        } else {
            kg8.o("MultiBrightenAreaScheduler", "More than one instance when session " + xe2 + " request channel state", null);
            return IBrightenSession.ChannelState.INITIAL;
        }
    }

    public final List<MultiBrightenAreaStateMachine> b(int i, boolean z) {
        ConcurrentHashMap<Integer, MultiBrightenAreaStateMachine> concurrentHashMap = this.d;
        if (i == 0) {
            kg8.o("MultiBrightenAreaScheduler", "Surface key is invalid when getStateMachine, return all state machines", null);
            Collection<MultiBrightenAreaStateMachine> values = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            return CollectionsKt.toList(values);
        }
        MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = concurrentHashMap.get(Integer.valueOf(i));
        if (multiBrightenAreaStateMachine != null) {
            return CollectionsKt.arrayListOf(multiBrightenAreaStateMachine);
        }
        if (!z) {
            return CollectionsKt.emptyList();
        }
        kg8.A("MultiBrightenAreaScheduler", "Auto create StateMachine by key " + i);
        MultiBrightenAreaStateMachine multiBrightenAreaStateMachine2 = new MultiBrightenAreaStateMachine(i, this.f14157a, this.e, this);
        concurrentHashMap.put(Integer.valueOf(i), multiBrightenAreaStateMachine2);
        return CollectionsKt.arrayListOf(multiBrightenAreaStateMachine2);
    }

    public final List<MultiBrightenAreaStateMachine> c(xe2 xe2, boolean z) {
        int i = a.f14158a[xe2.f12072a.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return b(xe2.h, z);
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.aiunit.vision.a6a
    public final void g(int i, IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        this.b.g(i, channelState);
    }
}
