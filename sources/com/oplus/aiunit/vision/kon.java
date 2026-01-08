package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraAutoTestUtil.kt */
/* loaded from: classes10.dex */
public final class kon extends Lambda implements Function0<String> {
    final /* synthetic */ List<pzn> $photoDownloadedDataList;
    final /* synthetic */ List<pzn> $photoNeedDownLoadDataList;
    final /* synthetic */ List<pzn> $videoDownLoadedDataList;
    final /* synthetic */ List<pzn> $videoNeedDownLoadDataList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kon(List<pzn> list, List<pzn> list2, List<pzn> list3, List<pzn> list4) {
        super(0);
        this.$photoDownloadedDataList = list;
        this.$photoNeedDownLoadDataList = list2;
        this.$videoDownLoadedDataList = list3;
        this.$videoNeedDownLoadDataList = list4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadAllStyleListViewDataAsync] photoDownloadedDataList: ");
        nd5.a(this.$photoDownloadedDataList, sb, " needDownLoadedDataList: ");
        nd5.a(this.$photoNeedDownLoadDataList, sb, " videoDownLoadedDataList: ");
        nd5.a(this.$videoDownLoadedDataList, sb, "  videoNeedDownLoadDataList: ");
        return dic.a(this.$videoNeedDownLoadDataList, sb);
    }
}
