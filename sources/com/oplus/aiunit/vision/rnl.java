package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SyncStateInfoCreator.kt */
/* loaded from: classes9.dex */
public final class rnl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hadShowGuide;
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ long $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rnl(Ref.BooleanRef booleanRef, boolean z, long j) {
        super(0);
        this.$result = booleanRef;
        this.$hadShowGuide = z;
        this.$this_apply = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNeedShowAlbumDirOpenGuide, result=" + this.$result.element + ", hadShowGuide=" + this.$hadShowGuide + ", costTime=" + this.$this_apply;
    }
}
