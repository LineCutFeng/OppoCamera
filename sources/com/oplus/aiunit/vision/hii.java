package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$recoverEffectCallback$1", f = "RecoverPreviewManager.kt", i = {}, l = {737}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class hii extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<yde> $list;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ ProducerScope<Boolean> $$this$callbackFlow;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProducerScope<? super Boolean> producerScope) {
            super(1);
            this.$$this$callbackFlow = producerScope;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            this.$$this$callbackFlow.mo1583trySendJP2dKIU(Boolean.TRUE);
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: RecoverPreviewManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[recoverEffect]: finish";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("RecoverPreviewManager", 3, a.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hii(RecoverPreviewManager recoverPreviewManager, List<? extends yde> list, Continuation<? super hii> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        hii hii = new hii(this.this$0, this.$list, continuation);
        hii.L$0 = obj;
        return hii;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        bh1 bh1;
        a4a a4a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            a0k a0k = this.this$0.b.b;
            List<yde> list = this.$list;
            a aVar = new a(producerScope);
            a0k.getClass();
            Intrinsics.checkNotNullParameter(list, "recordList");
            c9a c9a = a0k.b;
            if (c9a != null) {
                bh1 = c9a.a();
            } else {
                bh1 = null;
            }
            if (bh1 == null) {
                kg8.K("SessionProxy", "getOrLog: recoverEffect is null.", null);
                bh1 = null;
            }
            if (bh1 != null) {
                a4a a4a2 = a0k.d;
                if (a4a2 == null) {
                    kg8.K("recoverEffect", "getOrLog:  is null.", null);
                    a4a = null;
                } else {
                    a4a = a4a2;
                }
                if (a4a != null) {
                    bh1.a1("", new n0k(list, a0k, bh1, a4a, aVar));
                }
            }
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

    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((hii) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
