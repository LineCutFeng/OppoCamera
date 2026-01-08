package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.foundation.cache.diskcache.Item;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipCacheProcessor.kt */
@SourceDebugExtension({"SMAP\nXqipCacheProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheOperator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,825:1\n215#2,2:826\n215#2,2:828\n*S KotlinDebug\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheOperator\n*L\n727#1:826,2\n748#1:828,2\n*E\n"})
/* loaded from: classes9.dex */
public final class w7o {

    /* renamed from: a  reason: collision with root package name */
    public static final w7o f11595a = new w7o();

    /* compiled from: XqipCacheProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "call, fail to create ResourceKey, mediaItem=" + this.$mediaItem;
        }
    }

    public static Bitmap a(n7o n7o, dka dka, qlc qlc, w62 w62, boolean z) {
        Intrinsics.checkNotNullParameter(n7o, "xqipCache");
        Intrinsics.checkNotNullParameter(dka, "resourcingAbility");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(w62, "blockData");
        rxi rxi = new rxi(m6m.d(0), 0, 0, null, null, null, 62);
        rxi.d = (float) b8o.b;
        yu2.f fVar = yu2.f.b;
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        rxi.g = fVar;
        Unit unit = Unit.INSTANCE;
        Bitmap b = b(dka, qlc, rxi);
        if (b == null) {
            return null;
        }
        long a2 = y7o.a(qlc);
        Long valueOf = Long.valueOf(a2);
        HashMap<Long, Item> hashMap = w62.c;
        Item item = hashMap.get(valueOf);
        if (item == null) {
            return b;
        }
        int indexInNode = item.getIndexInNode();
        g5a.g.K.getClass();
        abb abb = new abb(g5a.g.a.d, w62.f11574a, a2, w62.b, indexInNode);
        n7o.getClass();
        Intrinsics.checkNotNullParameter(abb, "key");
        Intrinsics.checkNotNullParameter(b, "itemBitmap");
        Intrinsics.checkNotNullParameter(hashMap, "itemsMap");
        n7o.e().l(abb, b, hashMap, z);
        return b;
    }

    public static Bitmap b(dka dka, qlc qlc, rxi rxi) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(dka, "resourcingAbility");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(rxi, "resourcesOptions");
        uwb c = txi.c(qlc, null, 0, 6);
        if (c != null) {
            pxa a2 = dka.a.a(dka, c, rxi, null, 12);
            if (a2 != null) {
                bitmap = (Bitmap) a2.f8733a;
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                return bitmap;
            }
        }
        kg8.i("XqipCacheOperator", new a(qlc), 2);
        return null;
    }
}
