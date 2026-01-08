package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zxd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class yxd extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ fin $specification;
    final /* synthetic */ zxd.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yxd(fin fin, boolean z, zxd.a aVar) {
        super(0);
        this.$specification = fin;
        this.$it = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<isSupportByDecoder> specification=" + this.$specification + " isSupport=" + this.$it + " fps=" + this.this$0.c;
    }
}
