package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TrackHelper.kt */
/* loaded from: classes11.dex */
public final class xmm {
    public static Bitmap f;
    public static long i;

    /* renamed from: a  reason: collision with root package name */
    public static final xmm f12190a = new xmm();
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);
    public static long c = 1000000;
    public static float d = 1.0f;
    public static ScrollMode e = ScrollMode.NONE;
    public static final HashMap<Long, Triple<Integer, String, Long>> g = new HashMap<>();
    public static final HashMap<Triple<Integer, String, Long>, Bitmap> h = new HashMap<>();

    /* compiled from: TrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.track.util.TrackHelper", f = "TrackHelper.kt", i = {0}, l = {276}, m = "fetchFirstThumbnail", n = {"this"}, s = {"L$0"})
    /* loaded from: classes11.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ xmm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xmm xmm, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = xmm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, 0, this);
        }
    }

    /* compiled from: TrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.track.util.TrackHelper$fetchFirstThumbnail$2", f = "TrackHelper.kt", i = {}, l = {CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/TrackHelper$fetchFirstThumbnail$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,428:1\n314#2,11:429\n*S KotlinDebug\n*F\n+ 1 TrackHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/TrackHelper$fetchFirstThumbnail$2\n*L\n277#1:429,11\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $trim;
        final /* synthetic */ brc $videoClip;
        long J$0;
        Object L$0;
        int label;

        /* compiled from: TrackHelper.kt */
        /* loaded from: classes11.dex */
        public static final class a implements NvsIconGenerator.IconCallback {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CancellableContinuation<Unit> f12191a;
            public final /* synthetic */ NvsIconGenerator b;

            /* compiled from: TrackHelper.kt */
            /* renamed from: com.oplus.aiunit.vision.xmm$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes11.dex */
            public static final class C0564a extends Lambda implements Function0<String> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ long $taskId;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0564a(long j, Bitmap bitmap) {
                    super(0);
                    this.$taskId = j;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[fetchFirstThumbnail] received: taskId = " + this.$taskId + ", bitmap = " + this.$bitmap;
                }
            }

            public a(CancellableContinuationImpl cancellableContinuationImpl, NvsIconGenerator nvsIconGenerator) {
                this.f12191a = cancellableContinuationImpl;
                this.b = nvsIconGenerator;
            }

            @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
            public final void onIconReady(Bitmap bitmap, long j, long j2) {
                kg8.c("TrackHelper", 3, new C0564a(j2, bitmap));
                CancellableContinuation<Unit> cancellableContinuation = this.f12191a;
                if (cancellableContinuation.isActive()) {
                    xmm xmm = xmm.f12190a;
                    xmm.getClass();
                    if (xmm.f == null) {
                        xmm.getClass();
                        xmm.f = bitmap;
                    }
                    Result.Companion companion = Result.Companion;
                    cancellableContinuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
                }
                NvsIconGenerator nvsIconGenerator = this.b;
                nvsIconGenerator.release();
                nvsIconGenerator.setIconCallback(null);
            }
        }

        /* compiled from: TrackHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.xmm$b$b  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0565b extends Lambda implements Function0<String> {
            final /* synthetic */ long $taskId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0565b(long j) {
                super(0);
                this.$taskId = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[fetchFirstThumbnail] start: taskId = " + this.$taskId;
            }
        }

        /* compiled from: TrackHelper.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function1<Throwable, Unit> {
            final /* synthetic */ NvsIconGenerator $iconGenerator;
            final /* synthetic */ long $taskId;

            /* compiled from: TrackHelper.kt */
            /* loaded from: classes11.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ long $taskId;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j) {
                    super(0);
                    this.$taskId = j;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[fetchFirstThumbnail] cancelled: taskId = " + this.$taskId;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(NvsIconGenerator nvsIconGenerator, long j) {
                super(1);
                this.$iconGenerator = nvsIconGenerator;
                this.$taskId = j;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke(th);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                kg8.c("TrackHelper", 3, new a(this.$taskId));
                this.$iconGenerator.setIconCallback(null);
                this.$iconGenerator.release();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(brc brc, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$videoClip = brc;
            this.$trim = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$videoClip, this.$trim, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                brc brc = this.$videoClip;
                long j = this.$trim;
                this.L$0 = brc;
                this.J$0 = j;
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
                nvsIconGenerator.setIconCallback(new a(cancellableContinuationImpl, nvsIconGenerator));
                if ((brc.V & 4) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i2 = 9;
                }
                long icon = nvsIconGenerator.getIcon(brc.k, j, i2);
                kg8.c("TrackHelper", 3, new C0565b(icon));
                cancellableContinuationImpl.invokeOnCancellation(new c(nvsIconGenerator, icon));
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                brc brc2 = (brc) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TrackHelper.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fetchFirstThumbnail] timeout after 3000 ms";
        }
    }

    /* compiled from: TrackHelper.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.edit_timeline_view_size_for_compute));
        }
    }

    public static double a() {
        return (((double) ((Number) b.getValue()).intValue()) / ((double) c)) / 1.5d;
    }

    @JvmStatic
    public static final long c(long j) {
        f12190a.getClass();
        return Math.round((((double) j) / a()) / ((double) d));
    }

    public static long d(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.round(((double) j) / a());
    }

    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "getLengthByDuration", imports = {}))
    public static long e(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f(j);
    }

    @JvmStatic
    public static final long f(long j) {
        f12190a.getClass();
        return Math.round(((double) j) * a() * ((double) d));
    }

    public static long g(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.round(((double) j) * a());
    }

    public static void h() {
        d = 1.0f;
        e = ScrollMode.NONE;
        c = 1000000;
        i = 0;
        HashMap<Long, Triple<Integer, String, Long>> hashMap = g;
        for (Map.Entry<Long, Triple<Integer, String, Long>> entry : hashMap.entrySet()) {
            entry.getKey().longValue();
        }
        hashMap.clear();
        h.clear();
        f = null;
    }

    @JvmStatic
    public static final void i(String str, Bitmap bitmap, long j, int i2) {
        Intrinsics.checkNotNullParameter(str, "mediaPath");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Triple<Integer, String, Long> triple = new Triple<>(Integer.valueOf(i2), str, Long.valueOf(j));
        HashMap<Triple<Integer, String, Long>, Bitmap> hashMap = h;
        boolean containsKey = hashMap.containsKey(triple);
        if (!containsKey) {
            f12190a.getClass();
            Iterator<Map.Entry<Long, Triple<Integer, String, Long>>> it = g.entrySet().iterator();
            while (it.hasNext()) {
                Triple<Integer, String, Long> value = it.next().getValue();
                if (value.getFirst().intValue() == i2 && (!Intrinsics.areEqual(value.getSecond(), str) || value.getThird().longValue() != j)) {
                    it.remove();
                    break;
                }
            }
            Iterator<Map.Entry<Triple<Integer, String, Long>, Bitmap>> it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Triple<Integer, String, Long> key = it2.next().getKey();
                if (key.getFirst().intValue() == i2 && (!Intrinsics.areEqual(key.getSecond(), str) || key.getThird().longValue() != j)) {
                    it2.remove();
                    break;
                }
            }
        }
        kg8.b("TrackHelper", 3, "[updateClipThumbnail] hasOld = " + containsKey + ", clipIndex = " + i2 + ", trimIn = " + j + ", mediaPath = " + str + ", bitmap = " + bitmap);
        hashMap.put(triple, bitmap);
        if (i2 == 0) {
            f = bitmap;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.brc r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.xmm.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.oplus.aiunit.vision.xmm$a r0 = (com.oplus.aiunit.vision.xmm.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.xmm$a r0 = new com.oplus.aiunit.vision.xmm$a
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.vision.xmm r4 = (com.oplus.aiunit.vision.xmm) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x004b
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.aiunit.vision.xmm$b r8 = new com.oplus.aiunit.vision.xmm$b
            r2 = 0
            r8.<init>(r5, r6, r2)
            r0.L$0 = r4
            r0.label = r3
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r8 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r8, r0)
            if (r8 != r1) goto L_0x004b
            return r1
        L_0x004b:
            kotlin.Unit r8 = (kotlin.Unit) r8
            if (r8 != 0) goto L_0x0057
            r4 = 3
            com.oplus.aiunit.vision.xmm$c r5 = com.oplus.aiunit.vision.xmm.c.INSTANCE
            java.lang.String r6 = "TrackHelper"
            com.oplus.aiunit.vision.kg8.H(r6, r4, r5)
        L_0x0057:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xmm.b(com.oplus.aiunit.vision.brc, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
