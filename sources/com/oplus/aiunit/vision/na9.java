package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class na9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $imageTag;
    final /* synthetic */ int $rotation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public na9(int i, int i2) {
        super(0);
        this.$rotation = i;
        this.$imageTag = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startMultipleMainPreHandle] start mainFrame face detect. rotation=" + this.$rotation + ". frameIndex=" + this.$imageTag;
    }
}
