package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: PickedRecommendAlbumSet.kt */
/* loaded from: classes8.dex */
public final class k6h extends uhc {
    public kda s;
    public int r = -1;
    public final Object t = new Object();

    /* compiled from: PickedRecommendAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $cacheCount;
        final /* synthetic */ int $countTmp;
        final /* synthetic */ boolean $shouldQuery;
        final /* synthetic */ k6h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, int i, int i2, k6h k6h) {
            super(0);
            this.$shouldQuery = z;
            this.$countTmp = i;
            this.$cacheCount = i2;
            this.this$0 = k6h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] shouldQuery=" + this.$shouldQuery + " cacheCount=" + this.$countTmp + "->" + this.$cacheCount + ", cachedCount=" + this.this$0.r;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k6h(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        return (wmc) CollectionsKt.firstOrNull((List<? extends Object>) O(i, 1));
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        if (i >= 0 && i2 >= 1) {
            return CollectionsKt.emptyList();
        }
        kg8.K("PickedRecommendAlbumSet", "[getSubMediaSet] start < 0 or count < 1", null);
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        int i;
        boolean z;
        synchronized (this.t) {
            i = this.r;
        }
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        kda kda = this.s;
        if (kda != null) {
            kda.d();
        }
        kg8.c("PickedRecommendAlbumSet", 3, new a(z, i, i, this));
        return RangesKt.coerceAtLeast(i, 0);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PickedRecommendAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.s = kda;
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        synchronized (this.t) {
            this.r = -1;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized List<fue> o() {
        return new ArrayList();
    }
}
