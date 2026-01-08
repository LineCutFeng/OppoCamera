package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class mym extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<fue> $childPath;
    final /* synthetic */ long $id;
    final /* synthetic */ qwb $item;
    final /* synthetic */ long $mediaId;
    final /* synthetic */ int $mediaType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mym(long j, long j2, int i, Ref.ObjectRef<fue> objectRef, qwb qwb) {
        super(0);
        this.$id = j;
        this.$mediaId = j2;
        this.$mediaType = i;
        this.$childPath = objectRef;
        this.$item = qwb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "id:" + this.$id + ", mediaId：" + this.$mediaId + ", mediaType:" + this.$mediaType + ", childPath:" + this.$childPath.element + ", LocalMediaItem:" + this.$item;
    }
}
