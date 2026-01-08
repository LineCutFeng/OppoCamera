package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.details.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInfoLoader.kt */
/* loaded from: classes7.dex */
public final class hvf extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hvf(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestStartLoadPhotoInfo], interrupt by same version: " + this.this$0.j;
    }
}
