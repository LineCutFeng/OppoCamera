package com.oplus.aiunit.vision;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceFlag.kt */
/* loaded from: classes9.dex */
public final class g2l implements hha, d7a {
    @JvmStatic
    public static final String c(int i) {
        if (i == -1) {
            return "SYNC_NOT_START";
        }
        if (i == 0) {
            return "SYNC_DEFAULT";
        }
        if (i == 1) {
            return "SYNC_FULL";
        }
        if (i == 2) {
            return "SYNC_IGNORE_HIGH_TEMP";
        }
        if (i == 4) {
            return "SYNC_IGNORE_LOW_BATTERY";
        }
        if (i == 8) {
            return "SYNC_ALLOW_DOWNLOAD_ON_MOBILE";
        }
        if (i == 16) {
            return "SYNC_IGNORE_POWER_SAVING_MODE";
        }
        if (i == 32) {
            return "SYNC_RETRY";
        }
        if (i == 64) {
            return "ONLY_WHEN_DATA_CHANGED";
        }
        if (i == 128) {
            return "ONLY_RECOVERY_META_DATA";
        }
        if (i != 256) {
            return bic.a("unknown ", i);
        }
        return "ONLY_DOWNLOAD_ORIGIN_FILE";
    }

    @JvmStatic
    public static final boolean d(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.hha
    public List a(CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "inetAddresses");
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.d7a
    public yde b(yde yde, yde yde2) {
        Intrinsics.checkNotNullParameter(yde, "oldRecord");
        Intrinsics.checkNotNullParameter(yde2, "newRecord");
        yde2.l(yde);
        return yde2;
    }
}
