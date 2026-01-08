package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.aiunit.vision.rtb;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotMenuActionExportCShotRule.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.menucontrol.menuactionrules.CShotMenuActionExportCShotRule$handleExportCShotResult$1", f = "CShotMenuActionExportCShotRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zo2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $actionResultCode;
    final /* synthetic */ Map<String, Object> $resultMap;
    int label;
    final /* synthetic */ xo2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zo2(xo2 xo2, String str, Map<String, ? extends Object> map, Continuation<? super zo2> continuation) {
        super(2, continuation);
        this.this$0 = xo2;
        this.$actionResultCode = str;
        this.$resultMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zo2(this.this$0, this.$actionResultCode, this.$resultMap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            jkd jkd = this.this$0.i;
            if (jkd != null) {
                jkd.c();
                rtb.a aVar = jkd.f;
                aVar.sendMessageDelayed(aVar.obtainMessage(3, 450L), 0);
            }
            boolean areEqual = Intrinsics.areEqual(this.$actionResultCode, "result_success");
            Intent intent = new Intent();
            if (areEqual) {
                i = -1;
            } else {
                i = 0;
            }
            Map<String, Object> map = this.$resultMap;
            String str = null;
            if (map != null) {
                obj2 = map.get("media-item-path");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            if (str != null) {
                intent.putExtra("media-item-path", str);
            }
            this.this$0.b(i, intent);
            this.this$0.a();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zo2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
