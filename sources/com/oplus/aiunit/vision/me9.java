package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class me9 extends Lambda implements Function0<String> {
    final /* synthetic */ re9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public me9(re9 re9) {
        super(0);
        this.this$0 = re9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<decideMainAndSubImageData> ultraBitmapCacheKey is null, preState=" + this.this$0.F + ", postState=" + this.this$0.G + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
