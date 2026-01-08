package com.oplus.gallery.foundation.tracing;

import android.content.Context;
import android.util.Base64;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.tracing.a;
import com.oplus.gallery.foundation.tracing.track.LinkTrack;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.tracing.track.StatisticTrack;
import com.oplus.gallery.foundation.tracing.track.Track;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;

/* compiled from: TrackLifecycleCallback.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackLifecycleCallback$restoreTracks$1", f = "TrackLifecycleCallback.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTrackLifecycleCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackLifecycleCallback.kt\ncom/oplus/gallery/foundation/tracing/TrackLifecycleCallback$restoreTracks$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1855#2,2:181\n*S KotlinDebug\n*F\n+ 1 TrackLifecycleCallback.kt\ncom/oplus/gallery/foundation/tracing/TrackLifecycleCallback$restoreTracks$1\n*L\n147#1:181,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TrackLifecycleCallback$restoreTracks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TrackLifecycleCallback$restoreTracks$1(a aVar, Continuation<? super TrackLifecycleCallback$restoreTracks$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackLifecycleCallback$restoreTracks$1(this.this$0, continuation);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, java.lang.Object, com.oplus.gallery.foundation.tracing.track.SingleTrack] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        BufferedInputStream bufferedInputStream;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        th = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            FileInputStream openFileInput = context.openFileInput(a.C0770a.a());
            Intrinsics.checkNotNullExpressionValue(openFileInput, "openFileInput(...)");
            if (openFileInput instanceof BufferedInputStream) {
                bufferedInputStream = (BufferedInputStream) openFileInput;
            } else {
                bufferedInputStream = new BufferedInputStream(openFileInput, 8192);
            }
            a aVar = this.this$0;
            try {
                byte[] decode = Base64.decode(ByteStreamsKt.readBytes(bufferedInputStream), 2);
                Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                Object fromJson = aVar.d.fromJson(StringsKt.decodeToString(decode), new TypeToken<ArrayList<Track>>() { // from class: com.oplus.gallery.foundation.tracing.TrackLifecycleCallback$restoreTracks$1$list$1$1
                }.getType());
                if (fromJson instanceof ArrayList) {
                    list = (ArrayList) fromJson;
                } else {
                    list = th;
                }
                if (list != null) {
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    context2.deleteFile(a.C0770a.a());
                } else {
                    list = CollectionsKt.emptyList();
                }
                it = list.iterator();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else if (i == 1) {
            it = (Iterator) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            Track track = (Track) it.next();
            ynm ynm = kom.b;
            StatisticTrack statisticTrack = (StatisticTrack) ynm.d(Reflection.getOrCreateKotlinClass(StatisticTrack.class), track.getTrackId());
            if (track instanceof StatisticTrack) {
                if (statisticTrack != null) {
                    Set<String> trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease = statisticTrack.getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease();
                    Set<String> trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease2 = ((StatisticTrack) track).getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease();
                    Intrinsics.checkNotNullExpressionValue(trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease2, "<get-trackIdSet>(...)");
                    trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease.addAll(trackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease2);
                    StatisticTrack.save$default(statisticTrack, th, 1, th);
                } else {
                    ynm.a(Reflection.getOrCreateKotlinClass(StatisticTrack.class), track);
                }
                this.L$0 = it;
                this.label = 1;
                if (YieldKt.yield(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if ((track instanceof LinkTrack) && statisticTrack == null) {
                ynm.a(Reflection.getOrCreateKotlinClass(LinkTrack.class), track);
            } else if ((track instanceof SingleTrack) && statisticTrack == null) {
                ynm.a(Reflection.getOrCreateKotlinClass(SingleTrack.class), track);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TrackLifecycleCallback$restoreTracks$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
