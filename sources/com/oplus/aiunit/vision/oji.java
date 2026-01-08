package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: RecycleAlbumEncryptBinding.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumEncryptBinding$onEncryptItemClick$2", f = "RecycleAlbumEncryptBinding.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class oji extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ sji this$0;

    /* compiled from: RecycleAlbumEncryptBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumEncryptBinding$onEncryptItemClick$2$1", f = "RecycleAlbumEncryptBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasPwd;
        int label;
        final /* synthetic */ sji this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sji sji, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sji;
            this.$hasPwd = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$hasPwd, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v11 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context context;
            GalleryApplication galleryApplication;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kh0.a(this.this$0.f9959a, this.$hasPwd);
                if (!this.$hasPwd && (context = this.this$0.f9959a) != null) {
                    Context applicationContext = context.getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj2 = galleryApplication.a(yla.class);
                    } else {
                        obj2 = th;
                    }
                    yla yla = (yla) obj2;
                    if (yla != null) {
                        try {
                            yla.I1();
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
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
    public oji(sji sji, Continuation<? super oji> continuation) {
        super(2, continuation);
        this.this$0 = sji;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oji(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean b = kh0.b(this.this$0.f9959a);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, b, null);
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
        return ((oji) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
