package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fy3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentTransformManager.kt */
/* loaded from: classes8.dex */
public final class ky3 extends Lambda implements Function0<String> {
    final /* synthetic */ fy3.a $requirements;
    final /* synthetic */ fy3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ky3(fy3 fy3, fy3.a aVar) {
        super(0);
        this.this$0 = fy3;
        this.$requirements = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ra7 ra7 = this.this$0.f;
        String name = ra7 != null ? ra7.getName() : null;
        float d = this.$requirements.d();
        float c = this.$requirements.c();
        float b = this.$requirements.b();
        float a2 = this.$requirements.a();
        StringBuilder sb = new StringBuilder("[makeSnapback] content of Entity('");
        sb.append(name);
        sb.append("') has NO valid translate, transform and pose will be NaN after Snapping back. layout size: (");
        sb.append(d);
        sb.append(", ");
        zl2.a(sb, c, "), image size: (", b, ", ");
        return j61.a(sb, a2, ")");
    }
}
