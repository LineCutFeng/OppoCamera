package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class q4 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ AIBestTakeSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q4(AIBestTakeSection aIBestTakeSection) {
        super(1);
        this.this$0 = aIBestTakeSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        AIBestTakeSection aIBestTakeSection = this.this$0;
        doj doj = AIBestTakeSection.l0;
        List list = (List) han.b(aIBestTakeSection.j, "AIBestTakeVM/AIBestTakeFaceFrames");
        AIBestTakeSection.x0(this.this$0, list != null ? (wn7) CollectionsKt.getOrNull(list, i) : null);
    }
}
