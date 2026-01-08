package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.tracing.track.Track;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: TrackStore.kt */
@SourceDebugExtension({"SMAP\nTrackStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackStore.kt\ncom/oplus/gallery/foundation/tracing/TrackStore\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,150:1\n215#2,2:151\n*S KotlinDebug\n*F\n+ 1 TrackStore.kt\ncom/oplus/gallery/foundation/tracing/TrackStore\n*L\n64#1:151,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ynm {

    /* renamed from: a */
    public final ArrayMap f12637a = new ArrayMap();

    /* compiled from: TrackStore.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<KClass<?>, Map<String, Track>> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Map<String, Track> invoke(KClass<?> kClass) {
            Intrinsics.checkNotNullParameter(kClass, "it");
            return new ArrayMap();
        }
    }

    /* compiled from: TrackStore.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackStore$createSingleTrack$1", f = "TrackStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTrackStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackStore.kt\ncom/oplus/gallery/foundation/tracing/TrackStore$createSingleTrack$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<SingleTrack, Unit> $func;
        final /* synthetic */ SingleTrack $track;
        int label;
        final /* synthetic */ ynm this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.tracing.track.SingleTrack, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ynm ynm, SingleTrack singleTrack, Function1<? super SingleTrack, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = ynm;
            this.$track = singleTrack;
            this.$func = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$track, this.$func, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.a(Reflection.getOrCreateKotlinClass(SingleTrack.class), this.$track);
                Function1<SingleTrack, Unit> function1 = this.$func;
                if (function1 != null) {
                    function1.invoke(this.$track);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TrackStore.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<KClass<?>, Map<String, Track>> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final Map<String, Track> invoke(KClass<?> kClass) {
            Intrinsics.checkNotNullParameter(kClass, "it");
            return new ArrayMap();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.aiunit.vision.ynm */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SingleTrack c(ynm ynm, String str, String str2, SingleTrackTemplate singleTrackTemplate, boolean z, Function1 function1, int i) {
        if ((i & 4) != 0) {
            singleTrackTemplate = new DcsSingleTrackTemplate();
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        return ynm.b(str, str2, singleTrackTemplate, z, function1);
    }

    public final synchronized <T extends Track> void a(KClass<T> kClass, T t) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(t, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        V computeIfAbsent = this.f12637a.computeIfAbsent(kClass, new bl1(a.INSTANCE, 1));
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        ((Map) computeIfAbsent).put(t.getTrackId(), t);
    }

    public final SingleTrack b(String str, String str2, SingleTrackTemplate singleTrackTemplate, boolean z, @WorkerThread Function1<? super SingleTrack, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(singleTrackTemplate, "template");
        SingleTrack singleTrack = new SingleTrack(str, str2, singleTrackTemplate, z);
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b(this, singleTrack, function1, null), 3, null);
        return singleTrack;
    }

    public final synchronized <T extends Track> T d(KClass<? extends T> kClass, String str) {
        T t;
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(str, "trackId");
        Object obj = ((Map) this.f12637a.computeIfAbsent(kClass, new yfc(c.INSTANCE, 1))).get(str);
        if (obj instanceof Track) {
            t = (T) ((Track) obj);
        } else {
            t = null;
        }
        return t;
    }

    public final synchronized void e(KClass kClass, String str) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(str, "trackId");
        Map map = (Map) this.f12637a.get(kClass);
        if (map != null) {
            Track track = (Track) map.remove(str);
        }
    }
}
