package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoMenuAdapter.kt */
/* loaded from: classes10.dex */
public final class kc9 extends Lambda implements Function0<String> {
    final /* synthetic */ sl6 $item;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kc9(int i, sl6 sl6) {
        super(0);
        this.$position = i;
        this.$item = sl6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[itemClickEvent] click item, item position=" + this.$position + ". selected=" + this.$item.isSelected() + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
