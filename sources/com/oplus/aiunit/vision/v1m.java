package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class v1m extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
    final /* synthetic */ int $anchorPosition;
    final /* synthetic */ ThumbLineLayoutManager.g $itemLayoutInfo;
    final /* synthetic */ int $pos;
    final /* synthetic */ r1m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v1m(int i, ThumbLineLayoutManager.g gVar, int i2, r1m r1m) {
        super(3);
        this.$pos = i;
        this.$itemLayoutInfo = gVar;
        this.$anchorPosition = i2;
        this.this$0 = r1m;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
    }

    public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
        Map mapOf = MapsKt.mapOf(TuplesKt.to(Integer.valueOf(this.$pos), this.$itemLayoutInfo));
        int i = this.$anchorPosition;
        return ThumbLineLayoutManager.a.C0856a.a(mapOf, i, this.this$0.c.c.c(i));
    }
}
