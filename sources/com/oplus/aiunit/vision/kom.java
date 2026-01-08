package com.oplus.aiunit.vision;

import com.oplus.aiunit.aikit.base.utils.Tracker;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.tracing.track.StatisticTrack;
import com.oplus.gallery.foundation.tracing.track.Track;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: Tracker.kt */
/* loaded from: classes9.dex */
public final class kom {
    public static com.oplus.gallery.foundation.tracing.a h;
    public static Function0<Boolean> i;

    /* renamed from: a  reason: collision with root package name */
    public static final kom f6412a = new kom();
    @JvmField
    public static final ynm b = new ynm();
    public static Function0<? extends Map<String, String>> c = b.INSTANCE;
    public static final knm d = new knm();
    public static Set<String> e = SetsKt.emptySet();
    public static boolean f = true;
    public static boolean g = true;
    public static final CountDownLatch j = new CountDownLatch(1);
    public static volatile boolean k = true;

    /* compiled from: Tracker.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.tracing.Tracker$1", f = "Tracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                kg8.e(Tracker.TAG, "Tracker: is waiting ", null);
                try {
                    Result.Companion companion = Result.Companion;
                    kom.j.await();
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
                if (r3 != null) {
                    kg8.o(Tracker.TAG, "Tracker init: ", r3);
                }
                kg8.e(Tracker.TAG, "Tracker: waiting end", null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: Tracker.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ConcurrentHashMap<String, String>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, String> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: Tracker.kt */
    @SourceDebugExtension({"SMAP\nTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tracker.kt\ncom/oplus/gallery/foundation/tracing/Tracker$send$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1855#2,2:128\n*S KotlinDebug\n*F\n+ 1 Tracker.kt\ncom/oplus/gallery/foundation/tracing/Tracker$send$1\n*L\n117#1:128,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<hmm> {
        final /* synthetic */ Track $track;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Track track) {
            super(0);
            this.$track = track;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hmm invoke() {
            if (!kom.f) {
                Track track = this.$track;
                if ((track instanceof SingleTrack) && kom.e.contains(track.getType())) {
                    kom.b.e(Reflection.getOrCreateKotlinClass(SingleTrack.class), this.$track.getTrackId());
                    return null;
                }
            }
            if (!kom.g) {
                Track track2 = this.$track;
                if ((track2 instanceof StatisticTrack) && kom.e.contains(track2.getType())) {
                    Set<String> trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease = ((StatisticTrack) this.$track).getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease();
                    Intrinsics.checkNotNullExpressionValue(trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease, "<get-trackIdSet>(...)");
                    for (String str : trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease) {
                        ynm ynm = kom.b;
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SingleTrack.class);
                        Intrinsics.checkNotNull(str);
                        ynm.e(orCreateKotlinClass, str);
                    }
                    kom.b.e(Reflection.getOrCreateKotlinClass(StatisticTrack.class), this.$track.getTrackId());
                    return null;
                }
            }
            return this.$track.pack$libtracing_opporealmeDeviceallDomesticApilevelallRelease();
        }
    }

    static {
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new a(null), 3, null);
    }

    public static void a(Track track) {
        Intrinsics.checkNotNullParameter(track, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        if (k) {
            knm knm = d;
            c cVar = new c(track);
            knm.getClass();
            Intrinsics.checkNotNullParameter(cVar, "func");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new jnm(knm, cVar, null), 3, null);
        }
    }
}
