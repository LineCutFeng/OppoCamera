package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TalkBackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.TalkBackHelper$setItemDescriptionsForAlbumsBatch$1", f = "TalkBackHelper.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTalkBackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TalkBackHelper.kt\ncom/oplus/gallery/business_lib/helper/TalkBackHelper$setItemDescriptionsForAlbumsBatch$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,260:1\n215#2,2:261\n*S KotlinDebug\n*F\n+ 1 TalkBackHelper.kt\ncom/oplus/gallery/business_lib/helper/TalkBackHelper$setItemDescriptionsForAlbumsBatch$1\n*L\n122#1:261,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nsl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<Integer, String> $contentMap;
    final /* synthetic */ Map<Integer, qd5> $descriptionRequestMap;
    int label;

    /* compiled from: TalkBackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.TalkBackHelper$setItemDescriptionsForAlbumsBatch$1$2", f = "TalkBackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTalkBackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TalkBackHelper.kt\ncom/oplus/gallery/business_lib/helper/TalkBackHelper$setItemDescriptionsForAlbumsBatch$1$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,260:1\n215#2,2:261\n*S KotlinDebug\n*F\n+ 1 TalkBackHelper.kt\ncom/oplus/gallery/business_lib/helper/TalkBackHelper$setItemDescriptionsForAlbumsBatch$1$2\n*L\n135#1:261,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<Integer, String> $contentMap;
        final /* synthetic */ Map<Integer, qd5> $descriptionRequestMap;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<Integer, qd5> map, Map<Integer, String> map2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$descriptionRequestMap = map;
            this.$contentMap = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$descriptionRequestMap, this.$contentMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Map<Integer, qd5> map = this.$descriptionRequestMap;
                Map<Integer, String> map2 = this.$contentMap;
                for (Map.Entry<Integer, qd5> entry : map.entrySet()) {
                    int intValue = entry.getKey().intValue();
                    View view = entry.getValue().f8930a;
                    if (view != null) {
                        view.setContentDescription(map2.get(Boxing.boxInt(intValue)));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nsl(Map<Integer, qd5> map, Map<Integer, String> map2, Continuation<? super nsl> continuation) {
        super(2, continuation);
        this.$descriptionRequestMap = map;
        this.$contentMap = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nsl(this.$descriptionRequestMap, this.$contentMap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map<Integer, qd5> map = this.$descriptionRequestMap;
            Map<Integer, String> map2 = this.$contentMap;
            for (Map.Entry<Integer, qd5> entry : map.entrySet()) {
                int intValue = entry.getKey().intValue();
                qd5 value = entry.getValue();
                if (value.f8930a != null) {
                    map2.put(Boxing.boxInt(intValue), ghd.b(value.d, intValue, value.c, value.e, value.f));
                }
            }
            if (!this.$contentMap.isEmpty()) {
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.$descriptionRequestMap, this.$contentMap, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nsl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
