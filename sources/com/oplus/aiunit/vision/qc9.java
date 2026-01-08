package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public final class qc9 extends Lambda implements Function0<String> {
    final /* synthetic */ vc9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qc9(vc9 vc9) {
        super(0);
        this.this$0 = vc9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doSubPreHandle] add deferred to deferredList. listSize=" + this.this$0.d.size() + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
