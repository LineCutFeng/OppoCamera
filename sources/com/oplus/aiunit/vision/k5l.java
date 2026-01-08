package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SqliteResponse.kt */
@SourceDebugExtension({"SMAP\nSqliteResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SqliteResponse.kt\ncom/oplus/andes/photos/kit/search/response/SqliteResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1549#2:35\n1620#2,3:36\n*S KotlinDebug\n*F\n+ 1 SqliteResponse.kt\ncom/oplus/andes/photos/kit/search/response/SqliteResponse\n*L\n30#1:35\n30#1:36,3\n*E\n"})
/* loaded from: classes7.dex */
public final class k5l extends ev1<xt0, g5l> {
    @JvmField
    public int f;
    @JvmField
    public xt0 g;
    @JvmField
    public int h;

    @Override // com.oplus.aiunit.vision.ev1
    public final int c() {
        return 3;
    }

    @Override // com.oplus.aiunit.vision.ev1
    public final String toString() {
        int i = this.f3857a;
        String a2 = a();
        String str = this.b;
        int i2 = this.f;
        xt0 xt0 = this.g;
        int i3 = this.h;
        int size = this.d.size();
        Iterable<xt0> iterable = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt02 : iterable) {
            arrayList.add(Integer.valueOf(xt02.f12256a));
        }
        StringBuilder b = s13.b("SqliteResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', groupId=", i2, ", coverEntry=");
        b.append(xt0);
        b.append(", compositePositionType=");
        b.append(i3);
        b.append(", dataList.size=");
        b.append(size);
        b.append(", dataList=");
        b.append(arrayList);
        b.append("}");
        return b.toString();
    }
}
