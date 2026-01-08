package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.foa;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringBuilderJVMKt;

/* compiled from: PickedYearThumbTaskMapManager.kt */
@SourceDebugExtension({"SMAP\nPickedYearThumbTaskMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearThumbTaskMapManager.kt\ncom/oplus/gallery/timelinepage/slidingwindow/PickedYearThumbTaskMapManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n1855#2,2:93\n215#3,2:95\n*S KotlinDebug\n*F\n+ 1 PickedYearThumbTaskMapManager.kt\ncom/oplus/gallery/timelinepage/slidingwindow/PickedYearThumbTaskMapManager\n*L\n48#1:93,2\n58#1:95,2\n*E\n"})
/* loaded from: classes10.dex */
public final class l7h extends ttl<a.e> {
    public final StringBuilder h = new StringBuilder();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l7h(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
    }

    @Override // com.oplus.aiunit.vision.foa
    public final coa c() {
        int i;
        boolean z;
        boolean z2;
        if (this.f9164a.compareAndSet(true, false)) {
            synchronized (this.i) {
                this.j.clear();
                Iterator it = this.i.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    IntRange intRange = this.g;
                    int first = intRange.getFirst();
                    if (intValue > intRange.getLast() || first > intValue) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && this.d.containsKey(Integer.valueOf(intValue))) {
                        this.j.add(Integer.valueOf(intValue));
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        if (this.j.isEmpty()) {
            i = -1;
        } else {
            i = ((Number) CollectionsKt__MutableCollectionsKt.removeFirst(this.j)).intValue();
        }
        if (i < 0) {
            for (Map.Entry entry : this.d.entrySet()) {
                int intValue2 = ((Number) entry.getKey()).intValue();
                IntRange intRange2 = this.g;
                int first2 = intRange2.getFirst();
                if (intValue2 > intRange2.getLast() || first2 > intValue2) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    foa.a.a(this, intValue2, null, 2);
                }
            }
            return null;
        }
        this.h.append("," + i);
        if (this.h.length() > 500) {
            e();
        }
        return (a.e) this.d.remove(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.qtl
    public final void e() {
        synchronized (this.h) {
            if (!StringsKt.isBlank(this.h)) {
                kg8.e("PickedYearThumbTaskManager", "printTaskLog." + this.c + ",v[" + this.f + "],a[" + this.g + ']' + ((Object) this.h), null);
                StringsKt__StringBuilderJVMKt.clear(this.h);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.ttl, com.oplus.aiunit.vision.foa
    public final boolean isEmpty() {
        if (!this.j.isEmpty() || this.f9164a.get()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ttl, com.oplus.aiunit.vision.foa
    public final int size() {
        return this.j.size();
    }
}
