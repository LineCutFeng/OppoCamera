package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class cf0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Pair<OperationType, Pair<ContentValues, ContentValues>>> $list;
    final /* synthetic */ StringBuilder $sbLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cf0(List<Pair<OperationType, Pair<ContentValues, ContentValues>>> list, StringBuilder sb) {
        super(0);
        this.$list = list;
        this.$sbLog = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addDropDataToBatchIfNeed, addCount=" + this.$list.size() + FileHighlighter.PARAMS_DIVIDER + ((Object) this.$sbLog);
    }
}
