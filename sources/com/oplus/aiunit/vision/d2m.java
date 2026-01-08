package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class d2m extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
    final /* synthetic */ int $anchorPosition;
    final /* synthetic */ float $currentOffset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d2m(int i, float f) {
        super(3);
        this.$anchorPosition = i;
        this.$currentOffset = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
    }

    public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
        if (map == null) {
            map = MapsKt.emptyMap();
        }
        return ThumbLineLayoutManager.a.C0856a.a(map, num != null ? num.intValue() : this.$anchorPosition, (int) this.$currentOffset);
    }
}
