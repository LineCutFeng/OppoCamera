package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class a33 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $faceMap;
    final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $labelMap;
    final /* synthetic */ Map<Long, d13> $localMap;
    final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $recentTwoWeeksMap;
    final /* synthetic */ Ref.ObjectRef<List<d13>> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a33(Ref.ObjectRef<List<d13>> objectRef, Ref.ObjectRef<Map<Long, d13>> objectRef2, Ref.ObjectRef<Map<Long, d13>> objectRef3, Ref.ObjectRef<Map<Long, d13>> objectRef4, Map<Long, d13> map, long j) {
        super(0);
        this.$result = objectRef;
        this.$recentTwoWeeksMap = objectRef2;
        this.$labelMap = objectRef3;
        this.$faceMap = objectRef4;
        this.$localMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getNeedScanList, list:");
        nd5.a(this.$result.element, sb, ", recent size: ");
        q62.b(this.$recentTwoWeeksMap.element, sb, ", label size:");
        q62.b(this.$labelMap.element, sb, ", face size:");
        q62.b(this.$faceMap.element, sb, ", local size:");
        q62.b(this.$localMap, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
