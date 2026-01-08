package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class ol9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<hta[]> $imageFeatures;
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ol9(Ref.ObjectRef<hta[]> objectRef, qlc qlc) {
        super(0);
        this.$imageFeatures = objectRef;
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getCvFaceClusters, imageFeature: " + this.$imageFeatures.element.length + ", filePath-end: " + this.$item.w();
    }
}
