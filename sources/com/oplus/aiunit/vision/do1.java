package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public class do1 {
    public static int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 23) {
            return 23;
        }
        switch (i) {
            case 102:
                return 2;
            case 103:
                return 3;
            case 104:
                return 4;
            case 105:
                return 5;
            case 106:
                return 6;
            case 107:
                return 7;
            case 108:
                return 8;
            case 109:
                return 9;
            case 110:
                return 10;
            case 111:
                return 11;
            default:
                switch (i) {
                    case 1001:
                        return 12;
                    case 1002:
                        return 13;
                    case 1003:
                        return 14;
                    case 1004:
                        return 15;
                    case 1005:
                        return 16;
                    case 1006:
                        return 17;
                    default:
                        return i;
                }
        }
    }

    public static void b(String str, @WorkerThread Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "eventId");
        ynm.c(kom.b, str, "2006014", null, false, function1, 12);
    }
}
