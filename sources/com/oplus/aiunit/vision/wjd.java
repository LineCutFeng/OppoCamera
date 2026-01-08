package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.eri;
import com.oplus.aiunit.vision.oja;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CachePool.kt */
@SourceDebugExtension({"SMAP\nCachePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachePool.kt\ncom/oplus/gallery/foundation/opengl2/NoKeyCachePool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1747#2,3:213\n1855#2,2:216\n*S KotlinDebug\n*F\n+ 1 CachePool.kt\ncom/oplus/gallery/foundation/opengl2/NoKeyCachePool\n*L\n119#1:213,3\n131#1:216,2\n*E\n"})
/* loaded from: classes9.dex */
public final class wjd<V extends oja> {
    public final Function0<V> b;

    /* renamed from: a  reason: collision with root package name */
    public final int f11721a = 8;
    public final LinkedList<V> c = new LinkedList<>();

    public wjd(eri.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "createFunc");
        this.b = aVar;
    }
}
