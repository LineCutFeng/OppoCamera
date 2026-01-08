package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.qe7;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandParseManager.kt */
/* loaded from: classes9.dex */
public final class re7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $successCount;
    final /* synthetic */ long $time;
    final /* synthetic */ HashMap<String, ContentValues> $valuesMap;
    final /* synthetic */ qe7.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public re7(qe7.b bVar, HashMap<String, ContentValues> hashMap, int i, long j) {
        super(0);
        this.this$0 = bVar;
        this.$valuesMap = hashMap;
        this.$successCount = i;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("run, task=");
        sb.append(this.this$0);
        sb.append(", executeCount=");
        sb.append(this.$valuesMap.size());
        sb.append(", successCount=");
        sb.append(this.$successCount);
        sb.append(", costTime=");
        return gg8.a(System.currentTimeMillis(), this.$time, sb);
    }
}
