package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.rcm;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelinePreLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelinePreLoader$preloadLastBitmap$1$2", f = "TimelinePreLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xcm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $dateModified;
    final /* synthetic */ String $extra;
    final /* synthetic */ String $it;
    final /* synthetic */ int $mediaId;
    final /* synthetic */ rcm.c $swConfig;
    int label;

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $dateModified;
        final /* synthetic */ String $extra;
        final /* synthetic */ String $it;
        final /* synthetic */ int $mediaId;
        final /* synthetic */ rcm.c $swConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str, rcm.c cVar, long j, String str2) {
            super(0);
            this.$mediaId = i;
            this.$it = str;
            this.$swConfig = cVar;
            this.$dateModified = j;
            this.$extra = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ConcurrentHashMap<Integer, rcm.b> concurrentHashMap = rcm.b;
            if (concurrentHashMap != null && !concurrentHashMap.containsKey(Integer.valueOf(this.$mediaId))) {
                String m = com.oplus.gallery.standard_lib.file.utils.a.m(this.$it);
                Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
                Bitmap a2 = rcm.a(m);
                if (a2 != null) {
                    int i = this.$mediaId;
                    rcm.c cVar = this.$swConfig;
                    long j = this.$dateModified;
                    String str = this.$extra;
                    String str2 = this.$it;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.put(Integer.valueOf(i), new rcm.b(i, cVar.c(), cVar.b(), a2, j, str, str2));
                    }
                    rcm.c++;
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xcm(int i, String str, rcm.c cVar, long j, String str2, Continuation<? super xcm> continuation) {
        super(2, continuation);
        this.$mediaId = i;
        this.$it = str;
        this.$swConfig = cVar;
        this.$dateModified = j;
        this.$extra = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xcm(this.$mediaId, this.$it, this.$swConfig, this.$dateModified, this.$extra, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "PreloadLastBitmap-");
            b.append(this.$mediaId);
            qi8.b(b.toString(), new a(this.$mediaId, this.$it, this.$swConfig, this.$dateModified, this.$extra));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xcm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
