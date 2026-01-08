package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class rm extends Lambda implements Function0<String> {
    final /* synthetic */ gm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rm(gm gmVar) {
        super(0);
        this.this$0 = gmVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resizeBitmap] resize bitmap failed, bitmap is null! " + this.this$0.j;
    }
}
