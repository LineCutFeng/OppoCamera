package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$addUserActionCommon$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class s8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $argsMap;
    final /* synthetic */ String $eventID;
    int label;

    /* compiled from: PictureEditTrackHelper.kt */
    @SourceDebugExtension({"SMAP\nPictureEditTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper$addUserActionCommon$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n1#2:688\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ Map<String, String> $argsMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, String> map) {
            super(1);
            this.$argsMap = map;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            Map<String, String> map = this.$argsMap;
            if (map != null) {
                singleTrack.putProperties(map);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s8h(String str, Map<String, String> map, Continuation<? super s8h> continuation) {
        super(2, continuation);
        this.$eventID = str;
        this.$argsMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s8h(this.$eventID, this.$argsMap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ynm.c(kom.b, this.$eventID, "2006007", new DcsSingleTrackTemplate(), false, new a(this.$argsMap), 8).save();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
