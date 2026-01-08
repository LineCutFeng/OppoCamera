package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class mwk extends Lambda implements Function0<String> {
    final /* synthetic */ float $height;
    final /* synthetic */ float $lbfx;
    final /* synthetic */ float $lbfy;
    final /* synthetic */ float $ltfx;
    final /* synthetic */ float $ltfy;
    final /* synthetic */ float $rbfx;
    final /* synthetic */ float $rbfy;
    final /* synthetic */ float $rtfx;
    final /* synthetic */ float $rtfy;
    final /* synthetic */ ky8 $this_dumpTransforms;
    final /* synthetic */ float $width;
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mwk(gwk gwk, ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        super(0);
        this.this$0 = gwk;
        this.$this_dumpTransforms = ky8;
        this.$ltfx = f;
        this.$ltfy = f2;
        this.$rtfx = f3;
        this.$rtfy = f4;
        this.$lbfx = f5;
        this.$lbfy = f6;
        this.$rbfx = f7;
        this.$rbfy = f8;
        this.$width = f9;
        this.$height = f10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("\n                [dumpTransforms] slot: ");
        x63.a(this.this$0.e.invoke(), sb, ", content size: ");
        sb.append(this.$this_dumpTransforms.f.getWidth());
        sb.append('x');
        sb.append(this.$this_dumpTransforms.f.getHeight());
        sb.append(",\n                                 content mapping to screen: OOBB(");
        sb.append(this.$this_dumpTransforms.o.h);
        sb.append("),\n                                 screen mapping to content: OOBB(box: (LTF(");
        sb.append(this.$ltfx);
        sb.append(", ");
        sb.append(this.$ltfy);
        sb.append("), RTF(");
        sb.append(this.$rtfx);
        sb.append(", ");
        sb.append(this.$rtfy);
        sb.append("), LBF(");
        sb.append(this.$lbfx);
        sb.append(", ");
        sb.append(this.$lbfy);
        sb.append("), RBF(");
        sb.append(this.$rbfx);
        sb.append(", ");
        sb.append(this.$rbfy);
        sb.append(")), size: (");
        sb.append(this.$width);
        sb.append(", ");
        sb.append(this.$height);
        sb.append(")),\n                                 pose: ");
        sb.append(this.$this_dumpTransforms.i);
        sb.append(", \n                                 transform: ");
        sb.append(this.$this_dumpTransforms.l);
        sb.append("\n            ");
        return StringsKt.trimIndent(sb.toString());
    }
}
