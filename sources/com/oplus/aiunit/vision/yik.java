package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import java.util.ArrayList;
import java.util.List;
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

/* compiled from: SharedSyncDMHelper.kt */
@DebugMetadata(c = "com.oplus.sharealbum.helper.SharedSyncDMHelper$getSharedAlbums$1", f = "SharedSyncDMHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class yik extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ mdk $repository;
    int label;

    /* compiled from: SharedSyncDMHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<QuerySharedAlbumListResponse, Unit> {
        final /* synthetic */ mdk $repository;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mdk mdk) {
            super(1);
            this.$repository = mdk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
            invoke(querySharedAlbumListResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
            List<SharedAlbumResponse> list;
            if (querySharedAlbumListResponse == null || (list = querySharedAlbumListResponse.getAlbum()) == null) {
                list = new ArrayList<>();
            }
            int size = list.size();
            sum.a("getSharedAlbums, reqSharedAlbumList success: size = ", size, "SharedSyncDMHelper", null);
            if (size > 0) {
                this.$repository.a(list);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yik(mdk mdk, int i, Continuation<? super yik> continuation) {
        super(2, continuation);
        this.$repository = mdk;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yik(this.$repository, this.$count, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mdk mdk = this.$repository;
            mdk.f(this.$count, "", 0, new a(mdk), b.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((yik) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: SharedSyncDMHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(int i, String str) {
            kg8.o("SharedSyncDMHelper", dl2.a("getSharedAlbums, reqSharedAlbumList fail: code = ", i, ", msg = ", str), null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }
}
