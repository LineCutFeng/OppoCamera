package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.abb;
import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.p7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1a;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipCacheKeyLoader.kt */
@SourceDebugExtension({"SMAP\nXqipCacheKeyLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheKeyLoader.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheKeyLoader\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n17#2,6:193\n1549#3:199\n1620#3,3:200\n*S KotlinDebug\n*F\n+ 1 XqipCacheKeyLoader.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheKeyLoader\n*L\n131#1:193,6\n150#1:199\n150#1:200,3\n*E\n"})
/* loaded from: classes9.dex */
public final class h extends AbsLoadTask<List<? extends a>> {
    public final z1a j;
    public final yca k;
    public int l;
    public final av2 o;
    public final String m = "XqipCacheKeyLoader";
    public final String n = null;
    public final CopyOnWriteArrayList<a> p = new CopyOnWriteArrayList<>();
    public final p7o q = new p7o(this);
    public final String r = "XqipCacheKeyLoader";

    /* compiled from: XqipCacheKeyLoader.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final abb f14080a;
        public final int b;
        public final int c;

        public a(abb abb, int i, int i2) {
            Intrinsics.checkNotNullParameter(abb, "itemCacheKey");
            this.f14080a = abb;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14080a, aVar.f14080a) && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, this.f14080a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("XqipItemInfo(itemCacheKey=");
            sb.append(this.f14080a);
            sb.append(", itemOrientation=");
            sb.append(this.b);
            sb.append(", mediaType=");
            return kj1.a(sb, this.c, ')');
        }
    }

    public h(z1a z1a, yca yca, int i, av2 av2) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        Intrinsics.checkNotNullParameter("XqipCacheKeyLoader", "name");
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        this.j = z1a;
        this.k = yca;
        this.l = i;
        this.o = av2;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String a() {
        return this.n;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return this.r;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final int d() {
        return this.l;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.k;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(List<? extends a> list) {
        boolean z;
        h hVar;
        List<? extends a> list2 = list;
        super.g(list2);
        List<? extends a> list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (true ^ z) {
            hVar = this;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            CopyOnWriteArrayList<a> copyOnWriteArrayList = this.p;
            Intrinsics.checkNotNull(list2);
            copyOnWriteArrayList.addAll(list3);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String getName() {
        return this.m;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e0  */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<? extends com.oplus.gallery.framework.abilities.caching.xqip.h.a> h() {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.caching.xqip.h.h():java.lang.Object");
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void j(int i) {
        this.l = i;
    }

    public final void o(boolean z) {
        eoa eoa;
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.p;
        if (z) {
            copyOnWriteArrayList.clear();
        }
        if (!(!copyOnWriteArrayList.isEmpty()) && (eoa = (eoa) this.j.c(eoa.class)) != null) {
            try {
                eoa.D2(this);
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th);
                }
            }
        }
    }
}
