package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyFinishSelfWithToast$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class f5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5e(h hVar, Continuation<? super f5e> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f5e(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            List<String> list = h.Q;
            xpa xpa = hVar.c;
            if (xpa != null) {
                han.e(xpa, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
            }
            xpa xpa2 = this.this$0.c;
            if (xpa2 != null) {
                han.e(xpa2, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(R$string.picture3d_editor_olive_photo_error_hint_broken), null, null, 6));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
