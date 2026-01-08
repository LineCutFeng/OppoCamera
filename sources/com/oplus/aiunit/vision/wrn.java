package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class wrn extends Lambda implements Function0<String> {
    final /* synthetic */ FileExtendedContainer $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wrn(FileExtendedContainer fileExtendedContainer) {
        super(0);
        this.$this_apply = fileExtendedContainer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "open, extender.tag = " + this.$this_apply.getTag();
    }
}
