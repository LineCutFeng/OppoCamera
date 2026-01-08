package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: VideoEditVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$delayDoubleReuseOesTex$1", f = "VideoEditVM.kt", i = {}, l = {Constant.CODE_HIGH_TEMPERATURE_ERROR, Constant.CODE_OVERLOAD_ERROR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class gdn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ jvd $texture;
    int label;
    final /* synthetic */ cdn this$0;

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ jvd $texture;

        /* compiled from: VideoEditVM.kt */
        /* renamed from: com.oplus.aiunit.vision.gdn$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0213a extends Lambda implements Function0<String> {
            final /* synthetic */ jvd $texture;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0213a(jvd jvd) {
                super(0);
                this.$texture = jvd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "delayDoubleReuseOesTex: " + this.$texture;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jvd jvd) {
            super(0);
            this.$texture = jvd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("VideoEditVM", 3, new C0213a(this.$texture));
            this.$texture.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gdn(cdn cdn, jvd jvd, Continuation<? super gdn> continuation) {
        super(2, continuation);
        this.this$0 = cdn;
        this.$texture = jvd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gdn(this.this$0, this.$texture, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1500, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        EditingVM editingVM = this.this$0.f9810a;
        a aVar = new a(this.$texture);
        this.label = 2;
        if (editingVM.y(aVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((gdn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
