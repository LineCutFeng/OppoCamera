package com.oplus.gallery.framework.abilities.caching.xqip;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.b8o;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.f7o;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.g7o;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.h7o;
import com.oplus.aiunit.vision.i7o;
import com.oplus.aiunit.vision.j62;
import com.oplus.aiunit.vision.j7o;
import com.oplus.aiunit.vision.k73;
import com.oplus.aiunit.vision.k7o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l62;
import com.oplus.aiunit.vision.m7o;
import com.oplus.aiunit.vision.n7o;
import com.oplus.aiunit.vision.w7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1a;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheDataLoader;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: XqipCacheProcessor.kt */
@SourceDebugExtension({"SMAP\nXqipCacheProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipAllMemoryCacheProcessor\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,825:1\n17#2,6:826\n*S KotlinDebug\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipAllMemoryCacheProcessor\n*L\n561#1:826,6\n*E\n"})
/* loaded from: classes9.dex */
public final class d extends a {
    public static final int f = b8o.g;
    public final av2 c;
    public final n7o d;
    public final z1a e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(av2 av2, n7o n7o, z1a z1a, yca yca) {
        super(yca);
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        Intrinsics.checkNotNullParameter(n7o, "xqipCache");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        this.c = av2;
        this.d = n7o;
        this.e = z1a;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.util.List, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    @Override // com.oplus.aiunit.vision.x7o
    public final boolean b() {
        XqipCacheDataLoader.a aVar;
        boolean z;
        int i;
        boolean z2;
        eoa eoa = (eoa) this.e.c(eoa.class);
        boolean z3 = false;
        th = 0;
        if (eoa != null) {
            try {
                XqipCacheDataLoader d = d(XqipCacheDataLoader.LoadType.TIMENODE, new av2(this.c.f2100a, IntRange.Companion.getEMPTY(), null, null, false, 28));
                eoa.D2(d);
                Result.Companion companion = Result.Companion;
                Object r0 = Result.m99constructorimpl((XqipCacheDataLoader.a) BuildersKt__BuildersKt.runBlocking$default(th, new b(d, th), 1, th));
                Throwable r8 = Result.m102exceptionOrNullimpl(r0);
                if (r8 != null) {
                    kg8.i("XqipAllMemoryCacheProcessor", new c(r8), 2);
                }
                XqipCacheDataLoader.a aVar2 = new XqipCacheDataLoader.a(0, th, th, 7);
                if (Result.m105isFailureimpl(r0)) {
                    r0 = aVar2;
                }
                aVar = (XqipCacheDataLoader.a) r0;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            aVar = new XqipCacheDataLoader.a(0, th, th, 7);
        }
        List<gam> list = aVar.c;
        boolean isEmpty = list.isEmpty();
        n7o n7o = this.d;
        if (isEmpty) {
            kg8.i("XqipAllMemoryCacheProcessor", e7o.INSTANCE, 2);
        } else {
            int last = ((gam) k73.a(list, 1)).f.getLast() + 1;
            int i2 = f;
            if (1 > last || last > i2) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                kg8.c("XqipAllMemoryCacheProcessor", 3, new f7o(last));
            } else {
                w7o.f11595a.getClass();
                Intrinsics.checkNotNullParameter(n7o, "xqipCache");
                Iterator<T> it = n7o.e().h().getAllBlockInfo().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    i3 += ((Map) it.next()).size();
                }
                Integer valueOf = Integer.valueOf(i3);
                if (valueOf != null) {
                    i = valueOf.intValue();
                } else {
                    i = -1;
                }
                if (1 > i || i > i2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    kg8.c("XqipAllMemoryCacheProcessor", 3, new g7o(i));
                } else {
                    if (((double) Math.abs(i - last)) <= ((double) Math.max(i, last)) * 0.1d) {
                        z3 = true;
                    }
                    kg8.c("XqipAllMemoryCacheProcessor", 3, new h7o(z3, last, i));
                }
            }
        }
        if (z3) {
            kg8.i("XqipAllMemoryCacheProcessor", i7o.INSTANCE, 2);
            long currentTimeMillis = System.currentTimeMillis();
            w7o.f11595a.getClass();
            Intrinsics.checkNotNullParameter(n7o, "xqipCache");
            n7o.getClass();
            kg8.i("XqipCacheManager", m7o.INSTANCE, 2);
            k7o e = n7o.e();
            g5a.g.K.getClass();
            j62.d dVar = g5a.g.a.d;
            e.getClass();
            Intrinsics.checkNotNullParameter(dVar, "cacheType");
            kg8.e("BlockCacheService", "loadAllBlockData", th);
            Iterator<T> it2 = e.h().getAllBlockInfo().iterator();
            while (it2.hasNext()) {
                for (Map.Entry entry : ((Map) it2.next()).entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    Block block = (Block) entry.getValue();
                    Integer valueOf2 = Integer.valueOf(intValue);
                    l62.a aVar3 = e.g;
                    Bitmap bitmap = aVar3.get(valueOf2);
                    if (bitmap != null) {
                        Intrinsics.checkNotNull(bitmap);
                    } else {
                        Bitmap e2 = e.e(dVar, intValue, block, true);
                        if (e2 != null) {
                            aVar3.put(Integer.valueOf(intValue), e2);
                        }
                    }
                }
            }
            kg8.i("XqipAllMemoryCacheProcessor", new j7o(System.currentTimeMillis() - currentTimeMillis), 2);
        }
        return z3;
    }

    @Override // com.oplus.aiunit.vision.x7o
    public final void a() {
    }
}
