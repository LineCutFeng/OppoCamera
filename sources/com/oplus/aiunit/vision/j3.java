package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class j3 extends Lambda implements Function0<String> {
    final /* synthetic */ List<w15> $currentFaces;
    final /* synthetic */ Ref.ObjectRef<List<w15>> $toGroupFaceInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j3(Ref.ObjectRef<List<w15>> objectRef, List<w15> list) {
        super(0);
        this.$toGroupFaceInfoList = objectRef;
        this.$currentFaces = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("groupFace, start, toGroupFaceInfoList.size:");
        nd5.a(this.$toGroupFaceInfoList.element, sb, " currentFaces.size:");
        List<w15> list = this.$currentFaces;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb.toString();
    }
}
