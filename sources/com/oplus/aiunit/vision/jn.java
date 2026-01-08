package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AbsLoadTaskDispatcher.kt\ncom/oplus/gallery/framework/taskmanage/dispatcher/AbsLoadTaskDispatcher\n*L\n1#1,328:1\n203#2:329\n*E\n"})
/* loaded from: classes9.dex */
public final class jn<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((AbsLoadTask) t).d()), Integer.valueOf(((AbsLoadTask) t2).d()));
    }
}
