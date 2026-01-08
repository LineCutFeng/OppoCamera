package com.oplus.aiunit.vision;

import com.oplus.gallery.concisephotopage.ui.section.masktips.PhotoConciseMaskTipsSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class udf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoConciseMaskTipsSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public udf(PhotoConciseMaskTipsSection photoConciseMaskTipsSection) {
        super(0);
        this.this$0 = photoConciseMaskTipsSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onHandleMessage] received messenger, maskTipsMessenger=" + this.this$0.h;
    }
}
