package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class k4h extends Lambda implements Function0<String> {
    final /* synthetic */ int $end;
    final /* synthetic */ int $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4h(int i, int i2) {
        super(0);
        this.$start = i;
        this.$end = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "adjustDataRange. error! TimeNode is null. range=" + new IntRange(this.$start, this.$end) + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
