package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoToInternalDirTask.kt */
/* loaded from: classes10.dex */
public final class vk7 extends Lambda implements Function0<String> {
    final /* synthetic */ npd $it;
    final /* synthetic */ pqd $thumbnailItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vk7(pqd pqd, npd npd) {
        super(0);
        this.$thumbnailItem = pqd;
        this.$it = npd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoEisParams] cover change, no need to migrate eis data, newTime=" + this.$thumbnailItem.b + ", primaryTime=" + this.$it.j;
    }
}
