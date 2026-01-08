package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JointHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.joint.JointHelper$checkImportData$1", f = "JointHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class pcb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<o7h> $pickerItemInfos;
    final /* synthetic */ List<o7h> $supportEntries;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(List<o7h> list, List<o7h> list2, Continuation<? super pcb> continuation) {
        super(2, continuation);
        this.$supportEntries = list;
        this.$pickerItemInfos = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pcb(this.$supportEntries, this.$pickerItemInfos, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$supportEntries.isEmpty()) {
                kim.c(R$string.videoeditor_notif_not_supported);
                VideoEditorTrackerHelper.a("2", "3");
                ocb.f7983a.getClass();
                ocb.a();
            } else {
                e0b e0b = ocb.c;
                if (e0b != null) {
                    e0b.c = this.$pickerItemInfos.size() - this.$supportEntries.size();
                }
                ArrayList arrayList = ocb.b;
                arrayList.clear();
                arrayList.addAll(this.$supportEntries);
                e0b e0b2 = ocb.c;
                if (e0b2 != null) {
                    e0b2.c();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pcb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
