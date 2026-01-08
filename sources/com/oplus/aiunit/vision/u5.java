package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class u5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSelectChanged;
    final /* synthetic */ AIBestTakeSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5(AIBestTakeSection aIBestTakeSection, boolean z) {
        super(0);
        this.this$0 = aIBestTakeSection;
        this.$isSelectChanged = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateFaceFrames: currentSelectedFaceFrame = " + this.this$0.B + ", isSelectChanged = " + this.$isSelectChanged + " , isFirstShowFaceFrames = " + this.this$0.C;
    }
}
