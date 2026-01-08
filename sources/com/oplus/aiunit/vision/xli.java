package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hji;
import com.oplus.aiunit.vision.hkh;
import java.util.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CachePool.kt */
@SourceDebugExtension({"SMAP\nCachePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachePool.kt\ncom/oplus/gallery/photopager/tools/RecyclePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes10.dex */
public final class xli<T extends hji> {

    /* renamed from: a  reason: collision with root package name */
    public final int f12176a = 16;
    public final Function0<T> b;
    public final ArrayDeque c;

    public xli(hkh.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "onAlloc");
        this.b = aVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i = 0; i < 4; i++) {
            arrayDeque.offer(this.b.invoke());
        }
        this.c = arrayDeque;
    }
}
