package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.n7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipCacheProcessor.kt */
@SourceDebugExtension({"SMAP\nXqipCacheProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipDiskCacheProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,825:1\n215#2,2:826\n1864#3,3:828\n1864#3,3:831\n1855#3,2:834\n1855#3,2:836\n*S KotlinDebug\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipDiskCacheProcessor\n*L\n155#1:826,2\n227#1:828,3\n249#1:831,3\n265#1:834,2\n324#1:836,2\n*E\n"})
/* loaded from: classes9.dex */
public final class o extends a {
    public final av2 c;
    public final n7o d;
    public final z1a e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(av2 av2, n7o n7o, z1a z1a, yca yca) {
        super(yca);
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        Intrinsics.checkNotNullParameter(n7o, "xqipCache");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        this.c = av2;
        this.d = n7o;
        this.e = z1a;
    }

    @Override // com.oplus.aiunit.vision.x7o
    public final void a() {
        this.f.set(true);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.util.List, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.x7o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b() {
        /*
        // Method dump skipped, instructions count: 1237
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.caching.xqip.o.b():boolean");
    }
}
