package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DefaultOperator.kt */
/* loaded from: classes9.dex */
public final class ob5 extends Lambda implements Function0<String> {
    final /* synthetic */ fue $coverPath;
    final /* synthetic */ MediaObject $mediaObject;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ob5(fue fue, MediaObject mediaObject) {
        super(0);
        this.$coverPath = fue;
        this.$mediaObject = mediaObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setCover] failed to set cover , cause media item is null , path : " + this.$coverPath + " , mediaObject : " + this.$mediaObject;
    }
}
