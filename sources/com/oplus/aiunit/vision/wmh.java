package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PreloadTask.kt */
/* loaded from: classes10.dex */
public final class wmh extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<fue> $albumPath;
    final /* synthetic */ fue $itemPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wmh(fue fue, Ref.ObjectRef<fue> objectRef) {
        super(0);
        this.$itemPath = fue;
        this.$albumPath = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "preloadMediaItem, itemPath = " + this.$itemPath + ", albumPath = " + this.$albumPath.element;
    }
}
