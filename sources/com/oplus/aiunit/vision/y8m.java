package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: TileTask.kt */
/* loaded from: classes8.dex */
public final class y8m extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $mediaId;
    final /* synthetic */ a9m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y8m(Ref.IntRef intRef, a9m a9m) {
        super(0);
        this.$mediaId = intRef;
        this.this$0 = a9m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "TileTask.decode." + this.$mediaId.element + FilenameUtils.EXTENSION_SEPARATOR + this.this$0.f.b + FilenameUtils.EXTENSION_SEPARATOR + this.this$0.j.b;
    }
}
