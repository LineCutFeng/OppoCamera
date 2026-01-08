package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewExposureCount.kt */
@SourceDebugExtension({"SMAP\nViewExposureCount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExposureCount.kt\ncom/oplus/gallery/foundation/ui/exposure/ViewExposureCount\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1864#2,3:140\n*S KotlinDebug\n*F\n+ 1 ViewExposureCount.kt\ncom/oplus/gallery/foundation/ui/exposure/ViewExposureCount\n*L\n41#1:140,3\n*E\n"})
/* loaded from: classes9.dex */
public final class xln {

    /* renamed from: a  reason: collision with root package name */
    public final String f12179a = "icon";
    public final ArrayList<yln> b = new ArrayList<>();

    public xln(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "itemIdList");
        Intrinsics.checkNotNullParameter("icon", "itemType");
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.b.add(new yln(this.f12179a, (String) obj, i));
            i = i2;
        }
    }
}
