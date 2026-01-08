package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* compiled from: EditorIntroActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$engineInitResult$1", f = "EditorIntroActivity.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class uk6 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EditorIntroActivity this$0;

    /* compiled from: EditorIntroActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$engineInitResult$1$1", f = "EditorIntroActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<Boolean> $$this$callbackFlow;
        int label;
        final /* synthetic */ EditorIntroActivity this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorIntroActivity editorIntroActivity, ProducerScope<? super Boolean> producerScope, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editorIntroActivity;
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$$this$callbackFlow, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EditorIntroActivity editorIntroActivity = this.this$0;
                dh6.b().getClass();
                upc upc = new upc();
                this.this$0.getString(R$string.videoeditor_import_over_max_count);
                editorIntroActivity.A = upc;
                EditorIntroActivity editorIntroActivity2 = this.this$0;
                ch6 ch6 = editorIntroActivity2.A;
                if (ch6 != null) {
                    bool = Boxing.boxBoolean(ch6.H(this.this$0.hashCode(), editorIntroActivity2.getApplicationContext()));
                } else {
                    bool = null;
                }
                this.$$this$callbackFlow.mo1583trySendJP2dKIU(bool);
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: EditorIntroActivity.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getEditorEngine]";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("EditorIntroActivity", 3, a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uk6(EditorIntroActivity editorIntroActivity, Continuation<? super uk6> continuation) {
        super(2, continuation);
        this.this$0 = editorIntroActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        uk6 uk6 = new uk6(this.this$0, continuation);
        uk6.L$0 = obj;
        return uk6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Job job = this.this$0.C;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            EditorIntroActivity editorIntroActivity = this.this$0;
            editorIntroActivity.C = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorIntroActivity), tfj.e(Dispatchers.INSTANCE), null, new a(this.this$0, producerScope, null), 2, null);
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
        return ((uk6) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
