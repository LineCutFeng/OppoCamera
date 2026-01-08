package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class k90 {
    public static ArrayList a(List list, String str) {
        Intrinsics.checkNotNullParameter(list, str);
        return new ArrayList();
    }

    public static void b(StringBuilder sb, String str, String str2) {
        sb.append(str);
        CloudIOLogger.i(str2, sb.toString());
    }
}
