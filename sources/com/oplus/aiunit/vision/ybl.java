package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$saveStickerBitmap$2", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ybl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ybl(ibl ibl, Continuation<? super ybl> continuation) {
        super(2, continuation);
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ybl(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> a2;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mbe mbe = this.this$0.u;
            if (!(mbe == null || (a2 = mbe.a()) == null)) {
                ual ual = this.this$0.f;
                ual.getClass();
                Intrinsics.checkNotNullParameter(a2, "idList");
                ArrayList q = ual.f10725a.q(a2);
                Lazy lazy = cbl.f2714a;
                if (q == null || q.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    cbl.a("2006025010", new gbl(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.take(q, 10), Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null)));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ybl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
