package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class fd9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $dstFileFillSucceed;
    final /* synthetic */ long $startSaveTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fd9(Ref.BooleanRef booleanRef, long j) {
        super(0);
        this.$dstFileFillSucceed = booleanRef;
        this.$startSaveTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[createTempGpImageFileInCache] succeed=");
        sb.append(this.$dstFileFillSucceed.element);
        sb.append(", cost time ");
        long j = this.$startSaveTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms.");
    }
}
