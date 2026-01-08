package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class vl extends Lambda implements Function0<String> {
    final /* synthetic */ gm.h $decodeOption;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vl(gm.h hVar) {
        super(0);
        this.$decodeOption = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeFromExif." + this.$decodeOption.c;
    }
}
