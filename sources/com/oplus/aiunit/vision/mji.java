package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: RecycleAlbumEncryptBinding.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumEncryptBinding$onAlbumEncrypt$2", f = "RecycleAlbumEncryptBinding.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class mji extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ sji this$0;

    /* compiled from: RecycleAlbumEncryptBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumEncryptBinding$onAlbumEncrypt$2$1", f = "RecycleAlbumEncryptBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRecycleAlbumEncryptBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleAlbumEncryptBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumEncryptBinding$onAlbumEncrypt$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasPwd;
        int label;
        final /* synthetic */ sji this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, sji sji, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$hasPwd = z;
            this.this$0 = sji;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$hasPwd, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$hasPwd) {
                    sji.a(this.this$0);
                }
                kh0.a(this.this$0.f9959a, this.$hasPwd);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mji(sji sji, Continuation<? super mji> continuation) {
        super(2, continuation);
        this.this$0 = sji;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mji(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean b = kh0.b(this.this$0.f9959a);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(b, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mji) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
