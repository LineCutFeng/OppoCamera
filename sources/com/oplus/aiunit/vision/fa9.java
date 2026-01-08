package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class fa9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $rotation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fa9(int i) {
        super(0);
        this.$rotation = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[mainFramePreHandle] start mainFrame face detect. rotation="), this.$rotation, ". frameIndex=0.");
    }
}
