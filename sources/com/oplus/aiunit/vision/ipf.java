package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class ipf extends Lambda implements Function0<String> {
    final /* synthetic */ int $expectedMarginStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ipf(int i) {
        super(0);
        this.$expectedMarginStart = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("[updatePhotoTagMargin] tvPhotoTag marginStart has changed, new marginStart="), this.$expectedMarginStart, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
