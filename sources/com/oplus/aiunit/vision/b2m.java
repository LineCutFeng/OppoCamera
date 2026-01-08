package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import androidx.core.util.Pools;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class b2m extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $anchorPosition;
    final /* synthetic */ ValueAnimator $expandAnimator;
    final /* synthetic */ ThumbLineLayoutManager.g $newItemLayoutInfo;
    final /* synthetic */ ThumbLineLayoutManager.g $oldItemLayoutInfo;
    final /* synthetic */ int $oldOffsetToRVCenter;
    final /* synthetic */ ValueAnimator $scrollAnimator;
    final /* synthetic */ r1m this$0;

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
        final /* synthetic */ int $anchorPosition;
        final /* synthetic */ int $itemOffset;
        final /* synthetic */ Map<Integer, ThumbLineLayoutManager.g> $layoutInfoMapping;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<Integer, ThumbLineLayoutManager.g> map, int i, int i2) {
            super(3);
            this.$layoutInfoMapping = map;
            this.$anchorPosition = i;
            this.$itemOffset = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
        }

        public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
            return ThumbLineLayoutManager.a.C0856a.a(this.$layoutInfoMapping, this.$anchorPosition, this.$itemOffset);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b2m(int i, ValueAnimator valueAnimator, r1m r1m, ThumbLineLayoutManager.g gVar, ThumbLineLayoutManager.g gVar2, ValueAnimator valueAnimator2, int i2) {
        super(0);
        this.$oldOffsetToRVCenter = i;
        this.$scrollAnimator = valueAnimator;
        this.this$0 = r1m;
        this.$oldItemLayoutInfo = gVar;
        this.$newItemLayoutInfo = gVar2;
        this.$expandAnimator = valueAnimator2;
        this.$anchorPosition = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object animatedValue = this.$scrollAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int floatValue = (int) ((((float) 1) - ((Float) animatedValue).floatValue()) * ((float) this.$oldOffsetToRVCenter));
        r1m r1m = this.this$0;
        ThumbLineLayoutManager.g gVar = this.$oldItemLayoutInfo;
        ThumbLineLayoutManager.g gVar2 = this.$newItemLayoutInfo;
        Object animatedValue2 = this.$expandAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float floatValue2 = ((Float) animatedValue2).floatValue();
        COUISpringInterpolator cOUISpringInterpolator = r1m.u;
        r1m.getClass();
        Map mapOf = MapsKt.mapOf(TuplesKt.to(Integer.valueOf(this.$anchorPosition), r1m.v(gVar, gVar2, floatValue2)));
        r1m r1m2 = this.this$0;
        r1m2.c.c.l(r1m2.o, new a(mapOf, this.$anchorPosition, floatValue));
    }
}
