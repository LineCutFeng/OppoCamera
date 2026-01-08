package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.tbl.exoplayer2.audio.WavUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIGraffitiSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$refreshPaintViewIfNeed$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class qd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qd(AIGraffitiSection aIGraffitiSection, Continuation<? super qd> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qd(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        gmd<Unit> gmd;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGraffitiSection aIGraffitiSection = this.this$0;
            doj doj = AIGraffitiSection.e0;
            be beVar = (be) han.b(aIGraffitiSection.j, "AIGraffitiVM/UiState");
            if (beVar != null) {
                z = beVar.g;
            } else {
                z = false;
            }
            if (z && (gmd = this.this$0.D) != null) {
                gmd.a(new be(AIGraffitiBeanId.REFRESH_PAINT_VIEW, false, null, null, false, null, false, null, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
