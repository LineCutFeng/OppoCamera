package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ldl;
import com.oplus.aiunit.vision.ndl;
import com.oplus.aiunit.vision.sma;
import com.oplus.cast.service.sdk.IHeyCastService;
import com.oplus.cast.service.sdk.router.OCRemotePlayListener;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.linker.api.DisplayDevice;
import com.oplus.linker.api.ICastEngineServiceInterface;
import com.oplus.linker.api.IConnectDeviceCallback;
import com.oplus.linker.sdk.SynergyCoreManager;
import com.oplus.synergy.bean.SynergyRequest;
import com.oplus.synergy.castkit.CastEngineKitClientManager;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: HeyOafCast.kt */
/* loaded from: classes9.dex */
public final class hy9 extends tn1 {
    public static final IntRange O = new IntRange(-2, 2);
    public static final Object P = new Object();
    public static final DisplayDevice Q = new DisplayDevice("galleryUuid", "mWifiMacAddress", "mBtAddress", "mIpAddress", "mDeviceId", 4444, "mName", "mDeviceType", Boolean.FALSE, "mTag", "mSsid", AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL, 2);
    public boolean A;
    public boolean B;
    public Function0<Unit> G;
    public CastEngineKitClientManager I;
    public Function1<? super Boolean, Unit> m;
    public boolean n;
    public int q;
    public Integer r;
    public String s;
    public boolean u;
    public Job z;
    public final Bundle o = new Bundle();
    public final ox9 p = new ox9(this.f10426a);
    public long t = -1;
    public int v = -1;
    public int w = -1;
    public long x = -1;
    public int y = -1;
    public final Stack<Runnable> C = new Stack<>();
    public final Stack<Runnable> D = new Stack<>();
    public final e31 E = new e31(this, 3);
    public final yye F = new yye(this, 2);
    public final i H = new i(this);
    public final c J = new c(this);
    public final g K = new g(this);
    public final f L = new f(this);
    public final Lazy M = LazyKt.lazy(new e(this));
    public final d N = new d(this);

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5267a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PlayerOperation.values().length];
            try {
                iArr[PlayerOperation.SEEK_FROM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerOperation.SEEK_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerOperation.PLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerOperation.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlayerOperation.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PlayerOperation.VOLUME_UP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PlayerOperation.VOLUME_DOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5267a = iArr;
            int[] iArr2 = new int[CastSlideTo.values().length];
            try {
                iArr2[CastSlideTo.SLIDE_TO_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CastSlideTo.SLIDE_TO_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* compiled from: HeyOafCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.oaf.HeyOafCast$changeCastModeIfNecessary$1", f = "HeyOafCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $currentCastMode;
        final /* synthetic */ int $expectedCastMode;
        int label;
        final /* synthetic */ hy9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, hy9 hy9, int i2, Continuation<? super b> continuation) {
            super(1, continuation);
            this.$expectedCastMode = i;
            this.this$0 = hy9;
            this.$currentCastMode = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.$expectedCastMode, this.this$0, this.$currentCastMode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = this.$expectedCastMode;
                vnm vnm = vnm.f11351a;
                if (i == 0) {
                    hy9 hy9 = this.this$0;
                    t5a t5a = hy9.c;
                    if (t5a != null) {
                        hy9.a(1, t5a, 0);
                    }
                    hy9 hy92 = this.this$0;
                    hy92.j = null;
                    hy92.p.a(0, hy92.o);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_change_to_mirror_count_key", null), 3, null);
                    CastEngineKitClientManager castEngineKitClientManager = this.this$0.I;
                    if (castEngineKitClientManager != null) {
                        castEngineKitClientManager.a();
                    }
                    hy9 hy93 = this.this$0;
                    hy93.d = false;
                    hy93.e = true;
                    t5a t5a2 = hy93.c;
                    if (t5a2 != null) {
                        hy93.a(3, t5a2, 0);
                    }
                    hy9 hy94 = this.this$0;
                    hy94.d(hy94.j());
                    hy94.f();
                } else if (i != 5) {
                    StringBuilder sb = new StringBuilder("changeCastModeIfNecessary else state, currentCastMode=");
                    sb.append(this.$currentCastMode);
                    sb.append(",expectedCastMode=");
                    gf2.a(sb, this.$expectedCastMode, "HeyOafCast", null);
                } else {
                    hy9 hy95 = this.this$0;
                    IntRange intRange = hy9.O;
                    hy95.d = true;
                    hy95.e = false;
                    hy95.s = null;
                    hy95.p.a(5, hy95.o);
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("mirror_auto_change_to_o_content_count_key", null), 3, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class c implements IBinder.DeathRecipient {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hy9 f5268a;

        /* compiled from: HeyOafCast.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.oaf.HeyOafCast$clientDeathRecipient$1$binderDied$1", f = "HeyOafCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ hy9 this$0;
            final /* synthetic */ c this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(hy9 hy9, c cVar, Continuation<? super a> continuation) {
                super(1, continuation);
                this.this$0 = hy9;
                this.this$1 = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.this$0, this.this$1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.e("HeyOafCast", "clientDeathRecipient binderDied", null);
                    hy9 hy9 = this.this$0;
                    t5a t5a = hy9.c;
                    if (t5a != null) {
                        hy9.a(3, t5a, 0);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.o("HeyOafCast", "clientRemotePlayListener no connectedDevice", null);
                    }
                    hy9 hy92 = this.this$0;
                    hy92.c = null;
                    IntRange intRange = hy9.O;
                    hy92.f = false;
                    hy9.h(hy92);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public c(hy9 hy9) {
            this.f5268a = hy9;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            cw4.a(new a(this.f5268a, this, null));
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class d implements px9 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hy9 f5269a;

        /* compiled from: HeyOafCast.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ hy9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(hy9 hy9) {
                super(0);
                this.this$0 = hy9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                hy9 hy9 = this.this$0;
                IntRange intRange = hy9.O;
                hy9.f = false;
                hy9.h(hy9);
                kg8.e("HeyOafCast", "clientManagerDelegate onClose", null);
            }
        }

        /* compiled from: HeyOafCast.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ hy9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(hy9 hy9) {
                super(0);
                this.this$0 = hy9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                hy9 hy9 = this.this$0;
                IntRange intRange = hy9.O;
                hy9.f = true;
                boolean b = hy9.p.b();
                nl.f("clientManagerDelegate onOpen hasAgreePrivacy=", b, "HeyOafCast", null);
                if (!b) {
                    hy9 hy92 = this.this$0;
                    ox9 ox9 = hy92.p;
                    ox9.getClass();
                    Log.d("CastClientManager", "registerPrivacyAndPermissionListener");
                    ox9.g.setPrivacyAndPermissionListener((pwh) hy92.M.getValue());
                } else {
                    hy9.g(this.this$0);
                    while (!this.this$0.D.empty()) {
                        this.this$0.D.pop().run();
                    }
                }
                kg8.e("HeyOafCast", "clientManagerDelegate onOpen end", null);
                Object obj = hy9.P;
                synchronized (obj) {
                    obj.notify();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public d(hy9 hy9) {
            this.f5269a = hy9;
        }

        @Override // com.oplus.aiunit.vision.px9
        public final void onClose() {
            fw4.g(null, new a(this.f5269a), 3);
        }

        @Override // com.oplus.aiunit.vision.px9
        public final void onOpen() {
            fw4.g(null, new b(this.f5269a), 3);
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ hy9 this$0;

        /* compiled from: HeyOafCast.kt */
        /* loaded from: classes9.dex */
        public static final class a extends py9 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ hy9 f5270a;

            public a(hy9 hy9) {
                this.f5270a = hy9;
            }

            @Override // com.oplus.aiunit.vision.pwh
            public final void onPrivacyAllowed() {
                kg8.e("HeyOafCastPrivacyAndPermissionListener", "onPrivacyAllowed", null);
                StringBuilder sb = new StringBuilder("onPrivacyAllowed isDeviceOpened=");
                IntRange intRange = hy9.O;
                hy9 hy9 = this.f5270a;
                k3c.a(sb, hy9.f, "HeyOafCast", null);
                if (hy9.f) {
                    hy9.g(hy9);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(hy9 hy9) {
            super(0);
            this.this$0 = hy9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class f extends s58 {
        public long b = -1;
        public long c = -1;
        public long d = -1;
        public final /* synthetic */ hy9 e;

        public f(hy9 hy9) {
            this.e = hy9;
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void h(gbh gbh) {
            boolean z;
            w5a w5a;
            w5a w5a2;
            boolean z2;
            kg8.e("HeyCastRemotePlayListener", "onCurrentPlayInfo info=" + gbh, null);
            if (gbh != null) {
                int i = gbh.b.f5826a;
                this.d = (long) gbh.d;
                boolean z3 = bi8.f2380a;
                hy9 hy9 = this.e;
                if (z3) {
                    StringBuilder sb = new StringBuilder("onCurrentPlayInfo isTouchSeeking=");
                    sb.append(hy9.u);
                    sb.append(" from=");
                    sb.append(hy9.v);
                    sb.append(" to=");
                    sb.append(hy9.w);
                    sb.append(" duration=");
                    sb.append(gbh.e);
                    sb.append(" position=");
                    x63.b(sb, this.d, "HeyOafCast", null);
                }
                boolean z4 = hy9.u;
                int i2 = hy9.v;
                int i3 = hy9.w;
                int i4 = gbh.d;
                if (!z4 && ((i2 < i3 && i4 >= i3) || ((i2 > i3 && i4 < i2) || i2 == i3))) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    w5a w5a3 = hy9.j;
                    if (w5a3 != null) {
                        long j = (long) gbh.e;
                        long j2 = this.d;
                        if (i == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        w5a3.c(j, j2, z2);
                    }
                    hy9.v = -1;
                    hy9.w = -1;
                }
                if (gbh.e == gbh.d && i == 5 && (w5a2 = hy9.j) != null) {
                    w5a2.f();
                }
                Integer num = hy9.r;
                int i5 = gbh.f;
                vnm vnm = vnm.f11351a;
                if (num == null || num.intValue() != i5) {
                    Integer num2 = hy9.r;
                    if (num2 != null) {
                        int intValue = num2.intValue();
                        if (gbh.f > intValue) {
                            kg8.e("HeyOafCast", yge.a(new StringBuilder("onCurrentPlayInfo volume up volume="), gbh.f, " curVolume=", intValue), null);
                            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_add_volume_count_key", null), 3, null);
                        } else {
                            kg8.e("HeyOafCast", yge.a(new StringBuilder("onCurrentPlayInfo volume down volume="), gbh.f, " curVolume=", intValue), null);
                            Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_minus_volume_count_key", null), 3, null);
                        }
                    }
                    hy9.r = Integer.valueOf(gbh.f);
                }
                if (hy9.q != i) {
                    StringBuilder sb2 = new StringBuilder("onCurrentPlayInfo curPlayState=");
                    u61.b(sb2, hy9.q, " playState=", i, " remoteControllerListener=");
                    sb2.append(hy9.j);
                    kg8.e("HeyOafCast", sb2.toString(), null);
                    hy9.q = i;
                    if (i == 0) {
                        w5a w5a4 = hy9.j;
                        if (w5a4 != null) {
                            w5a4.a();
                        }
                    } else if (i != 1) {
                        if (i != 2) {
                            if (i == 6 && (w5a = hy9.j) != null) {
                                w5a.e();
                            }
                        } else if (this.b != -1) {
                            this.b = -1;
                        } else {
                            kg8.e("HeyOafCast", "onCurrentPlayInfo remoteControllerListener?.onPlaybackResume", null);
                            w5a w5a5 = hy9.j;
                            if (w5a5 != null) {
                                w5a5.d();
                            }
                            Job unused3 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_playback_resume_count_key", null), 3, null);
                        }
                    } else if (this.c != -1) {
                        this.c = -1;
                    } else {
                        kg8.e("HeyOafCast", "onCurrentPlayInfo remoteControllerListener?.onPlaybackPause", null);
                        w5a w5a6 = hy9.j;
                        if (w5a6 != null) {
                            w5a6.g();
                        }
                        Job unused4 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_playback_pause_count_key", null), 3, null);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onError(String str) {
            if3.b("onError errorInfo=", str, "HeyCastRemotePlayListener", null);
            if (str == null) {
                str = "no error info";
            }
            Intrinsics.checkNotNullParameter(str, "errorMsg");
            ynm.c(kom.b, "2006022003", "2006022", null, false, new l83("3", str), 12);
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onPause(long j) {
            kg8.e("HeyCastRemotePlayListener", "onPause", null);
            StringBuilder sb = new StringBuilder("clientRemotePlayListener onPause requestId=");
            sb.append(j);
            sb.append(" pausePlayerRequestId=");
            x63.b(sb, this.c, "HeyOafCast", null);
            this.c = j;
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onPlay(long j) {
            kg8.e("HeyCastRemotePlayListener", "onPlay", null);
            StringBuilder sb = new StringBuilder("clientRemotePlayListener onPlay requestId=");
            sb.append(j);
            sb.append(" playPlayerRequestId=");
            x63.b(sb, this.b, "HeyOafCast", null);
            this.b = j;
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onRemoteConnectStatus(int i, long j) {
            Unit unit;
            Unit unit2;
            Function1<? super Boolean, Unit> function1;
            kg8.e("HeyCastRemotePlayListener", "onRemoteConnectStatus state=" + i + " requestId=" + j, null);
            hy9 hy9 = this.e;
            if (i == 0) {
                t5a t5a = hy9.c;
                if (t5a != null) {
                    hy9.a(2, t5a, 0);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("HeyOafCast", "clientRemotePlayListener no connectedDevice", null);
                }
            } else if (i == 1) {
                t5a t5a2 = hy9.c;
                if (t5a2 != null) {
                    CastEngineKitClientManager castEngineKitClientManager = hy9.I;
                    if (castEngineKitClientManager != null) {
                        castEngineKitClientManager.a();
                    }
                    hy9.d = false;
                    hy9.e = false;
                    hy9.c = null;
                    hy9.a(3, t5a2, 0);
                    hy9.d(hy9.j());
                    hy9.f();
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    kg8.o("HeyOafCast", "clientRemotePlayListener no connectedDevice", null);
                }
                Function0<Unit> function0 = hy9.G;
                if (function0 != null) {
                    function0.invoke();
                }
                hy9.G = null;
            } else if (i == 7) {
                kg8.e("HeyOafCast", "onRemoteConnectStatus exit pic in pic", null);
                IntRange intRange = hy9.O;
                if (hy9.g != null && (function1 = hy9.m) != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onRemoteMediaSeekCtrl(int i, long j) {
            sum.a("onRemoteMediaSeekCtrl position=", i, "HeyCastRemotePlayListener", null);
            int i2 = (this.d > ((long) i) ? 1 : (this.d == ((long) i) ? 0 : -1));
            vnm vnm = vnm.f11351a;
            if (i2 < 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_fast_forward_count_key", null), 3, null);
            } else if (i2 > 0) {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("o_content_remote_control_fast_rewind_count_key", null), 3, null);
            }
            StringBuilder a2 = gq.a("onRemoteMediaSeekCtrl requestId=", j, " curPlayerPosition=");
            a2.append(this.d);
            a2.append(" position=");
            a2.append(i);
            kg8.e("HeyOafCast", a2.toString(), null);
            ox9 ox9 = this.e.p;
            IHeyCastService iHeyCastService = ox9.l;
            if (iHeyCastService == null || !ox9.n) {
                Log.e("CastClientManager", "notifyRemoteCustomResult failed: service unbind");
                return;
            }
            try {
                iHeyCastService.notifyRemoteCtrlResult("SUCCESS", j);
            } catch (RemoteException e) {
                Log.e("CastClientManager", "catch notifyRemoteCtrlResult exception:" + e.getMessage());
            }
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onRemotePreparedResult(int i) {
            kg8.e("HeyCastRemotePlayListener", "onRemotePreparedResult preparedRes=" + i, null);
            StringBuilder sb = new StringBuilder("onRemotePreparedResult isChangedToMirror=");
            IntRange intRange = hy9.O;
            hy9 hy9 = this.e;
            sb.append(hy9.e);
            sb.append(" connectedDevice=");
            sb.append(hy9.c);
            kg8.e("HeyOafCast", sb.toString(), null);
            hy9.i(hy9.y, hy9.p.h());
            if (!hy9.e) {
                hy9.n = true;
                if (hy9.d) {
                    oy9 oy9 = new oy9(hy9.Q);
                    hy9.c = oy9;
                    hy9.a(2, oy9, 0);
                    return;
                }
                t5a t5a = hy9.c;
                if (t5a != null) {
                    hy9.a(2, t5a, 0);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onSeek(long j) {
            kg8.e("HeyCastRemotePlayListener", "onSeek", null);
            StringBuilder sb = new StringBuilder("onSeek requestId=");
            sb.append(j);
            sb.append(" seekToRequestId=");
            hy9 hy9 = this.e;
            x63.b(sb, hy9.x, "HeyOafCast", null);
            if (hy9.x == j) {
                hy9.u = false;
            }
        }

        @Override // com.oplus.aiunit.vision.vpi
        public final void onSetUri(long j) {
            kg8.e("HeyCastRemotePlayListener", "onSetUri", null);
            StringBuilder sb = new StringBuilder("onSetUri requestId=");
            sb.append(j);
            sb.append(" sendUriRequestId=");
            hy9 hy9 = this.e;
            x63.b(sb, hy9.t, "HeyOafCast", null);
            if (hy9.t == j) {
                ndl.a aVar = new ndl.a();
                aVar.f7563a = hy9.f10426a.getPackageName();
                hy9.p.l(new ndl(aVar), hy9.o);
                w5a w5a = hy9.j;
                if (w5a != null) {
                    w5a.b();
                }
            }
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class g implements ph5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hy9 f5271a;

        public g(hy9 hy9) {
            this.f5271a = hy9;
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void a(ac7 ac7) {
            Function1<? super Boolean, Unit> function1;
            kg8.e("HeyOafCast", "DeviceConnectListener Mirror onError", null);
            hy9 hy9 = this.f5271a;
            if (hy9.g != null && (function1 = hy9.m) != null) {
                function1.invoke(Boolean.FALSE);
            }
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void b(o73 o73) {
            f(true, o73);
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void c(o73 o73) {
            f(false, o73);
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void d() {
            kg8.e("HeyOafCast", "DeviceConnectListener Mirror alterDeviceInfo", null);
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void e() {
            kg8.e("HeyOafCast", "DeviceConnectListener Mirror onTalkbackStatus", null);
        }

        public final void f(boolean z, o73 o73) {
            String str;
            Function1<? super Boolean, Unit> function1;
            if (o73 != null) {
                str = o73.i;
            } else {
                str = null;
            }
            kg8.i("HeyOafCast", new iy9(z, o73), 2);
            if (Intrinsics.areEqual(str, "SYNERGY_TV")) {
                hy9 hy9 = this.f5271a;
                if (hy9.g != null && (function1 = hy9.m) != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }
        }
    }

    /* compiled from: HeyOafCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.oaf.HeyOafCast", f = "HeyOafCast.kt", i = {0}, l = {877}, m = "release", n = {"this"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class h extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ hy9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(hy9 hy9, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = hy9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.y(this);
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class i implements v5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hy9 f5272a;

        public i(hy9 hy9) {
            this.f5272a = hy9;
        }

        @Override // com.oplus.aiunit.vision.v5a
        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "reason");
            kg8.e("HeyOafCast", "synergyDelegate onClose reason=".concat(str), null);
            this.f5272a.A = false;
        }

        @Override // com.oplus.aiunit.vision.v5a
        public final void onOpen() {
            kg8.e("HeyOafCast", "synergyDelegate onOpen", null);
            hy9 hy9 = this.f5272a;
            hy9.A = true;
            while (true) {
                Stack<Runnable> stack = hy9.C;
                if (!stack.empty()) {
                    stack.pop().run();
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: HeyOafCast.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ hy9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(hy9 hy9) {
            super(0);
            this.this$0 = hy9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            CastEngineKitClientManager castEngineKitClientManager;
            int i;
            hy9 hy9 = this.this$0;
            IntRange intRange = hy9.O;
            StringBuilder sb = new StringBuilder("startQueryDevice startSearchDevice=");
            sb.append(hy9.A);
            sb.append(" canSearchDevice=");
            k3c.a(sb, hy9.B, "HeyOafCast", null);
            if (hy9.A && hy9.B && (castEngineKitClientManager = hy9.I) != null) {
                my9 my9 = new my9(hy9);
                String stringPlus = Intrinsics.stringPlus("startQueryDevice mCastEngine -> ", castEngineKitClientManager.j);
                String str = castEngineKitClientManager.f16062a;
                Log.d(str, stringPlus);
                SynergyRequest synergyRequest = new SynergyRequest();
                synergyRequest.setRequestType(1143492157898752L);
                if (castEngineKitClientManager.k) {
                    Log.d(str, "core is bind");
                    castEngineKitClientManager.b(my9);
                    return;
                }
                Context context = castEngineKitClientManager.g;
                SynergyCoreManager a2 = SynergyCoreManager.a(context);
                Bundle bundle = new Bundle();
                int i2 = CastEngineKitClientManager.a.f16063a[castEngineKitClientManager.h.ordinal()];
                if (i2 == 1) {
                    i = 0;
                } else if (i2 == 2) {
                    i = castEngineKitClientManager.e;
                } else if (i2 == 3) {
                    i = castEngineKitClientManager.f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                bundle.putInt(castEngineKitClientManager.c, i);
                Intrinsics.checkNotNull(context);
                bundle.putString(castEngineKitClientManager.d, context.getPackageName());
                q73 q73 = new q73(castEngineKitClientManager, my9);
                StringBuilder sb2 = new StringBuilder("startEngine isOpen: ");
                sb2.append(a2.b);
                sb2.append(", isInit: ");
                al2.a(sb2, a2.c, "SynergyCoreManager");
                boolean z = a2.b;
                String str2 = castEngineKitClientManager.b;
                if (!z || !a2.c) {
                    boolean z2 = a2.c;
                    CopyOnWriteArrayList copyOnWriteArrayList = a2.d;
                    if (z2) {
                        copyOnWriteArrayList.add(new SynergyCoreManager.b(synergyRequest, bundle, str2, q73));
                    } else if (!z && !z2) {
                        copyOnWriteArrayList.add(new SynergyCoreManager.b(synergyRequest, bundle, str2, q73));
                        a2.b();
                    }
                } else {
                    a2.c(synergyRequest, bundle, str2, q73);
                }
            }
        }
    }

    public static final void g(hy9 hy9) {
        hy9.getClass();
        kg8.e("HeyOafCast", "initClientManager", null);
        ox9 ox9 = hy9.p;
        ox9.e(64);
        ox9.f(hy9.J);
        Log.d("CastClientManager", "registerRemotePlayListener");
        OCRemotePlayListener oCRemotePlayListener = ox9.i;
        oCRemotePlayListener.setRemotePlayListener(hy9.L);
        if (ox9.n && ox9.l != null) {
            try {
                Log.d("CastClientManager", "mService registerRemotePlayListener");
                ox9.l.registerRemotePlayListener(oCRemotePlayListener);
            } catch (RemoteException e2) {
                Log.e("CastClientManager", "registerRemotePlayListener exception:" + e2.getMessage());
            }
        }
        ox9.e(15);
        ox9.i(hy9.K);
    }

    public static final void h(hy9 hy9) {
        IBinder iBinder;
        hy9.getClass();
        kg8.e("HeyOafCast", "releaseClientManager", null);
        d dVar = hy9.N;
        ox9 ox9 = hy9.p;
        ox9.p(dVar);
        Log.d("CastClientManager", "unlinkToDeath");
        if (!(ox9.l == null || (iBinder = ox9.m) == null)) {
            iBinder.unlinkToDeath(hy9.J, 0);
        }
        Log.d("CastClientManager", "unregisterRemotePlayListener");
        boolean z = ox9.n;
        OCRemotePlayListener oCRemotePlayListener = ox9.i;
        if (z && ox9.l != null) {
            try {
                Log.d("CastClientManager", "mService unregisterRemotePlayListener");
                ox9.l.unregisterRemotePlayListener(oCRemotePlayListener);
            } catch (RemoteException e2) {
                Log.e("CastClientManager", "unregisterRemotePlayListener exception:" + e2.getMessage());
            }
        }
        oCRemotePlayListener.setRemotePlayListener(null);
        ox9.o(hy9.K);
        pwh pwh = (pwh) hy9.M.getValue();
        Log.d("CastClientManager", "unregisterPrivacyAndPermissionListener");
        ox9.g.setPrivacyAndPermissionListener(null);
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit A(t5a t5a, boolean z, boolean z2, Function0 function0) {
        kg8.e("HeyOafCast", "stopCast, fromAuto=" + this.d + " device=" + t5a + " fromUser=" + z + " changeToMirror=" + z2, null);
        boolean z3 = this.d;
        ox9 ox9 = this.p;
        if (!z3 || !z2) {
            this.G = function0;
            a(1, t5a, 0);
            this.j = null;
            kg8.e("HeyOafCast", "exitOContent clientManager.sendStreamPlay disconnected", null);
            ldl.a aVar = new ldl.a();
            aVar.f6723a = this.f10426a.getPackageName();
            ox9.l(new ldl(aVar), this.o);
            CastEngineKitClientManager castEngineKitClientManager = this.I;
            if (castEngineKitClientManager != null) {
                castEngineKitClientManager.a();
            }
            this.d = false;
            this.e = false;
            this.c = null;
            a(3, t5a, 0);
            d(j());
            f();
            vnm vnm = vnm.f11351a;
            if (z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("manual_exit_o_content_count_key", null), 3, null);
            } else {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new j83("auto_exit_o_content_count_key", null), 3, null);
            }
        } else {
            this.y = 0;
            i(0, ox9.h());
        }
        return Unit.INSTANCE;
    }

    public final void i(int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 0 || i3 == 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (i3 != i2) {
            z3 = false;
        }
        if (z || z2 || z3) {
            kg8.o("HeyOafCast", cfi.a("changeCastModeIfNecessary return, currentCastMode=", i3, ",expectedCastMode=", i2), null);
        } else {
            cw4.a(new b(i2, this, i3, null));
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final String j() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10426a.getCacheDir().getPath());
        return vdo.a(sb, tt7.c, "cast_screen_nail");
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01b2 A[LOOP:0: B:10:0x0041->B:49:0x01b2, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01b6 A[EDGE_INSN: B:59:0x01b6->B:50:0x01b6 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList k(com.oplus.aiunit.vision.y5a r15) {
        /*
        // Method dump skipped, instructions count: 439
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hy9.k(com.oplus.aiunit.vision.y5a):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit q(t5a t5a) {
        oy9 oy9;
        DisplayDevice displayDevice;
        kg8.e("HeyOafCast", "startCast", null);
        a(0, t5a, 0);
        if (t5a instanceof oy9) {
            oy9 = (oy9) t5a;
        } else {
            oy9 = null;
        }
        if (!(oy9 == null || (displayDevice = oy9.f8273a) == null)) {
            this.c = t5a;
            kg8.e("HeyOafCast", "startCast synergyManager.startChanelConnect DisplayDevice=" + displayDevice, null);
            CastEngineKitClientManager castEngineKitClientManager = this.I;
            if (castEngineKitClientManager != null) {
                ly9 ly9 = new ly9(this, t5a);
                String str = castEngineKitClientManager.f16062a;
                Intrinsics.checkNotNullParameter(displayDevice, "device");
                Intrinsics.checkNotNullParameter(ly9, Constants.METHOD_CALLBACK);
                try {
                    Log.d(str, Intrinsics.stringPlus("startChanelConnect mCastEngine -> ", castEngineKitClientManager.j));
                    CastEngineKitClientManager.CastKitType castKitType = CastEngineKitClientManager.CastKitType.CAST_SHOW_VIEW;
                    ICastEngineServiceInterface iCastEngineServiceInterface = castEngineKitClientManager.j;
                    if (iCastEngineServiceInterface != null) {
                        iCastEngineServiceInterface.startConnectFromCp(displayDevice, new IConnectDeviceCallback.Stub(iCastEngineServiceInterface, ly9) { // from class: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1
                            final /* synthetic */ sma $callback;
                            final /* synthetic */ ICastEngineServiceInterface $it;

                            {
                                this.$it = r2;
                                this.$callback = r3;
                            }

                            @Override // com.oplus.linker.api.IConnectDeviceCallback
                            public void onConnected(DisplayDevice displayDevice2, boolean z) {
                                Intrinsics.checkNotNullParameter(displayDevice2, "device");
                                Log.d(CastEngineKitClientManager.this.f16062a, "startChanelConnect onConnected");
                                this.$it.startChannelEstablish(displayDevice2, 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001a: INVOKE  
                                      (wrap: com.oplus.linker.api.ICastEngineServiceInterface : 0x000f: IGET  (r4v4 com.oplus.linker.api.ICastEngineServiceInterface A[REMOVE]) = (r2v0 'this' com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1.$it com.oplus.linker.api.ICastEngineServiceInterface)
                                      (r3v0 'displayDevice2' com.oplus.linker.api.DisplayDevice)
                                      (wrap: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1 : 0x0017: CONSTRUCTOR  (r0v1 com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1 A[REMOVE]) = 
                                      (wrap: com.oplus.synergy.castkit.CastEngineKitClientManager : 0x0013: IGET  (r1v0 com.oplus.synergy.castkit.CastEngineKitClientManager A[REMOVE]) = (r2v0 'this' com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1.this$0 com.oplus.synergy.castkit.CastEngineKitClientManager)
                                      (wrap: com.oplus.aiunit.vision.sma : 0x0015: IGET  (r2v1 com.oplus.aiunit.vision.sma A[REMOVE]) = (r2v0 'this' com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1.$callback com.oplus.aiunit.vision.sma)
                                     call: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1.<init>(com.oplus.synergy.castkit.CastEngineKitClientManager, com.oplus.aiunit.vision.sma):void type: CONSTRUCTOR)
                                     type: INTERFACE call: com.oplus.linker.api.ICastEngineServiceInterface.startChannelEstablish(com.oplus.linker.api.DisplayDevice, com.oplus.linker.api.IChannelEstablishStateCallback):void in method: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1.onConnected(com.oplus.linker.api.DisplayDevice, boolean):void, file: classes9.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1, state: NOT_LOADED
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
                                    	... 15 more
                                    */
                                /*
                                    this = this;
                                    java.lang.String r4 = "device"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
                                    com.oplus.synergy.castkit.CastEngineKitClientManager r4 = com.oplus.synergy.castkit.CastEngineKitClientManager.this
                                    java.lang.String r4 = r4.f16062a
                                    java.lang.String r0 = "startChanelConnect onConnected"
                                    android.util.Log.d(r4, r0)
                                    com.oplus.linker.api.ICastEngineServiceInterface r4 = r2.$it
                                    com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1 r0 = new com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1$onConnected$1
                                    com.oplus.synergy.castkit.CastEngineKitClientManager r1 = com.oplus.synergy.castkit.CastEngineKitClientManager.this
                                    com.oplus.aiunit.vision.sma r2 = r2.$callback
                                    r0.<init>(r1, r2)
                                    r4.startChannelEstablish(r3, r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.synergy.castkit.CastEngineKitClientManager$startChanelConnect$1$1.onConnected(com.oplus.linker.api.DisplayDevice, boolean):void");
                            }

                            @Override // com.oplus.linker.api.IConnectDeviceCallback
                            public void onDisconnected(DisplayDevice displayDevice2, boolean z) {
                                Intrinsics.checkNotNullParameter(displayDevice2, "device");
                                sma sma = this.$callback;
                                if (sma != null) {
                                    sma.a();
                                }
                            }
                        });
                    }
                } catch (Exception e2) {
                    Log.e(str, Intrinsics.stringPlus("startChanelConnect err -> ", e2));
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    public final boolean r(t5a t5a, t5a t5a2) {
        Intrinsics.checkNotNullParameter(t5a, "targetDevice");
        Intrinsics.checkNotNullParameter(t5a2, "castingDevice");
        if (t5a.a() || super.r(t5a, t5a2)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit stopSearch() {
        kg8.e("HeyOafCast", "stopSearch", null);
        this.B = false;
        CastEngineKitClientManager castEngineKitClientManager = this.I;
        if (castEngineKitClientManager != null) {
            String str = castEngineKitClientManager.f16062a;
            try {
                Log.e(str, "stopQueryDevice");
                ICastEngineServiceInterface iCastEngineServiceInterface = castEngineKitClientManager.j;
                if (iCastEngineServiceInterface != null) {
                    iCastEngineServiceInterface.stopDiscovery();
                }
            } catch (Exception e2) {
                Log.e(str, Intrinsics.stringPlus("stopQueryDevice err -> ", e2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0293 A[Catch: all -> 0x02df, TryCatch #0 {, blocks: (B:12:0x0049, B:14:0x0077, B:16:0x0083, B:18:0x0087, B:20:0x008d, B:23:0x0095, B:30:0x00a2, B:32:0x00b6, B:34:0x00c2, B:36:0x00ca, B:38:0x00d0, B:40:0x00d9, B:42:0x00e1, B:44:0x00e7, B:46:0x00f2, B:48:0x00fa, B:50:0x0102, B:52:0x010b, B:54:0x0113, B:56:0x0119, B:58:0x0132, B:59:0x014a, B:61:0x0151, B:62:0x0167, B:64:0x0170, B:66:0x017b, B:69:0x01a4, B:71:0x01c8, B:73:0x01d0, B:75:0x01d8, B:78:0x01e1, B:83:0x01ed, B:85:0x01f1, B:90:0x01fe, B:92:0x0206, B:94:0x020c, B:96:0x0212, B:98:0x021b, B:102:0x0222, B:104:0x0293, B:105:0x02d6), top: B:157:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02d6 A[Catch: all -> 0x02df, TRY_LEAVE, TryCatch #0 {, blocks: (B:12:0x0049, B:14:0x0077, B:16:0x0083, B:18:0x0087, B:20:0x008d, B:23:0x0095, B:30:0x00a2, B:32:0x00b6, B:34:0x00c2, B:36:0x00ca, B:38:0x00d0, B:40:0x00d9, B:42:0x00e1, B:44:0x00e7, B:46:0x00f2, B:48:0x00fa, B:50:0x0102, B:52:0x010b, B:54:0x0113, B:56:0x0119, B:58:0x0132, B:59:0x014a, B:61:0x0151, B:62:0x0167, B:64:0x0170, B:66:0x017b, B:69:0x01a4, B:71:0x01c8, B:73:0x01d0, B:75:0x01d8, B:78:0x01e1, B:83:0x01ed, B:85:0x01f1, B:90:0x01fe, B:92:0x0206, B:94:0x020c, B:96:0x0212, B:98:0x021b, B:102:0x0222, B:104:0x0293, B:105:0x02d6), top: B:157:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x02df, TRY_LEAVE, TryCatch #0 {, blocks: (B:12:0x0049, B:14:0x0077, B:16:0x0083, B:18:0x0087, B:20:0x008d, B:23:0x0095, B:30:0x00a2, B:32:0x00b6, B:34:0x00c2, B:36:0x00ca, B:38:0x00d0, B:40:0x00d9, B:42:0x00e1, B:44:0x00e7, B:46:0x00f2, B:48:0x00fa, B:50:0x0102, B:52:0x010b, B:54:0x0113, B:56:0x0119, B:58:0x0132, B:59:0x014a, B:61:0x0151, B:62:0x0167, B:64:0x0170, B:66:0x017b, B:69:0x01a4, B:71:0x01c8, B:73:0x01d0, B:75:0x01d8, B:78:0x01e1, B:83:0x01ed, B:85:0x01f1, B:90:0x01fe, B:92:0x0206, B:94:0x020c, B:96:0x0212, B:98:0x021b, B:102:0x0222, B:104:0x0293, B:105:0x02d6), top: B:157:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b6 A[Catch: all -> 0x02df, TRY_ENTER, TryCatch #0 {, blocks: (B:12:0x0049, B:14:0x0077, B:16:0x0083, B:18:0x0087, B:20:0x008d, B:23:0x0095, B:30:0x00a2, B:32:0x00b6, B:34:0x00c2, B:36:0x00ca, B:38:0x00d0, B:40:0x00d9, B:42:0x00e1, B:44:0x00e7, B:46:0x00f2, B:48:0x00fa, B:50:0x0102, B:52:0x010b, B:54:0x0113, B:56:0x0119, B:58:0x0132, B:59:0x014a, B:61:0x0151, B:62:0x0167, B:64:0x0170, B:66:0x017b, B:69:0x01a4, B:71:0x01c8, B:73:0x01d0, B:75:0x01d8, B:78:0x01e1, B:83:0x01ed, B:85:0x01f1, B:90:0x01fe, B:92:0x0206, B:94:0x020c, B:96:0x0212, B:98:0x021b, B:102:0x0222, B:104:0x0293, B:105:0x02d6), top: B:157:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0212 A[Catch: all -> 0x02df, TryCatch #0 {, blocks: (B:12:0x0049, B:14:0x0077, B:16:0x0083, B:18:0x0087, B:20:0x008d, B:23:0x0095, B:30:0x00a2, B:32:0x00b6, B:34:0x00c2, B:36:0x00ca, B:38:0x00d0, B:40:0x00d9, B:42:0x00e1, B:44:0x00e7, B:46:0x00f2, B:48:0x00fa, B:50:0x0102, B:52:0x010b, B:54:0x0113, B:56:0x0119, B:58:0x0132, B:59:0x014a, B:61:0x0151, B:62:0x0167, B:64:0x0170, B:66:0x017b, B:69:0x01a4, B:71:0x01c8, B:73:0x01d0, B:75:0x01d8, B:78:0x01e1, B:83:0x01ed, B:85:0x01f1, B:90:0x01fe, B:92:0x0206, B:94:0x020c, B:96:0x0212, B:98:0x021b, B:102:0x0222, B:104:0x0293, B:105:0x02d6), top: B:157:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0219  */
    @Override // com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(com.oplus.aiunit.vision.r5a r21, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
        // Method dump skipped, instructions count: 1098
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hy9.t(com.oplus.aiunit.vision.r5a, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0063 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean v() {
        /*
            r4 = this;
            boolean r0 = r4.f
            if (r0 != 0) goto L_0x002a
            java.util.Stack<java.lang.Runnable> r0 = r4.D
            com.oplus.aiunit.vision.e31 r1 = r4.E
            r0.remove(r1)
            com.oplus.aiunit.vision.ox9 r0 = r4.p
            com.oplus.aiunit.vision.hy9$d r1 = r4.N
            r0.k(r1)
            com.oplus.aiunit.vision.ox9 r0 = r4.p
            r0.g()
            boolean r0 = r4.f
            if (r0 != 0) goto L_0x002a
            java.lang.Object r0 = com.oplus.aiunit.vision.hy9.P
            monitor-enter(r0)
            r1 = 3000(0xbb8, double:1.482E-320)
            r0.wait(r1)     // Catch: all -> 0x0027
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0027
            monitor-exit(r0)
            goto L_0x002a
        L_0x0027:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L_0x002a:
            boolean r0 = r4.f
            r1 = 0
            if (r0 == 0) goto L_0x0064
            com.oplus.aiunit.vision.ox9 r4 = r4.p
            r4.getClass()
            java.lang.String r0 = "isSupportOContent"
            java.lang.String r2 = "CastClientManager"
            android.util.Log.d(r2, r0)
            com.oplus.cast.service.sdk.IHeyCastService r4 = r4.l
            if (r4 != 0) goto L_0x0045
            java.lang.String r4 = "isSupportOContent mService == null"
            android.util.Log.e(r2, r4)
            goto L_0x0060
        L_0x0045:
            boolean r4 = r4.isSupportOContent()     // Catch: RemoteException -> 0x004a
            goto L_0x0061
        L_0x004a:
            r4 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "catch isSupportOContent exception:"
            r0.<init>(r3)
            java.lang.String r4 = r4.getMessage()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            android.util.Log.e(r2, r4)
        L_0x0060:
            r4 = r1
        L_0x0061:
            if (r4 == 0) goto L_0x0064
            r1 = 1
        L_0x0064:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hy9.v():boolean");
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit w(boolean z) {
        ox9 ox9 = this.p;
        boolean b2 = ox9.b();
        boolean c2 = ox9.c();
        StringBuilder a2 = ddo.a("startSearch needCheckPermission=", z, " canOperate=");
        a2.append(this.A);
        a2.append(" canSearchDevice=");
        cm0.b(a2, this.B, " hasAgreePrivacy=", b2, " hasPermission=");
        k3c.a(a2, c2, "HeyOafCast", null);
        if (((c2 ^ true) || (!b2)) && !z) {
            kg8.K("HeyOafCast", "startSearch interrupt by permission not granted!", null);
            return Unit.INSTANCE;
        } else if (this.B) {
            return Unit.INSTANCE;
        } else {
            this.h.clear();
            this.B = true;
            boolean z2 = this.A;
            yye yye = this.F;
            if (z2) {
                yye.run();
            } else {
                Stack<Runnable> stack = this.C;
                if (!stack.contains(yye)) {
                    stack.push(yye);
                }
                if (this.I == null) {
                    CastEngineKitClientManager castEngineKitClientManager = new CastEngineKitClientManager(this.f10426a, CastEngineKitClientManager.CastKitType.CHANNEL_REUSE_NO_VIEW);
                    i iVar = this.H;
                    Intrinsics.checkNotNullParameter(iVar, "delegateEngineKitI");
                    Log.d(castEngineKitClientManager.f16062a, "registerDelegate");
                    castEngineKitClientManager.i = iVar;
                    this.I = castEngineKitClientManager;
                    Unit unit = Unit.INSTANCE;
                }
                CastEngineKitClientManager castEngineKitClientManager2 = this.I;
                if (castEngineKitClientManager2 != null) {
                    Log.d(castEngineKitClientManager2.f16062a, "open");
                    v5a v5a = castEngineKitClientManager2.i;
                    if (v5a != null) {
                        v5a.onOpen();
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.hy9.h
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.oplus.aiunit.vision.hy9$h r0 = (com.oplus.aiunit.vision.hy9.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.hy9$h r0 = new com.oplus.aiunit.vision.hy9$h
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.vision.hy9 r4 = (com.oplus.aiunit.vision.hy9) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L_0x0043
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = super.y(r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            boolean r5 = r4.f
            if (r5 == 0) goto L_0x004f
            com.oplus.aiunit.vision.ox9 r5 = r4.p
            r5.d()
            r5 = 0
            r4.f = r5
        L_0x004f:
            boolean r5 = r4.A
            if (r5 == 0) goto L_0x005a
            com.oplus.synergy.castkit.CastEngineKitClientManager r4 = r4.I
            if (r4 == 0) goto L_0x005a
            r4.a()
        L_0x005a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hy9.y(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    public final Unit z(Continuation continuation) {
        this.y = 5;
        i(5, this.p.h());
        return Unit.INSTANCE;
    }
}
