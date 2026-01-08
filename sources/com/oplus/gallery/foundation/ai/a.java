package com.oplus.gallery.foundation.ai;

import android.os.SystemClock;
import com.oplus.aiunit.eraser.data.DefectResult;
import com.oplus.aiunit.vision.gg8;
import com.oplus.gallery.foundation.ai.FlawDetectApi;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FlawDetectApi.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ DefectResult $defectResult;
    final /* synthetic */ FlawDetectApi.a $flawResult;
    final /* synthetic */ List<String> $items;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(FlawDetectApi.a aVar, DefectResult defectResult, List<String> list, long j) {
        super(0);
        this.$flawResult = aVar;
        this.$defectResult = defectResult;
        this.$items = list;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("detect success, flawResult:");
        sb.append(this.$flawResult);
        sb.append(", defectResult:");
        sb.append(this.$defectResult);
        sb.append(", finalDetectType:");
        sb.append(this.$items);
        sb.append(", cost:");
        return gg8.a(SystemClock.elapsedRealtime(), this.$time, sb);
    }
}
