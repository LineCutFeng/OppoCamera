package com.oplus.aiunit.vision;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ResourceUtils.java */
/* loaded from: classes11.dex */
public final class fyi implements v9a {
    public static boolean a() {
        String language = Locale.getDefault().getLanguage();
        if ("zh".equals(language) || "zh_tw".equals(language) || "zh_cn".equals(language)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.v9a
    public boolean filter(Thread thread, Throwable th) {
        Intrinsics.checkParameterIsNotNull(thread, "t");
        Intrinsics.checkParameterIsNotNull(th, "e");
        return StringsKt__StringsKt.contains$default(tmm.b(th), "com.oplus.nearx.track", false, 2, (Object) null);
    }

    @Override // com.oplus.aiunit.vision.v9a
    public String getModuleVersion() {
        return "3.4.20";
    }

    @Override // com.oplus.aiunit.vision.v9a
    public void getKvProperties() {
    }
}
