package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class v99 extends Lambda implements Function0<String> {
    final /* synthetic */ int $i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v99(int i) {
        super(0);
        this.$i = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("[extraFramePreHandle] start extraFrame decode, frameIndex="), this.$i, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
