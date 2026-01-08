package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class mme extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayMap<String, Object> $data;
    final /* synthetic */ l0e $oliveImageRecord;
    final /* synthetic */ t6e $oliveVideoRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mme(t6e t6e, ArrayMap<String, Object> arrayMap, l0e l0e) {
        super(0);
        this.$oliveVideoRecord = t6e;
        this.$data = arrayMap;
        this.$oliveImageRecord = l0e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectDataFromOlive] videoRecord=" + this.$oliveVideoRecord + " OliveSaveData=" + this.$data.get("KEY_OLIVE_DATA") + " imageRecord=" + this.$oliveImageRecord + ' ';
    }
}
