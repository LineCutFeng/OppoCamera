package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class b20 extends Lambda implements Function0<String> {
    final /* synthetic */ List<odb> $configEntryList;
    final /* synthetic */ int $currentVersion;
    final /* synthetic */ Map<Integer, odb> $existedEntryMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b20(int i, Map<Integer, odb> map, List<odb> list) {
        super(0);
        this.$currentVersion = i;
        this.$existedEntryMap = map;
        this.$configEntryList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("upgradeInnerStyle:currentVersion->");
        sb.append(this.$currentVersion);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$existedEntryMap.size());
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        return dic.a(this.$configEntryList, sb);
    }
}
