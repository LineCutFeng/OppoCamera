package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CloudSongLibFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment$playSong$2$1", f = "CloudSongLibFragment.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class kr3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onPlayerReady;
    final /* synthetic */ String $path;
    final /* synthetic */ a1l $this_run;
    int label;

    /* compiled from: CloudSongLibFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment$playSong$2$1$1", f = "CloudSongLibFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $path;
        final /* synthetic */ a1l $this_run;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a1l a1l, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_run = a1l;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_run, this.$path, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                a1l a1l = this.$this_run;
                String str = this.$path;
                a1l.getClass();
                Intrinsics.checkNotNullParameter(str, "path");
                qi8.b("SongPlayer.setDataSource", new z0l(str, a1l));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kr3(Function0<Unit> function0, a1l a1l, String str, Continuation<? super kr3> continuation) {
        super(2, continuation);
        this.$onPlayerReady = function0;
        this.$this_run = a1l;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kr3(this.$onPlayerReady, this.$this_run, this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            a aVar = new a(this.$this_run, this.$path, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$onPlayerReady.invoke();
        this.$this_run.f();
        if (nt.c()) {
            this.$this_run.d();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kr3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
