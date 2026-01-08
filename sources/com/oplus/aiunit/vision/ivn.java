package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$notifyClickedPrivacyDialogPositiveBtn$3", f = "WatermarkMasterVM.kt", i = {}, l = {1423}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ivn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$notifyClickedPrivacyDialogPositiveBtn$3$location$1", f = "WatermarkMasterVM.kt", i = {}, l = {1422}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends con, ? extends String>>, Object> {
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, ? extends String>> continuation) {
            return invoke(coroutineScope, (Continuation<? super Pair<? extends con, String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.this$0;
                this.label = 1;
                obj = g.r(gVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, String>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ivn(g gVar, Continuation<? super ivn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ivn ivn = new ivn(this.this$0, continuation);
        ivn.L$0 = obj;
        return ivn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        jsn jsn;
        z86 z86;
        jsn jsn2;
        opn opn;
        String second;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        jsn jsn3 = null;
        opn opn2 = null;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferred = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new a(this.this$0, null), 3, null);
            this.label = 1;
            obj2 = deferred.await(this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Pair<? extends con, String> pair = (Pair) obj2;
        g gVar = this.this$0;
        int i2 = g.v0;
        gVar.y(pair);
        g gVar2 = this.this$0;
        gVar2.getClass();
        kg8.c("WatermarkMasterVM", 3, new rvn(pair));
        if (pair == null || (second = pair.getSecond()) == null || !(!StringsKt.isBlank(second))) {
            z = false;
        }
        if (z) {
            jsn jsn4 = gVar2.g;
            if (jsn4 != null) {
                opn opn3 = jsn4.e;
                if (opn3 != null) {
                    opn = opn.a(opn3, null, pair.getSecond(), null, null, (con) pair.getFirst(), 59);
                } else {
                    opn = null;
                }
                jsn = jsn.a(jsn4, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
            } else {
                jsn = null;
            }
            gVar2.g = jsn;
            xpa xpa = gVar2.c;
            if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                jsn jsn5 = gVar2.g;
                if (jsn5 != null) {
                    jsn2 = jsn.a(jsn5, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
                } else {
                    jsn2 = null;
                }
                z86.b = jsn2;
            }
            jsn jsn6 = gVar2.f;
            if (jsn6 != null) {
                opn opn4 = jsn6.e;
                if (opn4 != null) {
                    opn2 = opn.a(opn4, null, pair.getSecond(), null, null, (con) pair.getFirst(), 59);
                }
                jsn3 = jsn.a(jsn6, null, null, null, null, opn2, null, null, null, null, null, null, false, 8175);
            }
            gVar2.f = jsn3;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ivn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
