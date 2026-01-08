package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.un1;
import com.oplus.cast.service.sdk.IHeyCastService;
import com.oplus.cast.service.sdk.MediaSource;
import com.oplus.cast.service.sdk.router.OCDeviceControlListener;
import com.oplus.cast.service.sdk.router.OCDeviceSearchListener;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: HeyDlnaCast.kt */
@SourceDebugExtension({"SMAP\nHeyDlnaCast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeyDlnaCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/dlna/heycastdlna/HeyDlnaCast\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,543:1\n766#2:544\n857#2,2:545\n1855#2,2:547\n1855#2,2:549\n1864#2,3:551\n1855#2,2:554\n*S KotlinDebug\n*F\n+ 1 HeyDlnaCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/dlna/heycastdlna/HeyDlnaCast\n*L\n113#1:544\n113#1:545,2\n116#1:547,2\n138#1:549,2\n145#1:551,3\n160#1:554,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ay9 extends tn1 {
    public boolean m;
    public Function0<Unit> n;
    public String u;
    public final Lazy o = LazyKt.lazy(i.INSTANCE);
    public final Stack<Runnable> p = new Stack<>();
    public final yd8 q = new yd8(this, 1);
    public final ox9 r = new ox9(this.f10426a);
    public final c s = new c(this);
    public final i4b t = new i4b(this);
    public final f v = new f(this);
    public final e w = new e(this);
    public final d x = new d(this);

    /* compiled from: HeyDlnaCast.kt */
    @VisibleForTesting
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final o73 f2144a;

        public a(o73 o73) {
            Intrinsics.checkNotNullParameter(o73, "device");
            this.f2144a = o73;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                o73 o73 = this.f2144a;
                a aVar = (a) obj;
                if (Intrinsics.areEqual(o73.f7918a, aVar.f2144a.f7918a) && Intrinsics.areEqual(o73.h, aVar.f2144a.h) && Intrinsics.areEqual(o73.b, aVar.f2144a.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f2144a.hashCode();
        }

        public final String toString() {
            return "SimpleCastDevice(device=" + this.f2144a + ')';
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2145a;

        static {
            int[] iArr = new int[PlayerOperation.values().length];
            try {
                iArr[PlayerOperation.SEEK_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerOperation.PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerOperation.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerOperation.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2145a = iArr;
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class c implements IBinder.DeathRecipient {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ay9 f2146a;

        public c(ay9 ay9) {
            this.f2146a = ay9;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Unit unit;
            IBinder iBinder;
            kg8.o("HeyDlnaCast", "clientDeathRecipient binderDied", null);
            ay9 ay9 = this.f2146a;
            t5a t5a = ay9.c;
            if (t5a != null) {
                ay9.a(3, t5a, 0);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("HeyDlnaCast", "clientDeathRecipient no toCastDevice", null);
            }
            ay9.c = null;
            ay9.f = false;
            ox9 ox9 = ay9.r;
            ox9.p(ay9.x);
            Log.d("CastClientManager", "unlinkToDeath");
            if (ox9.l != null && (iBinder = ox9.m) != null) {
                iBinder.unlinkToDeath(ay9.s, 0);
            }
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class d implements px9 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ay9 f2147a;

        /* compiled from: HeyDlnaCast.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ ay9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ay9 ay9) {
                super(0);
                this.this$0 = ay9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                IBinder iBinder;
                ay9 ay9 = this.this$0;
                ay9.f = false;
                ay9.m = false;
                ox9 ox9 = ay9.r;
                ox9.p(ay9.x);
                Log.d("CastClientManager", "unlinkToDeath");
                if (!(ox9.l == null || (iBinder = ox9.m) == null)) {
                    iBinder.unlinkToDeath(ay9.s, 0);
                }
                kg8.e("HeyDlnaCast", "clientManagerDelegate onClose", null);
            }
        }

        /* compiled from: HeyDlnaCast.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ ay9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ay9 ay9) {
                super(0);
                this.this$0 = ay9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ay9 ay9 = this.this$0;
                ay9.f = true;
                boolean b = ay9.r.b();
                nl.f("clientManagerDelegate onOpen hasAgreePrivacy=", b, "HeyDlnaCast", null);
                if (b) {
                    kg8.e("HeyDlnaCast", "initSdk DISPLAY_CONTENT from clientManagerDelegate.onOpen", null);
                    this.this$0.r.e(PsExtractor.VIDEO_STREAM_MASK);
                    this.this$0.m = true;
                    while (!this.this$0.p.empty()) {
                        this.this$0.p.pop().run();
                    }
                    kg8.e("HeyDlnaCast", "clientManagerDelegate onOpen end", null);
                }
            }
        }

        public d(ay9 ay9) {
            this.f2147a = ay9;
        }

        @Override // com.oplus.aiunit.vision.px9
        public final void onClose() {
            fw4.g(null, new a(this.f2147a), 3);
        }

        @Override // com.oplus.aiunit.vision.px9
        public final void onOpen() {
            fw4.g(null, new b(this.f2147a), 3);
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class e implements ph5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ay9 f2148a;

        public e(ay9 ay9) {
            this.f2148a = ay9;
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void a(ac7 ac7) {
            kg8.e("HeyDlnaCast", "DeviceConnectListener onError errorCode=" + ac7, null);
            ay9 ay9 = this.f2148a;
            t5a t5a = ay9.c;
            if (t5a != null) {
                ay9.a(4, t5a, 3);
            }
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void b(o73 o73) {
            kg8.e("HeyDlnaCast", "DeviceConnectListener onConnect", null);
            ay9 ay9 = this.f2148a;
            ay9.u = null;
            t5a t5a = ay9.c;
            if (t5a != null) {
                ay9.a(2, t5a, 0);
            }
            ay9.r.j(ay9.v);
            w5a w5a = ay9.j;
            if (w5a != null) {
                w5a.b();
            }
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void c(o73 o73) {
            t5a t5a;
            kg8.e("HeyDlnaCast", "DeviceConnectListener onDisconnect", null);
            ay9 ay9 = this.f2148a;
            ay9.u = null;
            ox9 ox9 = ay9.r;
            ox9.n();
            ay9.s(null);
            ox9.getClass();
            StringBuilder sb = new StringBuilder("unregisterControlListener DeviceControlListener:");
            sb.append(ay9.v);
            sb.append(" cast listener:");
            OCDeviceControlListener oCDeviceControlListener = ox9.d;
            sb.append(oCDeviceControlListener);
            Log.d("CastClientManager", sb.toString());
            Log.d("CastClientManager", "unregisterControlListener");
            oCDeviceControlListener.setDeviceControlListener(null);
            if (o73 != null) {
                t5a = new cy9(o73);
            } else {
                t5a = new o67();
            }
            ay9.a(3, t5a, 0);
            ay9.d((String) ((e2l) ay9.o.getValue()).f3521a.getValue());
            ay9.f();
            ox9.o(this);
            Function0<Unit> function0 = ay9.n;
            if (function0 != null) {
                function0.invoke();
            }
            ay9.n = null;
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void d() {
            kg8.e("HeyDlnaCast", "DeviceConnectListener alterDeviceInfo", null);
        }

        @Override // com.oplus.aiunit.vision.ph5
        public final void e() {
            kg8.e("HeyDlnaCast", "DeviceConnectListener onTalkbackStatus", null);
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class f implements qh5 {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2149a;
        public final /* synthetic */ ay9 b;

        public f(ay9 ay9) {
            this.b = ay9;
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void a(ac7 ac7) {
            int i;
            kg8.e("HeyDlnaCast", "DeviceControlListener onError errorCode=" + ac7, null);
            w5a w5a = this.b.j;
            if (w5a != null) {
                if (ac7 != null) {
                    i = ac7.f1862a;
                } else {
                    i = 0;
                }
                w5a.onError(i);
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void b() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onInfo info=", null);
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onCompletion() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onCompletion", null);
            this.f2149a = false;
            w5a w5a = this.b.j;
            if (w5a != null) {
                w5a.f();
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onLoading() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onLoading", null);
            w5a w5a = this.b.j;
            if (w5a != null) {
                w5a.onLoading();
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onPause() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onPause", null);
            if (this.f2149a) {
                this.f2149a = false;
                w5a w5a = this.b.j;
                if (w5a != null) {
                    w5a.g();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onPlayMediaTypeChange(int i) {
            sum.a("DeviceControlListener onPlayMediaTypeChange mediaType=", i, "HeyDlnaCast", null);
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onPositionUpdate(long j, long j2) {
            x63.b(gq.a("DeviceControlListener onPositionUpdate duration=", j, " position="), j2, "HeyDlnaCast", null);
            w5a w5a = this.b.j;
            if (w5a != null) {
                long j3 = (long) 1000;
                w5a.c(j * j3, j2 * j3, this.f2149a);
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onSeekComplete(int i) {
            sum.a("DeviceControlListener onSeekComplete percent=", i, "HeyDlnaCast", null);
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onStart() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onStart", null);
            if (!this.f2149a) {
                this.f2149a = true;
                w5a w5a = this.b.j;
                if (w5a != null) {
                    w5a.d();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.qh5
        public final void onStop() {
            kg8.e("HeyDlnaCast", "DeviceControlListener onStop", null);
            this.f2149a = false;
            w5a w5a = this.b.j;
            if (w5a != null) {
                w5a.a();
            }
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ ay9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ay9 ay9) {
            super(0);
            this.this$0 = ay9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            ay9 ay9 = this.this$0;
            ay9.getClass();
            boolean z = NetworkMonitor.c == NetworkMonitor.ConnectType.WIFI;
            nl.f("startSearchDevice isWifiConnected=", z, "HeyDlnaCast", null);
            if (!z) {
                kg8.e("HeyDlnaCast", "startSearchDevice, Do not search for DLNA devices when wifi is unavailable.", null);
                return;
            }
            i4b i4b = ay9.t;
            ox9 ox9 = ay9.r;
            ox9.getClass();
            StringBuilder sb = new StringBuilder("registerDeviceSearchListener DeviceSearchListener:");
            sb.append(i4b);
            sb.append(" cast listener:");
            OCDeviceSearchListener oCDeviceSearchListener = ox9.b;
            sb.append(oCDeviceSearchListener);
            Log.d("CastClientManager", sb.toString());
            oCDeviceSearchListener.setDeviceSearchListener(i4b);
            try {
                Result.Companion companion = Result.Companion;
                ox9.m();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("HeyDlnaCast", "startSearchDevice fail ", r1);
                ox9.q(i4b);
                ox9.d();
            }
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.dlna.heycastdlna.HeyDlnaCast", f = "HeyDlnaCast.kt", i = {0}, l = {423}, m = "release", n = {"this"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class h extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ ay9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ay9 ay9, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = ay9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.y(this);
        }
    }

    /* compiled from: HeyDlnaCast.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<e2l> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final e2l invoke() {
            return new e2l();
        }
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit A(t5a t5a, boolean z, boolean z2, Function0 function0) {
        o73 o73;
        StringBuilder sb = new StringBuilder("stopCast, castDevice=");
        sb.append(t5a);
        sb.append(" fromUser=");
        sb.append(z);
        sb.append(" changeToMirror=");
        cy9 cy9 = null;
        k3c.a(sb, z2, "HeyDlnaCast", null);
        this.n = function0;
        boolean z3 = false;
        a(1, t5a, 0);
        ox9 ox9 = this.r;
        ox9.q(this.t);
        if (t5a instanceof cy9) {
            cy9 = (cy9) t5a;
        }
        if (!(cy9 == null || (o73 = cy9.f3043a) == null)) {
            Log.d("CastClientManager", "disConnectDevice ");
            IHeyCastService iHeyCastService = ox9.l;
            if (iHeyCastService != null) {
                try {
                    z3 = iHeyCastService.disConnectDevice(fq4.a(o73));
                } catch (RemoteException e2) {
                    Log.e("CastClientManager", "e:" + e2.getLocalizedMessage());
                }
            }
            Boxing.boxBoolean(z3);
        }
        return Unit.INSTANCE;
    }

    public final void g(o1l o1l, boolean z) {
        String str;
        boolean z2;
        Uri uri = o1l.f7870a;
        if (uri != null) {
            str = uri.toString();
        } else {
            str = null;
        }
        kg8.e("HeyDlnaCast", "startPlayMedia replay=" + z + " uri=" + str, null);
        int i2 = 1;
        if (!z) {
            String str2 = this.u;
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && (StringsKt__StringsJVMKt.equals(this.u, str, true))) {
                kg8.e("HeyDlnaCast", "startPlayMedia no need to send the same uri.", null);
                return;
            }
        }
        ((e2l) this.o.getValue()).getClass();
        Intrinsics.checkNotNullParameter(o1l, "source");
        Uri uri2 = o1l.f7870a;
        String str3 = o1l.d;
        String str4 = o1l.c;
        int i3 = o1l.f / 1000;
        String str5 = o1l.e;
        int i4 = o1l.b;
        if (i4 != 1) {
            i2 = 2;
            if (i4 != 2) {
                i2 = 3;
                if (i4 != 3) {
                    i2 = -1;
                }
            }
        }
        ox9 ox9 = this.r;
        ox9.getClass();
        Log.d("CastClientManager", "startPlayMedia ");
        IHeyCastService iHeyCastService = ox9.l;
        if (iHeyCastService != null) {
            try {
                Log.d("ConvertUtil", "copyFromCastMediaSource");
                MediaSource mediaSource = new MediaSource();
                mediaSource.setAlbumName(null);
                mediaSource.setArtistName(null);
                mediaSource.setFileName(str3);
                mediaSource.setFileSuffix(str5);
                mediaSource.setLocalSourceUri(uri2);
                mediaSource.setMediaFileLength(0);
                mediaSource.setMediaType(i2);
                mediaSource.setMimeType(str4);
                mediaSource.setSourceApp("gallery");
                mediaSource.setStartPosition(i3);
                mediaSource.setTrackName(null);
                iHeyCastService.startPlayMedia(mediaSource);
            } catch (RemoteException e2) {
                Log.e("CastClientManager", "e:" + e2.getLocalizedMessage());
            }
        }
        this.u = str;
        w5a w5a = this.j;
        if (w5a != null) {
            w5a.e();
        }
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit q(t5a t5a) {
        cy9 cy9;
        o73 o73;
        Unit unit = null;
        kg8.e("HeyDlnaCast", "startCast, castDevice=" + t5a, null);
        a(0, t5a, 0);
        this.c = t5a;
        if (t5a instanceof cy9) {
            cy9 = (cy9) t5a;
        } else {
            cy9 = null;
        }
        if (!(cy9 == null || (o73 = cy9.f3043a) == null)) {
            ox9 ox9 = this.r;
            ox9.i(this.w);
            Log.d("CastClientManager", "connectDevice ");
            IHeyCastService iHeyCastService = ox9.l;
            if (iHeyCastService != null) {
                try {
                    iHeyCastService.connectDevice(fq4.a(o73));
                } catch (RemoteException e2) {
                    Log.e("CastClientManager", "e:" + e2.getLocalizedMessage());
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            a(4, t5a, 1);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    public final void s(un1.d dVar) {
        this.j = dVar;
        this.r.j(this.v);
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit stopSearch() {
        ox9 ox9 = this.r;
        ox9.getClass();
        Log.d("CastClientManager", "stopSearch ");
        IHeyCastService iHeyCastService = ox9.l;
        if (iHeyCastService != null) {
            try {
                iHeyCastService.stopSearch();
            } catch (RemoteException e2) {
                Log.e("CastClientManager", "e:" + e2.getLocalizedMessage());
            }
        }
        ox9.q(this.t);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.aiunit.vision.o42] */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0088, code lost:
        if (r9 == false) goto L_0x008c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0151  */
    @Override // com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(com.oplus.aiunit.vision.r5a r13, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
        // Method dump skipped, instructions count: 548
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ay9.t(com.oplus.aiunit.vision.r5a, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit w(boolean z) {
        ox9 ox9 = this.r;
        boolean b2 = ox9.b();
        boolean c2 = ox9.c();
        StringBuilder sb = new StringBuilder("startSearch isDeviceOpened=");
        sb.append(this.f);
        sb.append(" isHeyCastSdkInitialed=");
        cm0.b(sb, this.m, " hasAgreePrivacy=", b2, " hasPermission=");
        k3c.a(sb, c2, "HeyDlnaCast", null);
        if (!this.f || (b2 && c2)) {
            this.h.clear();
            boolean z2 = this.f;
            Stack<Runnable> stack = this.p;
            yd8 yd8 = this.q;
            if (!z2) {
                ox9.k(this.x);
                ox9.f(this.s);
                ox9.g();
                if (!stack.contains(yd8)) {
                    stack.push(yd8);
                }
            } else if (this.m) {
                yd8.run();
            } else if (b2) {
                kg8.e("HeyDlnaCast", "startSearch initSdk DISPLAY_CONTENT from startSearch", null);
                ox9.e(PsExtractor.VIDEO_STREAM_MASK);
                this.m = true;
                if (stack.contains(yd8)) {
                    stack.remove(yd8);
                }
                yd8.run();
            }
            return Unit.INSTANCE;
        }
        kg8.K("HeyDlnaCast", "startSearch interrupt by permission not granted!", null);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.ay9.h
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.oplus.aiunit.vision.ay9$h r0 = (com.oplus.aiunit.vision.ay9.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.ay9$h r0 = new com.oplus.aiunit.vision.ay9$h
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.vision.ay9 r4 = (com.oplus.aiunit.vision.ay9) r4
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
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "release isDeviceOpened="
            r5.<init>(r0)
            boolean r0 = r4.f
            r1 = 0
            java.lang.String r2 = "HeyDlnaCast"
            com.oplus.aiunit.vision.k3c.a(r5, r0, r2, r1)
            boolean r5 = r4.f
            if (r5 == 0) goto L_0x0061
            com.oplus.aiunit.vision.ox9 r5 = r4.r
            r5.d()
            r5 = 0
            r4.f = r5
            r4.m = r5
        L_0x0061:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ay9.y(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
