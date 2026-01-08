package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: BaseReloadInfo.kt */
@SourceDebugExtension({"SMAP\nBaseReloadInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseReloadInfo.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseReloadInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1#2:233\n1855#3,2:234\n*S KotlinDebug\n*F\n+ 1 BaseReloadInfo.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseReloadInfo\n*L\n207#1:234,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fu1<Data, ViewData> {

    /* renamed from: a  reason: collision with root package name */
    public long f4281a = -1;
    public final ViewData[] b;
    public final obb<Data>[] c;
    public int d;
    public int e;
    public final int f;
    public final int g;
    public final int h;
    public final vei i;
    public final vei j;
    public final vei k;
    public int l;
    public final int m;
    public final int n;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public fu1(Object[] objArr, obb[] obbArr, int i, int i2, int i3, int i4, int i5, vei vei, vei vei2, vei vei3, int i6) {
        Intrinsics.checkNotNullParameter(objArr, "activeViewDataArray");
        Intrinsics.checkNotNullParameter(obbArr, "cacheDataArray");
        Intrinsics.checkNotNullParameter(vei, "visibleRange");
        Intrinsics.checkNotNullParameter(vei2, "activeRange");
        Intrinsics.checkNotNullParameter(vei3, "cacheRange");
        this.b = objArr;
        this.c = obbArr;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = vei;
        this.j = vei2;
        this.k = vei3;
        this.l = i6;
        this.m = obbArr.length;
        this.n = objArr.length;
    }

    public final int a(IntRange intRange, long j) {
        boolean z;
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            obb<Data>[] obbArr = this.c;
            obb<Data> obb = obbArr[nextInt % obbArr.length];
            if (obb != null && obb.d == j && obb.f7968a == nextInt) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                this.e = (intRange.getLast() - nextInt) + 1;
                return nextInt;
            }
        }
        return -1;
    }

    public final obb<Data> b(int i) {
        obb<Data> obb;
        boolean z;
        if (i < 0 || (obb = this.c[i % this.m]) == null) {
            return null;
        }
        if (obb.f7968a == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return obb;
        }
        return null;
    }

    public final boolean c() {
        if (this.i.c() || this.j.c() || this.k.c()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "ReloadInfo[ver:" + this.f4281a + ",pos:" + this.d + ",reloadCount:" + this.e + ",total:" + this.l + ",v" + this.i + ",a" + this.j + ",c" + this.k + ']';
    }
}
