package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n13;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionResponse.kt */
@SourceDebugExtension({"SMAP\nCaptionResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1549#2:38\n1620#2,3:39\n1549#2:42\n1620#2,3:43\n*S KotlinDebug\n*F\n+ 1 CaptionResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionResponse\n*L\n24#1:38\n24#1:39,3\n34#1:42\n34#1:43,3\n*E\n"})
/* loaded from: classes7.dex */
public class r13<T extends n13> extends ev1<xt0, T> implements gvj {
    public final int f = 5;
    @JvmField
    public xt0 g;

    @Override // com.oplus.aiunit.vision.ev1
    public final int c() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ev1
    public String toString() {
        int i = this.f3857a;
        String a2 = a();
        String str = this.b;
        xt0 xt0 = this.g;
        int size = this.d.size();
        Iterable<xt0> iterable = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt02 : iterable) {
            arrayList.add(Integer.valueOf(xt02.f12256a));
        }
        StringBuilder b = s13.b("CaptionResponse{entityType=", i, "(", a2, "), name='");
        b.append(str);
        b.append("', groupId=0, coverEntry=");
        b.append(xt0);
        b.append(", dataList.size=");
        b.append(size);
        b.append(", dataList=");
        b.append(arrayList);
        b.append("}");
        return b.toString();
    }
}
