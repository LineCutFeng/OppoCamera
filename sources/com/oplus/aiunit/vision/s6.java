package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeUtils.kt */
/* loaded from: classes10.dex */
public final class s6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isAllEdgeOutOfBound;
    final /* synthetic */ boolean $isAllFaceRectOutOfBound;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s6(boolean z, boolean z2) {
        super(0);
        this.$isAllFaceRectOutOfBound = z;
        this.$isAllEdgeOutOfBound = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isSelectedFaceOutOfBound] isAllFaceRectOutOfBound ");
        sb.append(this.$isAllFaceRectOutOfBound);
        sb.append(" isAllEdgeOutOfBound ");
        return lg2.c(sb, this.$isAllEdgeOutOfBound, ' ');
    }
}
