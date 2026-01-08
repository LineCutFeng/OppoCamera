package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class q3 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $cvFaceInfo;
    final /* synthetic */ Ref.ObjectRef<List<qlc>> $mediaItems;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3(y15 y15, Ref.ObjectRef<List<qlc>> objectRef) {
        super(0);
        this.$cvFaceInfo = y15;
        this.$mediaItems = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanAndGroupNearbyImages, start id: ");
        sb.append(this.$cvFaceInfo.f12357a);
        sb.append(" mediaItems.size: ");
        List<qlc> list = this.$mediaItems.element;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb.toString();
    }
}
