package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class RelativitySorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RelativitySorter(List<String> list, float f, float f2) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(list, IndexProtocol.CONFIG_FIELDS);
        String str = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null);
        this.field = str + "," + f + "," + f2;
    }

    public final String getField() {
        return this.field;
    }
}
