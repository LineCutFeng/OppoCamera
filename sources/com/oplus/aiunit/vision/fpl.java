package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemPropertyUtils.kt */
/* loaded from: classes4.dex */
public final class fpl {
    public static String a() {
        Intrinsics.checkNotNullParameter("persist.sys.assert.panic", "propertyName");
        Intrinsics.checkNotNullParameter(GalleryOpenProvider.STRING_FALSE, "defValue");
        String str = SystemProperties.get("persist.sys.assert.panic", GalleryOpenProvider.STRING_FALSE);
        if (str == null) {
            return "";
        }
        return str;
    }
}
