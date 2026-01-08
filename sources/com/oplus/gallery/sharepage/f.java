package com.oplus.gallery.sharepage;

import com.oplus.aiunit.vision.lg2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ShareGalleryAdapter.kt */
/* loaded from: classes10.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i, boolean z) {
        super(0);
        this.$position = i;
        this.$isSelected = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[dispatchOnItemClick] position:");
        sb.append(this.$position);
        sb.append(", isSelected:");
        return lg2.c(sb, this.$isSelected, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
