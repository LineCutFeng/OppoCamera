package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.lifecycle.ViewModelKt;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: AdjustVM.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM$getCurrentBitmap$1", f = "AdjustVM.kt", i = {}, l = {Downloads.Impl.STATUS_FILE_ERROR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ov extends SuspendLambda implements Function2<ProducerScope<? super Bitmap>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdjustVM this$0;

    /* compiled from: AdjustVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM$getCurrentBitmap$1$1", f = "AdjustVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<Bitmap> $$this$callbackFlow;
        final /* synthetic */ ipa $clip;
        int label;
        final /* synthetic */ AdjustVM this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super android.graphics.Bitmap> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ipa ipa, ProducerScope<? super Bitmap> producerScope, AdjustVM adjustVM, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$clip = ipa;
            this.$$this$callbackFlow = producerScope;
            this.this$0 = adjustVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$clip, this.$$this$callbackFlow, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ipa ipa = this.$clip;
                if (ipa != null) {
                    ProducerScope<Bitmap> producerScope = this.$$this$callbackFlow;
                    if (!ipa.b0()) {
                        opa opa = (opa) this.this$0.l.getValue();
                        if (opa != null) {
                            bitmap = opa.getFrameAtTime(this.this$0.f15704a.B());
                        } else {
                            bitmap = null;
                        }
                    } else {
                        bitmap = this.this$0.f15704a.q();
                    }
                    producerScope.mo1583trySendJP2dKIU(bitmap);
                } else {
                    this.$$this$callbackFlow.mo1583trySendJP2dKIU(null);
                }
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AdjustVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: AdjustVM.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getCurrentBitmap]: finish";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AdjustVM", 3, a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ov(AdjustVM adjustVM, Continuation<? super ov> continuation) {
        super(2, continuation);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ov ovVar = new ov(this.this$0, continuation);
        ovVar.L$0 = obj;
        return ovVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            AdjustVM adjustVM = this.this$0;
            Lazy<String> lazy = AdjustVM.n;
            ipa C = adjustVM.C();
            if (C == null) {
                producerScope.mo1583trySendJP2dKIU(null);
                SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                C = null;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), tfj.e(Dispatchers.INSTANCE), null, new a(C, producerScope, this.this$0, null), 2, null);
            b bVar = b.INSTANCE;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super Bitmap> producerScope, Continuation<? super Unit> continuation) {
        return ((ov) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
