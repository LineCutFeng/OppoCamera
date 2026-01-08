package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumPushProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.push.SharedAlbumPushProcessor$onAlbumListUpdate$1", f = "SharedAlbumPushProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class wek extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    /* compiled from: SharedAlbumPushProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<QuerySharedAlbumListResponse, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
            invoke(querySharedAlbumListResponse);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SharedAlbumPushProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(int i, String str) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }

    public wek(Continuation<? super wek> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wek(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            new mdk().f(20, "", 0, a.INSTANCE, b.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wek) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
