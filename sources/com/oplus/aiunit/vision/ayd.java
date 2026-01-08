package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zxd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class ayd extends Lambda implements Function0<String> {
    final /* synthetic */ zxd.a $it;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Ref.ObjectRef<String> $source;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ayd(qlc qlc, Ref.ObjectRef<String> objectRef, zxd.a aVar) {
        super(0);
        this.$mediaItem = qlc;
        this.$source = objectRef;
        this.$it = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getOliveVideoDependInfo> mediaId=" + this.$mediaItem.F() + " source=" + this.$source.element + " dependInfo=" + this.$it;
    }
}
