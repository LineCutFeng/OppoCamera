package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.slotcarouse.SourceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PickedYearCarouselMode.kt */
@SourceDebugExtension({"SMAP\nPickedYearCarouselMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearCarouselMode.kt\ncom/oplus/gallery/timelinepage/slotcarouse/mode/PickedYearCarouselMode\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1603#2,9:152\n1855#2:161\n1856#2:163\n1612#2:164\n1#3:162\n*S KotlinDebug\n*F\n+ 1 PickedYearCarouselMode.kt\ncom/oplus/gallery/timelinepage/slotcarouse/mode/PickedYearCarouselMode\n*L\n88#1:152,9\n88#1:161\n88#1:163\n88#1:164\n88#1:162\n*E\n"})
/* loaded from: classes10.dex */
public final class p6h extends f73 {
    public final ArrayList f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p6h(TimelineView timelineView, TimelineViewModel timelineViewModel) {
        super(timelineView, timelineViewModel);
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(timelineViewModel, "timelineViewModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(SourceType.IMAGE);
        arrayList.add(SourceType.VIDEO);
        this.f = arrayList;
    }

    @Override // com.oplus.aiunit.vision.f73
    public final List<g73> a(List<Integer> list) {
        boolean z;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(list, "list");
        boolean g = g(list);
        String str = this.c;
        if (g) {
            kg8.e(str, "adjustList. all count not enough --> " + list.size() + FilenameUtils.EXTENSION_SEPARATOR, null);
            list = CollectionsKt.emptyList();
        } else if (list.size() != 1) {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Integer num : list) {
                int intValue = num.intValue();
                int c = c(intValue);
                List list2 = (List) linkedHashMap.get(Integer.valueOf(c));
                if (list2 != null) {
                    list2.add(Integer.valueOf(intValue));
                } else {
                    linkedHashMap.put(Integer.valueOf(c), CollectionsKt.mutableListOf(Integer.valueOf(intValue)));
                }
            }
            for (List<Integer> list3 : linkedHashMap.values()) {
                if (g(list3)) {
                    kg8.e(str, "buildNode. all count not enough --> " + list3.size() + FilenameUtils.EXTENSION_SEPARATOR, null);
                } else {
                    gam g2 = this.f4017a.n.d.n().g(c(list3.get(0).intValue()));
                    if (g2 != null) {
                        i = g2.l;
                    } else {
                        i = -1;
                    }
                    if (i < 0) {
                        kg8.o(str, "buildNode. coverIndex invalid " + i + FilenameUtils.EXTENSION_SEPARATOR, null);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<Integer> it = list3.iterator();
                        int i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                int i3 = i2 + 1;
                                int intValue2 = it.next().intValue();
                                if (intValue2 == i) {
                                    arrayList.addAll(list3.subList(i2, list3.size()));
                                    arrayList.addAll(arrayList2);
                                    arrayList.add(list3.get(i2));
                                    break;
                                }
                                arrayList2.add(Integer.valueOf(intValue2));
                                i2 = i3;
                            }
                        }
                    }
                }
            }
            if (arrayList.size() == 2) {
                list = CollectionsKt.listOf(arrayList.get(0));
            } else {
                list = CollectionsKt.toList(arrayList);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int i4 = -1;
        for (Number number : list) {
            int intValue3 = number.intValue();
            if (i4 == -1) {
                z = false;
                z2 = true;
                i4 = intValue3;
            } else {
                z2 = false;
                if (i4 == intValue3) {
                    i4 = -1;
                    z = true;
                } else {
                    z = false;
                }
            }
            g73 b = b(intValue3, !z2, !z);
            if (b != null) {
                arrayList3.add(b);
            }
        }
        return arrayList3;
    }

    @Override // com.oplus.aiunit.vision.f73
    public final int c(int i) {
        return this.f4017a.n.d.i().J(i);
    }

    @Override // com.oplus.aiunit.vision.f73
    public final ArrayList d() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.f73
    public final void f(int i, int i2) {
        kg8.e(this.c, cfi.a("switchCover. ", i, ". ", i2), null);
        ybm n = this.f4017a.n.d.n();
        gam g = n.g(i);
        if (g != null) {
            g.d(i2);
            n.l(i);
        }
    }

    public final boolean g(List<Integer> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() == 1) {
            String l = this.f4017a.l();
            if (this.b.N(list.get(0).intValue(), l) instanceof uvb) {
                return true;
            }
        }
        return false;
    }
}
