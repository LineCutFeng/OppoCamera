package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.QueryActivityResponse;
import com.oplus.sharealbum.bean.SharedAlbumRequest;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumDynamicRepository.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.model.SharedAlbumDynamicRepository$queryActivityList$mergeResponse$1", f = "SharedAlbumDynamicRepository.kt", i = {0}, l = {49, 49}, m = "invokeSuspend", n = {"unprocessedInviteMsg"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class hck extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryActivityResponse>, Object> {
    final /* synthetic */ cma $service;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ick this$0;

    /* compiled from: SharedAlbumDynamicRepository.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.model.SharedAlbumDynamicRepository$queryActivityList$mergeResponse$1$allActivity$1", f = "SharedAlbumDynamicRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super nyi<ApiResponse<QueryActivityResponse>>>, Object> {
        final /* synthetic */ cma $service;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cma cma, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$service = cma;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$service, continuation);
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
                cma cma = this.$service;
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(cma.a(new SharedAlbumRequest()).execute());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m105isFailureimpl(obj2)) {
                    return null;
                }
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super nyi<ApiResponse<QueryActivityResponse>>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumDynamicRepository.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.model.SharedAlbumDynamicRepository$queryActivityList$mergeResponse$1$unprocessedInviteMsg$1", f = "SharedAlbumDynamicRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super nyi<ApiResponse<QueryActivityResponse>>>, Object> {
        final /* synthetic */ cma $service;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cma cma, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$service = cma;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$service, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                cma cma = this.$service;
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(cma.p(new SharedAlbumRequest()).execute());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m105isFailureimpl(obj2)) {
                    return null;
                }
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super nyi<ApiResponse<QueryActivityResponse>>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hck(ick ick, cma cma, Continuation<? super hck> continuation) {
        super(2, continuation);
        this.this$0 = ick;
        this.$service = cma;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        hck hck = new hck(this.this$0, this.$service, continuation);
        hck.L$0 = obj;
        return hck;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ef  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 248
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hck.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QueryActivityResponse> continuation) {
        return ((hck) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
