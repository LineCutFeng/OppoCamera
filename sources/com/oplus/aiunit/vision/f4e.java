package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class f4e extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayMap<String, Object> $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f4e(ArrayMap<String, Object> arrayMap) {
        super(0);
        this.$data = arrayMap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectOliveExportData] saveType=" + this.$data.get("KEY_SAVE_TYPE") + ", processType=" + this.$data.get("KEY_ORIGIN_FILE_PROCESS_TYPE");
    }
}
