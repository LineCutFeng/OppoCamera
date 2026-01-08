package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GeneralSoftThresholdFilter.kt */
@SourceDebugExtension({"SMAP\nGeneralSoftThresholdFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralSoftThresholdFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSoftThresholdFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,270:1\n1855#2:271\n1855#2,2:272\n1856#2:274\n766#2:281\n857#2,2:282\n1549#2:284\n1620#2,3:285\n766#2:288\n857#2,2:289\n766#2:291\n857#2,2:292\n1549#2:294\n1620#2,3:295\n766#2:298\n857#2,2:299\n1549#2:301\n1620#2,3:302\n17#3,6:275\n*S KotlinDebug\n*F\n+ 1 GeneralSoftThresholdFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSoftThresholdFilter\n*L\n52#1:271\n56#1:272,2\n52#1:274\n128#1:281\n128#1:282,2\n135#1:284\n135#1:285,3\n155#1:288\n155#1:289,2\n171#1:291\n171#1:292,2\n178#1:294\n178#1:295,3\n224#1:298\n224#1:299,2\n231#1:301\n231#1:302,3\n81#1:275,6\n*E\n"})
/* loaded from: classes7.dex */
public final class qv8 {
    public static final List a(List list, float f) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((xt0) obj).h > f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList((Collection) CollectionsKt.take(arrayList, 500));
    }
}
