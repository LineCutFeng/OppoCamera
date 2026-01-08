package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class hf9 extends Lambda implements Function0<String> {
    final /* synthetic */ re9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hf9(re9 re9) {
        super(0);
        this.this$0 = re9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupBitmapOperationCache] ultraBitmap get null from LegacySubImage. preState=" + this.this$0.F + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
