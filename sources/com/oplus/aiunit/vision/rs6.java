package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.UIMsg;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorStickerUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$getApplyStickerNameAndCategory$1", f = "EditorStickerUIController.kt", i = {}, l = {UIMsg.MsgDefine.MSG_MSG_CENTER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class rs6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $tagList;
    int label;
    final /* synthetic */ EditorStickerUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rs6(EditorStickerUIController editorStickerUIController, List<String> list, Continuation<? super rs6> continuation) {
        super(2, continuation);
        this.this$0 = editorStickerUIController;
        this.$tagList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rs6(this.this$0, this.$tagList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int f = this.this$0.A.b.G.g.b.f();
            StickerViewModel stickerViewModel = this.this$0.T;
            if (stickerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
                stickerViewModel = null;
            }
            List<String> list = this.$tagList;
            this.label = 1;
            if (stickerViewModel.D(f, list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rs6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
