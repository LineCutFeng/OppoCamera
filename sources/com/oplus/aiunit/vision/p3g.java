package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aca;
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

/* compiled from: PhotoMenuCShotActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuCShotActionRule$notifyClickCShot$1", f = "PhotoMenuCShotActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class p3g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $groupId;
    final /* synthetic */ int $meidaId;
    int label;
    final /* synthetic */ o3g this$0;

    /* compiled from: PhotoMenuCShotActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $groupId;
        final /* synthetic */ int $meidaId;
        final /* synthetic */ o3g this$0;

        /* compiled from: PhotoMenuCShotActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.p3g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0381a extends Lambda implements Function0<String> {
            final /* synthetic */ long $groupId;
            final /* synthetic */ int $meidaId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0381a(int i, long j) {
                super(0);
                this.$meidaId = i;
                this.$groupId = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyClickCShot] notify clickCShot, meidaId: " + this.$meidaId + ", groupId: " + this.$groupId;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o3g o3g, int i, long j) {
            super(0);
            this.this$0 = o3g;
            this.$meidaId = i;
            this.$groupId = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            aca.a J0;
            kg8.i("PhotoMenuCShotActionRule", new C0381a(this.$meidaId, this.$groupId), 2);
            aca aca = (aca) this.this$0.l.getValue();
            if (aca != null && (J0 = aca.J0()) != null) {
                J0.v0(this.this$0.c.getContext(), this.$meidaId, this.$groupId);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p3g(o3g o3g, int i, long j, Continuation<? super p3g> continuation) {
        super(2, continuation);
        this.this$0 = o3g;
        this.$meidaId = i;
        this.$groupId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p3g(this.this$0, this.$meidaId, this.$groupId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoMenuCShotActionRule.notifyClickCShot", new a(this.this$0, this.$meidaId, this.$groupId));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p3g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
