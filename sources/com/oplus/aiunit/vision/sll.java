package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qll;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SyncAlbumDirDataCorrector.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/album/SyncAlbumDirDataCorrector\n*L\n1#1,328:1\n168#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class sll<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((qll.a) t2).a().size()), Integer.valueOf(((qll.a) t).a().size()));
    }
}
