package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SegmentSelectedItem.kt */
@SourceDebugExtension({"SMAP\nSegmentSelectedItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentSelectedItem.kt\ncom/oplus/gallery/business_lib/model/selection/SegmentSelectedItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n1855#2,2:190\n1855#2:192\n1855#2,2:193\n1856#2:195\n1855#2,2:196\n1855#2,2:198\n1855#2,2:200\n1855#2,2:202\n1855#2,2:204\n1855#2,2:206\n1855#2,2:208\n*S KotlinDebug\n*F\n+ 1 SegmentSelectedItem.kt\ncom/oplus/gallery/business_lib/model/selection/SegmentSelectedItem\n*L\n35#1:190,2\n44#1:192\n45#1:193,2\n44#1:195\n56#1:196,2\n71#1:198,2\n84#1:200,2\n100#1:202,2\n125#1:204,2\n149#1:206,2\n161#1:208,2\n*E\n"})
/* loaded from: classes8.dex */
public final class tqj<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f10474a;
    public final LinkedHashSet<mrj<T>> b;

    public tqj() {
        this(null);
    }

    public final boolean a(T t) {
        LinkedHashSet<mrj<T>> linkedHashSet = this.b;
        if (linkedHashSet.size() == 0) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(t);
            return linkedHashSet.add(new mrj<>(linkedHashSet2, true, System.currentTimeMillis()));
        }
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            mrj mrj = (mrj) it.next();
            if (mrj.f7304a.size() < this.f10474a) {
                mrj.b = true;
                return mrj.f7304a.add(t);
            }
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(t);
        return linkedHashSet.add(new mrj<>(linkedHashSet3, true, System.currentTimeMillis()));
    }

    public final void b(Function1<? super mrj<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            function1.invoke((mrj) it.next());
        }
    }

    public final int c() {
        Iterator<T> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((mrj) it.next()).f7304a.size();
        }
        return i;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((mrj) it.next()).c));
        }
        return arrayList;
    }

    public final boolean e(T t) {
        LinkedHashSet<mrj<T>> linkedHashSet = this.b;
        if (linkedHashSet.size() == 0) {
            return false;
        }
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            mrj mrj = (mrj) it.next();
            if (mrj.f7304a.contains(t)) {
                LinkedHashSet<T> linkedHashSet2 = mrj.f7304a;
                boolean remove = linkedHashSet2.remove(t);
                mrj.b = true;
                if (linkedHashSet2.size() <= 0) {
                    linkedHashSet.remove(mrj);
                }
                return remove;
            }
        }
        return false;
    }

    public tqj(Object obj) {
        LinkedHashSet<mrj<T>> linkedHashSet = new LinkedHashSet<>();
        Intrinsics.checkNotNullParameter(linkedHashSet, "subSelectedItems");
        this.f10474a = 1000;
        this.b = linkedHashSet;
    }
}
