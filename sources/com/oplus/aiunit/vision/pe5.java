package com.oplus.aiunit.vision;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailMapPageManagerPool.kt */
@SourceDebugExtension({"SMAP\nDetailMapPageManagerPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailMapPageManagerPool.kt\ncom/oplus/gallery/basebiz/mappage/DetailMapPageManagerPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1855#2,2:97\n1#3:99\n*S KotlinDebug\n*F\n+ 1 DetailMapPageManagerPool.kt\ncom/oplus/gallery/basebiz/mappage/DetailMapPageManagerPool\n*L\n78#1:97,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pe5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8459a;
    public final LinkedHashSet<oe5> b;
    public final boolean c;

    public pe5() {
        this(0);
    }

    public final int a() {
        int size;
        synchronized (this) {
            size = this.b.size();
        }
        return size;
    }

    public pe5(int i) {
        this.f8459a = 10;
        this.b = new LinkedHashSet<>();
        this.c = d7c.a();
    }
}
