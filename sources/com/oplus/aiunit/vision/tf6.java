package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorColorAndIconAnimation.kt */
/* loaded from: classes8.dex */
public final class tf6 extends Lambda implements Function0<String> {
    final /* synthetic */ float $srcProgressValue;
    final /* synthetic */ int $startColor;
    final /* synthetic */ int $startIconColor;
    final /* synthetic */ int $targetColor;
    final /* synthetic */ int $targetIconColor;
    final /* synthetic */ float $targetProgressValue;
    final /* synthetic */ rf6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tf6(int i, int i2, float f, float f2, int i3, int i4, rf6 rf6) {
        super(0);
        this.$startColor = i;
        this.$targetColor = i2;
        this.$srcProgressValue = f;
        this.$targetProgressValue = f2;
        this.$targetIconColor = i3;
        this.$startIconColor = i4;
        this.this$0 = rf6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startAnim: startColor:" + this.$startColor + ",targetColor:" + this.$targetColor + ",startProgressValue = " + this.$srcProgressValue + ", endProgressValue = " + this.$targetProgressValue + ",targetIconColor = " + this.$targetIconColor + ",startIconColor = " + this.$startIconColor + ",needAnim = " + this.this$0.b;
    }
}
