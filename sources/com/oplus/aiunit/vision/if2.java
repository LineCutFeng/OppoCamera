package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BrightenVideoRenderer.kt */
/* loaded from: classes8.dex */
public final class if2 implements AVController.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hf2 f5465a;

    /* compiled from: BrightenVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5466a;

        static {
            int[] iArr = new int[AVController.PlaybackState.values().length];
            try {
                iArr[AVController.PlaybackState.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AVController.PlaybackState.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AVController.PlaybackState.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AVController.PlaybackState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f5466a = iArr;
        }
    }

    /* compiled from: BrightenVideoRenderer.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.BrightenVideoRenderer$playEventListener$1$onPlaybackStateChanged$1", f = "BrightenVideoRenderer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hf2 hf2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = hf2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                hf2 hf2 = this.this$0;
                hf2.u = true;
                hf2.Q();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public if2(hf2 hf2) {
        this.f5465a = hf2;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void a(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void b(AVController aVController, AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(playbackState, "state");
        hf2 hf2 = this.f5465a;
        String U = hf2.U();
        kg8.e(U, "onPlaybackStateChanged. state=" + playbackState, null);
        int i = a.f5466a[playbackState.ordinal()];
        if (i != 1) {
            kf2 kf2 = hf2.z;
            if (i == 2) {
                kf2.a();
                kf2.d();
            } else if (i == 3 || i == 4 || i == 5) {
                kf2.e();
            }
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new b(hf2, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void c(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        sum.a("onInfo. what=", i, this.f5465a.U(), null);
    }
}
