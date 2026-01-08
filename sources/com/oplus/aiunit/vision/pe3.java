package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CloudConfigUtils.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/config/CloudConfigUtils\n*L\n1#1,328:1\n381#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class pe3<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((CloudConfigResponseData.ConfigData.a) t).c()), Integer.valueOf(((CloudConfigResponseData.ConfigData.a) t2).c()));
    }
}
