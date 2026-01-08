package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchContentObserver.kt */
/* loaded from: classes9.dex */
public final class zij extends Lambda implements Function0<String> {
    final /* synthetic */ String $activityClassName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zij(String str) {
        super(0);
        this.$activityClassName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isInPhotoViewScene] in ViewGallery-like Activity: " + this.$activityClassName;
    }
}
