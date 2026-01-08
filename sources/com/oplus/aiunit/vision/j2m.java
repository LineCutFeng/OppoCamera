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
public final class j2m extends Lambda implements Function0<Unit> {
    final /* synthetic */ ValueAnimator $dstExpandAnimator;
    final /* synthetic */ ThumbLineLayoutManager.g $dstNewLayoutInfo;
    final /* synthetic */ ThumbLineLayoutManager.g $dstOldLayoutInfo;
    final /* synthetic */ int $dstPosition;
    final /* synthetic */ ValueAnimator $scrollAnimator;
    final /* synthetic */ ValueAnimator $srcCollapseAnimator;
    final /* synthetic */ float $srcDeltaOffset;
    final /* synthetic */ ThumbLineLayoutManager.g $srcNewLayoutInfo;
    final /* synthetic */ ThumbLineLayoutManager.g $srcOldLayoutInfo;
    final /* synthetic */ int $srcOldOffset;
    final /* synthetic */ int $srcPosition;
    final /* synthetic */ r1m this$0;

    /* compiled from: ThumbLineContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function3<Map<Integer, ? extends ThumbLineLayoutManager.g>, Integer, Integer, ThumbLineLayoutManager.a> {
        final /* synthetic */ Map<Integer, ThumbLineLayoutManager.g> $layoutInfoMapping;
        final /* synthetic */ int $srcItemOffset;
        final /* synthetic */ int $srcPosition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<Integer, ThumbLineLayoutManager.g> map, int i, int i2) {
            super(3);
            this.$layoutInfoMapping = map;
            this.$srcPosition = i;
            this.$srcItemOffset = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ ThumbLineLayoutManager.a invoke(Map<Integer, ? extends ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            return invoke((Map<Integer, ThumbLineLayoutManager.g>) map, num, num2);
        }

        public final ThumbLineLayoutManager.a invoke(Map<Integer, ThumbLineLayoutManager.g> map, Integer num, Integer num2) {
            Pools.SimplePool<ThumbLineLayoutManager.a> simplePool = ThumbLineLayoutManager.a.f;
            return ThumbLineLayoutManager.a.C0856a.a(this.$layoutInfoMapping, this.$srcPosition, this.$srcItemOffset);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j2m(int i, float f, ValueAnimator valueAnimator, r1m r1m, ThumbLineLayoutManager.g gVar, ThumbLineLayoutManager.g gVar2, ValueAnimator valueAnimator2, ThumbLineLayoutManager.g gVar3, ThumbLineLayoutManager.g gVar4, ValueAnimator valueAnimator3, int i2, int i3) {
        super(0);
        this.$srcOldOffset = i;
        this.$srcDeltaOffset = f;
        this.$scrollAnimator = valueAnimator;
        this.this$0 = r1m;
        this.$srcOldLayoutInfo = gVar;
        this.$srcNewLayoutInfo = gVar2;
        this.$srcCollapseAnimator = valueAnimator2;
        this.$dstOldLayoutInfo = gVar3;
        this.$dstNewLayoutInfo = gVar4;
        this.$dstExpandAnimator = valueAnimator3;
        this.$srcPosition = i2;
        this.$dstPosition = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        float f = this.$srcDeltaOffset;
        Object animatedValue = this.$scrollAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int floatValue = (int) ((((Float) animatedValue).floatValue() * f) + ((float) this.$srcOldOffset));
        r1m r1m = this.this$0;
        ThumbLineLayoutManager.g gVar = this.$srcOldLayoutInfo;
        ThumbLineLayoutManager.g gVar2 = this.$srcNewLayoutInfo;
        Object animatedValue2 = this.$srcCollapseAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float floatValue2 = ((Float) animatedValue2).floatValue();
        COUISpringInterpolator cOUISpringInterpolator = r1m.u;
        r1m.getClass();
        ThumbLineLayoutManager.g v = r1m.v(gVar, gVar2, floatValue2);
        r1m r1m2 = this.this$0;
        ThumbLineLayoutManager.g gVar3 = this.$dstOldLayoutInfo;
        ThumbLineLayoutManager.g gVar4 = this.$dstNewLayoutInfo;
        Object animatedValue3 = this.$dstExpandAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        float floatValue3 = ((Float) animatedValue3).floatValue();
        r1m2.getClass();
        Map mapOf = MapsKt.mapOf(TuplesKt.to(Integer.valueOf(this.$srcPosition), v), TuplesKt.to(Integer.valueOf(this.$dstPosition), r1m.v(gVar3, gVar4, floatValue3)));
        r1m r1m3 = this.this$0;
        r1m3.c.c.l(r1m3.o, new a(mapOf, this.$srcPosition, floatValue));
    }
}
