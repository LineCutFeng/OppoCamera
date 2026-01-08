package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAlgoBootstrapConfig.kt */
/* loaded from: classes9.dex */
public interface e3a {

    /* compiled from: IAlgoBootstrapConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static String a(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z) {
            Intrinsics.checkNotNullParameter(str, "source");
            Intrinsics.checkNotNullParameter(str2, "algoName");
            Intrinsics.checkNotNullParameter(inputSourceType, "inputType");
            Intrinsics.checkNotNullParameter(str3, "implementation");
            Intrinsics.checkNotNullParameter(str4, "metaProviderPath");
            return str + "#@" + str2 + "#@1#@" + inputSourceType.getTypeName() + "#@" + str3 + "#@" + str4 + "#@" + z;
        }

        public static /* synthetic */ String b(e3a e3a, String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z, int i) {
            if ((i & 16) != 0) {
                str3 = "";
            }
            if ((i & 64) != 0) {
                z = false;
            }
            return e3a.b(str, str2, inputSourceType, str3, str4, z);
        }
    }

    Set<AvEffect> a();

    String b(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z);

    Map<AvEffect, String> c();

    Map<AvEffect, String> d();
}
