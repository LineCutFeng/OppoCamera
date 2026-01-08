package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.Service;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* compiled from: Comparisons.kt */
/* loaded from: classes7.dex */
public final class wi1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Double.valueOf(((Service) t2).getServiceScore()), Double.valueOf(((Service) t).getServiceScore()));
    }
}
