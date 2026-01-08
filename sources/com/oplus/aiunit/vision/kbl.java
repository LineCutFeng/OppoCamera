package com.oplus.aiunit.vision;

import java.util.ArrayList;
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

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$deleteCustomStickers$3", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $fileList;
    final /* synthetic */ List<Integer> $idList;
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kbl(List<String> list, ibl ibl, List<Integer> list2, Continuation<? super kbl> continuation) {
        super(2, continuation);
        this.$fileList = list;
        this.this$0 = ibl;
        this.$idList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kbl(this.$fileList, this.this$0, this.$idList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList o = pv7.o(this.$fileList);
            Intrinsics.checkNotNullExpressionValue(o, "deleteFileList(...)");
            if (!o.isEmpty()) {
                ual ual = this.this$0.f;
                List<Integer> list = this.$idList;
                ual.getClass();
                Intrinsics.checkNotNullParameter(list, "stickers");
                ual.f10725a.h(list);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
