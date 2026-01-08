package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.core.content.pm.PackageInfoCompat;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppVersionChecker.kt */
@SourceDebugExtension({"SMAP\nAppVersionChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVersionChecker.kt\ncom/oplus/travelengine/control/checker/AppVersionChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n1855#2,2:26\n*S KotlinDebug\n*F\n+ 1 AppVersionChecker.kt\ncom/oplus/travelengine/control/checker/AppVersionChecker\n*L\n14#1:26,2\n*E\n"})
/* loaded from: classes4.dex */
public final class l51 implements ua3 {

    /* renamed from: a  reason: collision with root package name */
    public final List<k51> f6620a;

    public l51(k51... k51Arr) {
        Intrinsics.checkNotNullParameter(k51Arr, "info");
        this.f6620a = ArraysKt.toList(k51Arr);
    }

    @Override // com.oplus.aiunit.vision.ua3
    public final String a() {
        return "AppVersionChecker";
    }

    @Override // com.oplus.aiunit.vision.ua3
    public final boolean b(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<T> it = this.f6620a.iterator();
        do {
            z = true;
            if (!it.hasNext()) {
                return true;
            }
            k51 k51 = (k51) it.next();
            long j = k51.b;
            Intrinsics.checkNotNullParameter(context, "context");
            String str = k51.f6153a;
            Intrinsics.checkNotNullParameter(str, "packageName");
            if (j >= 0) {
                PackageInfo a2 = i51.a(context, str);
                if (a2 == null) {
                    d0c.a("AppUtils", "pls check the app [" + str + "] is installed");
                } else {
                    long longVersionCode = PackageInfoCompat.getLongVersionCode(a2);
                    if (longVersionCode <= j) {
                        d0c.a("AppUtils", "[" + str + "] version: " + longVersionCode + " not support");
                    } else {
                        continue;
                    }
                }
            }
            z = false;
            continue;
        } while (z);
        return false;
    }
}
