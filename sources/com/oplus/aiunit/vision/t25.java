package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Geocoder;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.gson.annotations.SerializedName;
import com.oplus.deepthinker.platform.server.IDeepThinkerBridge;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DTTravelApi.kt */
@SourceDebugExtension({"SMAP\nDTTravelApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1855#2,2:397\n1#3:399\n*S KotlinDebug\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi\n*L\n151#1:397,2\n*E\n"})
/* loaded from: classes9.dex */
public final class t25 {
    public static final LinkedHashSet e = new LinkedHashSet();

    /* renamed from: a  reason: collision with root package name */
    public final Context f10186a;
    public ec3 c;
    public final Lazy b = LazyKt.lazy(g.INSTANCE);
    public final Lazy d = LazyKt.lazy(new c(this));

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("atr")

        /* renamed from: a  reason: collision with root package name */
        private Map<String, ? extends List<Pair<Long, Long>>> f10187a;

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Map<java.lang.String, ? extends java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>>, java.util.Map<java.lang.String, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> */
        public final Map<String, List<Pair<Long, Long>>> a() {
            return this.f10187a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f10187a, ((a) obj).f10187a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10187a.hashCode();
        }

        public final String toString() {
            return q15.b(new StringBuilder("AttributeInRaw(attributeRawMap="), this.f10187a, ')');
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        @SerializedName("ai")

        /* renamed from: a  reason: collision with root package name */
        private long f10188a;
        @SerializedName("vd")
        private int b;
        @SerializedName("ts")
        private long c;
        @SerializedName(OpMergeEffect.EFFECT_NAME)
        private Map<Integer, String> d;

        public final Map<Integer, String> a() {
            return this.d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f10188a == bVar.f10188a && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.c, l65.a(this.b, Long.hashCode(this.f10188a) * 31, 31), 31);
            Map<Integer, String> map = this.d;
            if (map == null) {
                i = 0;
            } else {
                i = map.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AttributeItem(attributeId=");
            sb.append(this.f10188a);
            sb.append(", versionId=");
            sb.append(this.b);
            sb.append(", timestamp=");
            sb.append(this.c);
            sb.append(", output=");
            return q15.b(sb, this.d, ')');
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<wge> {
        final /* synthetic */ t25 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(t25 t25) {
            super(0);
            this.this$0 = t25;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wge invoke() {
            return new wge(this.this$0.f10186a);
        }
    }

    /* compiled from: DTTravelApi.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.travel.DTTravelApi", f = "DTTravelApi.kt", i = {0}, l = {283}, m = "executeGeocode", n = {"location"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ t25 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(t25 t25, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = t25;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(0.0d, 0.0d, false, this);
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeGeocode, geocode unavailable";
        }
    }

    /* compiled from: DTTravelApi.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.travel.DTTravelApi$executeGeocode$3", f = "DTTravelApi.kt", i = {0}, l = {397}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nDTTravelApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi$executeGeocode$3\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,396:1\n314#2,11:397\n*S KotlinDebug\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi$executeGeocode$3\n*L\n284#1:397,11\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ boolean $isResidence;
        final /* synthetic */ double $latitude;
        final /* synthetic */ Ref.ObjectRef<String> $location;
        final /* synthetic */ double $longitude;
        double D$0;
        double D$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        final /* synthetic */ t25 this$0;

        /* compiled from: DTTravelApi.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Geocoder.GeocodeListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f10189a;
            public final /* synthetic */ Ref.ObjectRef<String> b;
            public final /* synthetic */ t25 c;
            public final /* synthetic */ CancellableContinuation<String> d;

            public a(boolean z, Ref.ObjectRef objectRef, t25 t25, CancellableContinuationImpl cancellableContinuationImpl) {
                this.f10189a = z;
                this.b = objectRef;
                this.c = t25;
                this.d = cancellableContinuationImpl;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARNING: Removed duplicated region for block: B:14:0x0028  */
            /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onGeocode(java.util.List<android.location.Address> r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "addresss"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
                    android.location.Address r6 = (android.location.Address) r6
                    if (r6 == 0) goto L_0x00a4
                    java.lang.String r0 = r6.getCountryName()
                    r1 = 1
                    r2 = 0
                    if (r0 == 0) goto L_0x0025
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length()
                    if (r0 <= 0) goto L_0x0020
                    r0 = r1
                    goto L_0x0021
                L_0x0020:
                    r0 = r2
                L_0x0021:
                    if (r0 != r1) goto L_0x0025
                    r0 = r1
                    goto L_0x0026
                L_0x0025:
                    r0 = r2
                L_0x0026:
                    if (r0 == 0) goto L_0x00a4
                    boolean r0 = r5.f10189a
                    if (r0 == 0) goto L_0x003a
                    java.util.LinkedHashSet r0 = com.oplus.aiunit.vision.t25.e
                    java.lang.String r3 = r6.getCountryName()
                    java.lang.String r4 = "getCountryName(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                    r0.add(r3)
                L_0x003a:
                    java.util.LinkedHashSet r0 = com.oplus.aiunit.vision.t25.e
                    java.lang.String r3 = r6.getCountryName()
                    boolean r0 = r0.contains(r3)
                    if (r0 == 0) goto L_0x0090
                    com.oplus.aiunit.vision.t25 r0 = r5.c
                    r0.getClass()
                    java.lang.String r0 = r6.getCountryName()
                    java.lang.String r3 = r6.getAdminArea()
                    java.lang.String r6 = r6.getLocality()
                    if (r3 == 0) goto L_0x0062
                    int r4 = r3.length()
                    if (r4 != 0) goto L_0x0060
                    goto L_0x0062
                L_0x0060:
                    r4 = r2
                    goto L_0x0063
                L_0x0062:
                    r4 = r1
                L_0x0063:
                    if (r4 != 0) goto L_0x008d
                    if (r6 == 0) goto L_0x006f
                    int r4 = r6.length()
                    if (r4 != 0) goto L_0x006e
                    goto L_0x006f
                L_0x006e:
                    r1 = r2
                L_0x006f:
                    if (r1 == 0) goto L_0x0072
                    goto L_0x008d
                L_0x0072:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    r1.append(r0)
                    r0 = 47
                    r1.append(r0)
                    r1.append(r3)
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r6 = r1.toString()
                    goto L_0x0097
                L_0x008d:
                    java.lang.String r6 = ""
                    goto L_0x0097
                L_0x0090:
                    java.lang.String r6 = r6.getCountryName()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                L_0x0097:
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5.b
                    r0.element = r6
                    java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
                    kotlinx.coroutines.CancellableContinuation<java.lang.String> r5 = r5.d
                    r5.resumeWith(r6)
                L_0x00a4:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t25.f.a.onGeocode(java.util.List):void");
            }
        }

        /* compiled from: DTTravelApi.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "executeGeocode exception, " + this.$it;
            }
        }

        /* compiled from: DTTravelApi.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function1<Throwable, Unit> {
            public static final c INSTANCE = new c();

            /* compiled from: DTTravelApi.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "executeGeocode, time out, Geocoder request cancelled";
                }
            }

            public c() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke(th);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                kg8.H("DTTravelApi", 3, a.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(t25 t25, double d, double d2, boolean z, Ref.ObjectRef<String> objectRef, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = t25;
            this.$latitude = d;
            this.$longitude = d2;
            this.$isResidence = z;
            this.$location = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.this$0, this.$latitude, this.$longitude, this.$isResidence, this.$location, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                t25 t25 = this.this$0;
                double d = this.$latitude;
                double d2 = this.$longitude;
                boolean z2 = this.$isResidence;
                Ref.ObjectRef<String> objectRef = this.$location;
                this.L$0 = (CoroutineScope) this.L$0;
                this.L$1 = t25;
                this.L$2 = objectRef;
                this.D$0 = d;
                this.D$1 = d2;
                this.Z$0 = z2;
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                try {
                    Result.Companion companion = Result.Companion;
                    Geocoder geocoder = new Geocoder(t25.f10186a, Locale.getDefault());
                    if (!z2) {
                        z = false;
                    }
                    geocoder.getFromLocation(d, d2, 1, new a(z, objectRef, t25, cancellableContinuationImpl));
                    obj2 = Result.m99constructorimpl(geocoder);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                if (r1 != null) {
                    kg8.c("DTTravelApi", 3, new b(r1));
                    cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(objectRef.element));
                }
                cancellableContinuationImpl.invokeOnCancellation(c.INSTANCE);
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$2;
                t25 t252 = (t25) this.L$1;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<HandlerThread> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return new HandlerThread("DTHandlerThread");
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ IDeepThinkerBridge $bridge;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(IDeepThinkerBridge iDeepThinkerBridge) {
            super(0);
            this.$bridge = iDeepThinkerBridge;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init DTTravelApi, get bridge:" + this.$bridge;
        }
    }

    public t25(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10186a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.RequiresApi(33)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(double r16, double r18, boolean r20, kotlin.coroutines.Continuation<? super java.lang.String> r21) {
        /*
            r15 = this;
            r0 = r21
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.t25.d
            if (r1 == 0) goto L_0x0016
            r1 = r0
            com.oplus.aiunit.vision.t25$d r1 = (com.oplus.aiunit.vision.t25.d) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0016
            int r2 = r2 - r3
            r1.label = r2
            r3 = r15
            goto L_0x001c
        L_0x0016:
            com.oplus.aiunit.vision.t25$d r1 = new com.oplus.aiunit.vision.t25$d
            r3 = r15
            r1.<init>(r15, r0)
        L_0x001c:
            java.lang.Object r0 = r1.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r12 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r12) goto L_0x0031
            java.lang.Object r1 = r1.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x0071
        L_0x0031:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0039:
            kotlin.jvm.internal.Ref$ObjectRef r0 = com.oplus.aiunit.vision.ou8.b(r0)
            java.lang.String r2 = ""
            r0.element = r2
            boolean r2 = android.location.Geocoder.isPresent()
            if (r2 != 0) goto L_0x0052
            r1 = 3
            com.oplus.aiunit.vision.t25$e r2 = com.oplus.aiunit.vision.t25.e.INSTANCE
            java.lang.String r3 = "DTTravelApi"
            com.oplus.aiunit.vision.kg8.H(r3, r1, r2)
            T r0 = r0.element
            return r0
        L_0x0052:
            com.oplus.aiunit.vision.t25$f r13 = new com.oplus.aiunit.vision.t25$f
            r10 = 0
            r2 = r13
            r3 = r15
            r4 = r16
            r6 = r18
            r8 = r20
            r9 = r0
            r2.<init>(r3, r4, r6, r8, r9, r10)
            r1.L$0 = r0
            r1.label = r12
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r2, r13, r1)
            if (r1 != r11) goto L_0x006e
            return r11
        L_0x006e:
            r14 = r1
            r1 = r0
            r0 = r14
        L_0x0071:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0079
            T r0 = r1.element
            java.lang.String r0 = (java.lang.String) r0
        L_0x0079:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t25.a(double, double, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        Lazy lazy = this.b;
        ((HandlerThread) lazy.getValue()).start();
        ec3 ec3 = new ec3(this.f10186a, Executors.newFixedThreadPool(3), new Handler(((HandlerThread) lazy.getValue()).getLooper()));
        this.c = ec3;
        ((wge) this.d.getValue()).c.f13288a = new Supplier() { // from class: com.oplus.aiunit.vision.s25
            /* JADX WARNING: Removed duplicated region for block: B:14:0x0032  */
            /* JADX WARNING: Removed duplicated region for block: B:15:0x0034  */
            /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
            @Override // java.util.function.Supplier
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object get() {
                /*
                    r10 = this;
                    com.oplus.aiunit.vision.ec3 r10 = com.oplus.aiunit.vision.ec3.this
                    java.lang.String r0 = "$it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    r10.getClass()
                    java.lang.String r0 = "getDeepThinkerBridge start"
                    java.lang.String r1 = "ClientConnection"
                    com.oplus.aiunit.vision.m8j.d(r1, r0)
                    com.oplus.deepthinker.platform.server.IDeepThinkerBridge r0 = r10.h
                    r2 = 3
                    if (r0 != 0) goto L_0x00c1
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.oplus.aiunit.vision.ec3.m
                    java.util.concurrent.locks.Lock r3 = r0.readLock()
                    r3.lock()
                    int r3 = r10.j     // Catch: all -> 0x00b6
                    r4 = 1
                    r5 = 0
                    r6 = 2
                    if (r3 == r6) goto L_0x002d
                    int r3 = r10.j     // Catch: all -> 0x00b6
                    if (r3 != r4) goto L_0x002b
                    goto L_0x002d
                L_0x002b:
                    r3 = r5
                    goto L_0x002e
                L_0x002d:
                    r3 = r4
                L_0x002e:
                    com.oplus.deepthinker.platform.server.IDeepThinkerBridge r7 = r10.h     // Catch: all -> 0x00b6
                    if (r7 != 0) goto L_0x0034
                    r7 = r4
                    goto L_0x0035
                L_0x0034:
                    r7 = r5
                L_0x0035:
                    java.util.concurrent.locks.Lock r0 = r0.readLock()
                    r0.unlock()
                    if (r7 == 0) goto L_0x00c1
                    r7 = 2
                    if (r3 == 0) goto L_0x0061
                    java.util.concurrent.CountDownLatch r0 = r10.k     // Catch: Exception -> 0x004d
                    if (r0 == 0) goto L_0x00c1
                    java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS     // Catch: Exception -> 0x004d
                    r0.await(r7, r3)     // Catch: Exception -> 0x004d
                    goto L_0x00c1
                L_0x004d:
                    r0 = move-exception
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    java.lang.String r4 = "tryConnect: "
                    r3.<init>(r4)
                    r3.append(r0)
                    java.lang.String r0 = r3.toString()
                    com.oplus.aiunit.vision.m8j.g(r1, r0)
                    goto L_0x00c1
                L_0x0061:
                    java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
                    r0.<init>(r4)
                    java.util.concurrent.Executor r3 = r10.b
                    com.oplus.aiunit.vision.g9n r9 = new com.oplus.aiunit.vision.g9n
                    r9.<init>(r2, r10, r0)
                    r3.execute(r9)
                    android.os.Looper r3 = android.os.Looper.getMainLooper()
                    android.os.Looper r9 = android.os.Looper.myLooper()
                    if (r3 != r9) goto L_0x007b
                    goto L_0x007c
                L_0x007b:
                    r4 = r5
                L_0x007c:
                    java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS     // Catch: InterruptedException -> 0x0082
                    r0.await(r7, r3)     // Catch: InterruptedException -> 0x0082
                    goto L_0x0089
                L_0x0082:
                    r0 = move-exception
                    java.lang.String r3 = "tryConnect: interrupted."
                    com.oplus.aiunit.vision.m8j.c(r1, r3, r0)
                L_0x0089:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r3 = "tryConnect: end. On "
                    r0.<init>(r3)
                    if (r4 == 0) goto L_0x0096
                    java.lang.String r3 = "Main"
                    goto L_0x0098
                L_0x0096:
                    java.lang.String r3 = "Async"
                L_0x0098:
                    r0.append(r3)
                    java.lang.String r3 = " Thread, connect "
                    r0.append(r3)
                    int r3 = r10.j
                    if (r3 != r6) goto L_0x00a8
                    java.lang.String r3 = "success."
                    goto L_0x00ab
                L_0x00a8:
                    java.lang.String r3 = "timeout."
                L_0x00ab:
                    r0.append(r3)
                    java.lang.String r0 = r0.toString()
                    com.oplus.aiunit.vision.m8j.d(r1, r0)
                    goto L_0x00c1
                L_0x00b6:
                    r10 = move-exception
                    java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.oplus.aiunit.vision.ec3.m
                    java.util.concurrent.locks.Lock r0 = r0.readLock()
                    r0.unlock()
                    throw r10
                L_0x00c1:
                    com.oplus.deepthinker.platform.server.IDeepThinkerBridge r10 = r10.h
                    java.lang.String r0 = "getDeepThinkerBridge end"
                    com.oplus.aiunit.vision.m8j.d(r1, r0)
                    com.oplus.aiunit.vision.t25$h r0 = new com.oplus.aiunit.vision.t25$h
                    r0.<init>(r10)
                    java.lang.String r1 = "DTTravelApi"
                    com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s25.get():java.lang.Object");
            }
        };
    }
}
