package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditingVM.kt */
/* loaded from: classes10.dex */
public final class ia6 extends Lambda implements Function1<ioa, Boolean> {
    final /* synthetic */ EditingVM this$0;

    /* compiled from: EditingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.EditingVM$loadingIfNecessary$1$2$1", f = "EditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditingVM this$0;

        /* compiled from: EditingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.ia6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0246a extends Lambda implements Function0<String> {
            public static final C0246a INSTANCE = new C0246a();

            public C0246a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "loadingIfNecessary: hide but at least stay 500 ms.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditingVM editingVM, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editingVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.c("EditingVM", 3, C0246a.INSTANCE);
                gmd<Unit> gmd = this.this$0.k;
                if (gmd != null) {
                    gmd.a(new NotificationAction.f(null, false, false, 0, 500, null, null, null, false, 4015));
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
    public ia6(EditingVM editingVM) {
        super(1);
        this.this$0 = editingVM;
    }

    public final Boolean invoke(ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, "it");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
        return Boolean.TRUE;
    }
}
