package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$updateStyleListView$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$updateStyleListView$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1855#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$updateStyleListView$1\n*L\n3512#1:3719,2\n*E\n"})
/* loaded from: classes10.dex */
public final class cwn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<pzn> $viewData;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cwn(List<pzn> list, g gVar, Continuation<? super cwn> continuation) {
        super(2, continuation);
        this.$viewData = list;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cwn(this.$viewData, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.this$0;
            for (pzn pzn : this.$viewData) {
                String str = pzn.f8760a;
                int i = g.v0;
                gVar.F0(str, gVar.w(str, null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cwn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
