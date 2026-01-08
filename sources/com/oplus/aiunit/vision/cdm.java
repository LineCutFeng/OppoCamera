package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: TimelineReloadInfo.kt */
@SourceDebugExtension({"SMAP\nTimelineReloadInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineReloadInfo.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineReloadInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n1#2:228\n1855#3,2:229\n*S KotlinDebug\n*F\n+ 1 TimelineReloadInfo.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineReloadInfo\n*L\n196#1:229,2\n*E\n"})
/* loaded from: classes8.dex */
public class cdm {
    public final nbb[] b;

    /* renamed from: a  reason: collision with root package name */
    public long f2743a = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public final LinkedHashMap f = new LinkedHashMap();

    public cdm(int i) {
        this.b = new nbb[i];
    }

    public static boolean c(afi afi) {
        if (w65.j(afi.f1913a) || w65.j(afi.b) || w65.j(afi.c)) {
            return true;
        }
        return false;
    }

    public final int a(IntRange intRange, long j) {
        boolean z;
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            nbb b = b(nextInt);
            if (b != null && b.d == j && b.f7521a == nextInt) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                this.d = (intRange.getLast() - nextInt) + 1;
                return nextInt;
            }
        }
        return -1;
    }

    public final nbb b(int i) {
        boolean z;
        if (i < 0) {
            return null;
        }
        nbb[] nbbArr = this.b;
        nbb nbb = nbbArr[i % nbbArr.length];
        if (nbb == null) {
            return null;
        }
        if (nbb.f7521a == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return nbb;
        }
        return null;
    }

    public final void d(int i, nbb nbb) {
        qlc qlc;
        fue fue;
        qlc qlc2;
        fue fue2;
        if (i >= 0) {
            nbb[] nbbArr = this.b;
            nbb nbb2 = nbbArr[i % nbbArr.length];
            LinkedHashMap linkedHashMap = this.f;
            if (!(nbb2 == null || (qlc2 = nbb2.b) == null || (fue2 = qlc2.b) == null)) {
                Intrinsics.checkNotNull(fue2);
                Integer num = (Integer) linkedHashMap.get(fue2.toString());
                if (num != null && num.intValue() == nbb2.f7521a) {
                    linkedHashMap.remove(fue2.toString());
                }
            }
            if (!(nbb == null || (qlc = nbb.b) == null || (fue = qlc.b) == null)) {
                String fue3 = fue.toString();
                Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
                linkedHashMap.put(fue3, Integer.valueOf(nbb.f7521a));
            }
            nbbArr[i % nbbArr.length] = nbb;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[ver:");
        sb.append(this.f2743a);
        sb.append(", start:");
        sb.append(this.c);
        sb.append(", count:");
        sb.append(this.d);
        sb.append(", total:");
        return kj1.a(sb, this.e, ']');
    }
}
