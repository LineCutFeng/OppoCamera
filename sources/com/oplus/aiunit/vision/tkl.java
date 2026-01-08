package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SwitchStateManager.kt */
/* loaded from: classes9.dex */
public final class tkl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $open;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tkl(boolean z) {
        super(0);
        this.$open = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lg2.c(new StringBuilder("[setAlbumSyncOutside] open ability is called. open="), this.$open, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
