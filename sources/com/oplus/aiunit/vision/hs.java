package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccessPackageManager.kt */
/* loaded from: classes9.dex */
public final class hs {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<String> f5191a = new ArrayList<>();

    @JvmStatic
    public static final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        ArrayList<String> arrayList = f5191a;
        if (!arrayList.contains(str)) {
            kg8.e("AccessPackageManager", "[addAccessPackage]  packageName = " + str, null);
            arrayList.add(str);
        }
    }
}
