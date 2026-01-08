package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PasserbyInfo.kt */
@SourceDebugExtension({"SMAP\nPasserbyInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasserbyInfo.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/passerby/PasserbyInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,121:1\n766#2:122\n857#2,2:123\n1549#2:125\n1620#2,3:126\n1963#2,14:129\n257#3,6:143\n344#3,3:149\n*S KotlinDebug\n*F\n+ 1 PasserbyInfo.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/passerby/PasserbyInfo\n*L\n54#1:122\n54#1:123,2\n62#1:125\n62#1:126,3\n70#1:129,14\n115#1:143,6\n115#1:149,3\n*E\n"})
/* loaded from: classes10.dex */
public final class xte {

    /* renamed from: a  reason: collision with root package name */
    public final sqj f12262a;
    public final List<vkb> b;
    public final int c;

    public xte(sqj sqj, List<vkb> list, int i) {
        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
        Intrinsics.checkNotNullParameter(list, "layerInfoList");
        this.f12262a = sqj;
        this.b = list;
        this.c = i;
    }

    public final ArrayList a() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.b) {
            vkb vkb = (vkb) obj;
            if (!vkb.f || vkb.g) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((vkb) it.next()).f11305a));
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xte)) {
            return false;
        }
        xte xte = (xte) obj;
        if (Intrinsics.areEqual(this.f12262a, xte.f12262a) && Intrinsics.areEqual(this.b, xte.b) && this.c == xte.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ra3.a(this.b, this.f12262a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasserbyInfo(segmentResult=");
        sb.append(this.f12262a);
        sb.append(", layerInfoList=");
        sb.append(this.b);
        sb.append(", groupId=");
        return kj1.a(sb, this.c, ')');
    }
}
