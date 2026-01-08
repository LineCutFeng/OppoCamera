package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudAlbumSecondSwitchObserver;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudKitSwitch;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncSwitchObserver;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.compat.CloudKitSwitchCompatUtil;
import com.heytap.cloudkit.libsync.cloudswitch.config.AlbumSecondSwitchName;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SwitchStateManager.kt */
/* loaded from: classes9.dex */
public final class qkl {

    /* renamed from: a  reason: collision with root package name */
    public static final qkl f9039a = new qkl();
    public static final Context b;
    public static s8n c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;
    public static volatile int g;
    public static volatile int h;
    public static volatile int i;

    /* compiled from: SwitchStateManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<C0417a> {
        public static final a INSTANCE = new a();

        /* compiled from: SwitchStateManager.kt */
        /* renamed from: com.oplus.aiunit.vision.qkl$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0417a extends CloudAlbumSecondSwitchObserver {
            public C0417a(AlbumSecondSwitchName albumSecondSwitchName) {
                super(null, albumSecondSwitchName);
            }

            @Override // com.heytap.cloudkit.libsync.cloudswitch.bean.CloudAlbumSecondSwitchObserver
            public final void onSwitchChange(CloudKitSwitch cloudKitSwitch, boolean z) {
                Intrinsics.checkNotNullParameter(cloudKitSwitch, "cloudKitSwitch");
                qkl qkl = qkl.f9039a;
                qkl.getClass();
                int i = qkl.i;
                qkl.i = qkl.i(cloudKitSwitch.getSwitchState());
                if (i != qkl.i) {
                    qkl.b(qkl, StatusType.SLIMMING, qkl.i);
                }
                StringBuilder sb = new StringBuilder("cloudAlbumSlimSwitchObserver.onSyncSwitchChange switch:");
                sb.append(cloudKitSwitch);
                sb.append(", isChangeBySdk:");
                sb.append(z);
                sb.append(", lastSlimmingStatus = ");
                d3c.a(sb, i, "SwitchStateManager", null);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0417a invoke() {
            return new C0417a(AlbumSecondSwitchName.ALBUM_GALLERY_SLIMMING);
        }
    }

    /* compiled from: SwitchStateManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: SwitchStateManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends CloudSyncSwitchObserver {
            public a() {
                super(null);
            }

            @Override // com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncSwitchObserver
            public final void onSyncSwitchChange(SwitchState switchState, boolean z) {
                Intrinsics.checkNotNullParameter(switchState, "switchState");
                qkl qkl = qkl.f9039a;
                qkl.getClass();
                int i = qkl.g;
                int i2 = qkl.h;
                qkl.e(switchState.state);
                if (i != qkl.g) {
                    qkl.b(qkl, StatusType.ALBUM_SYNC, qkl.g);
                }
                if (i2 != qkl.h) {
                    qkl.b(qkl, StatusType.MOBILE_DATA_SYNC, qkl.h);
                }
                StringBuilder sb = new StringBuilder("onSyncSwitchChange state:");
                sb.append(switchState);
                sb.append(", isChangeBySdk:");
                sb.append(z);
                sb.append(", lastAlbumSyncStatus = ");
                kg8.e("SwitchStateManager", yge.a(sb, i, ",  lastMobileDataSync  = ", i2), null);
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: SwitchStateManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<a> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }

        /* compiled from: SwitchStateManager.kt */
        /* loaded from: classes9.dex */
        public static final class a implements AccountManager.e {

            /* compiled from: SwitchStateManager.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.SwitchStateManager$loginListener$2$1$onLogout$1", f = "SwitchStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.qkl$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0418a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                public C0418a(Continuation<? super C0418a> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0418a(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        kg8.e("SwitchStateManager", "onLogout", null);
                        qkl.f9039a.getClass();
                        qkl.d(null, false);
                        com.oplus.gallery.framework.abilities.ocloudsync.a.a().clearUserDataOnLogout();
                        com.oplus.gallery.framework.abilities.ocloudsync.a.a().setSyncState(CloudSyncState.DEFAULT);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0418a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
            public final void r(boolean z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new C0418a(null), 2, null);
            }

            @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
            public final void m() {
            }
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        b = context;
        d = LazyKt.lazy(b.INSTANCE);
        e = LazyKt.lazy(a.INSTANCE);
        f = LazyKt.lazy(c.INSTANCE);
    }

    public static final boolean a(qkl qkl) {
        qkl.getClass();
        au3.d().getClass();
        if (!au3.i() || !vid.d()) {
            return false;
        }
        return true;
    }

    public static final void b(qkl qkl, StatusType statusType, int i2) {
        synchronized (qkl) {
            s8n s8n = c;
            if (s8n != null) {
                au3 au3 = (au3) s8n.f9801a;
                au3.h.post(new zt3(au3, statusType, i2));
            }
        }
    }

    public static boolean c() {
        if (!com.oplus.gallery.framework.abilities.ocloudsync.a.d) {
            com.oplus.gallery.framework.abilities.ocloudsync.a.a();
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return CloudKitSwitchCompatUtil.isSupportSwitch(context).isSuccess();
    }

    public static void d(Function0 function0, boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new skl(z, function0, null), 2, null);
    }

    public static void e(int i2) {
        Pair<Integer, Integer> b2 = sr3.b(i2);
        g = b2.getFirst().intValue();
        h = b2.getSecond().intValue();
    }

    public static void f(Function0 function0, boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new ukl(z, function0, null), 2, null);
    }

    public static void h(Function0 function0, boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new vkl(z, function0, null), 2, null);
    }

    public static int i(int i2) {
        if (i2 != SwitchState.CLOSE.state) {
            if (i2 == SwitchState.OPEN_ALL.state) {
                return 1;
            }
            bm9.a("toStatusValue error, state:", i2, "SwitchStateManager", null);
        }
        return 0;
    }

    public final synchronized void g(s8n s8n) {
        try {
            Result.Companion companion = Result.Companion;
            if (c != null) {
                CloudSyncManager a2 = com.oplus.gallery.framework.abilities.ocloudsync.a.a();
                Context context = b;
                a2.unRegisterSyncSwitchObserver(context, (b.a) d.getValue());
                CloudKitSwitchCompatUtil.unRegisterAlbumSecondSwitchObserver(context, (a.C0417a) e.getValue());
                AccountManager accountManager = AccountManager.f14172a;
                AccountManager.k((AccountManager.e) f.getValue());
            }
            c = s8n;
            if (s8n != null) {
                CloudSyncManager a3 = com.oplus.gallery.framework.abilities.ocloudsync.a.a();
                Context context2 = b;
                a3.registerSyncSwitchObserver(context2, (b.a) d.getValue());
                CloudKitSwitchCompatUtil.registerAlbumSecondSwitchObserver(context2, AlbumSecondSwitchName.ALBUM_GALLERY_SLIMMING, (a.C0417a) e.getValue());
                AccountManager.f14172a.j((AccountManager.e) f.getValue(), false);
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r4 != null) {
                kg8.o("SwitchStateManager", "setListener error:", r4);
            }
        }
    }

    public final String toString() {
        return "checkState isAlbumSyncOpen:" + g + ", optimizeSpaceSwitch: " + i + ", mobileDataSync=" + h;
    }
}
