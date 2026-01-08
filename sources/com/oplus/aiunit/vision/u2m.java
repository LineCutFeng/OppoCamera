package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class u2m extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
    final /* synthetic */ ThumbLineLayoutManager.a $layoutInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2m(ThumbLineLayoutManager.a aVar) {
        super(3);
        this.$layoutInfo = aVar;
    }

    public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        return this.$layoutInfo;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
        return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
    }
}
