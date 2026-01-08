package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Comparisons.kt */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EffectTrackRangeHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/EffectTrackRangeHelper\n*L\n1#1,328:1\n74#2:329\n*E\n"})
/* loaded from: classes11.dex */
public final class ey6<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Long.valueOf(((IBaseClip) t).getInPoint()), Long.valueOf(((IBaseClip) t2).getInPoint()));
    }
}
