package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiUpdateJob.kt */
/* loaded from: classes8.dex */
public final class ahh extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Long> $deleteImageList;
    final /* synthetic */ List<Integer> $invalidPoiRouteIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ahh(ArrayList<Long> arrayList, List<Integer> list) {
        super(0);
        this.$deleteImageList = arrayList;
        this.$invalidPoiRouteIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("deletePicture=");
        u4c.b(this.$deleteImageList, sb, ",deletePoi=");
        return dic.a(this.$invalidPoiRouteIds, sb);
    }
}
