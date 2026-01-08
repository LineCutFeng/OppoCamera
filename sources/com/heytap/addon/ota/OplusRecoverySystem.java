package com.heytap.addon.ota;

import android.content.Context;
import com.heytap.addon.utils.VersionUtils;
import com.oppo.ota.OppoRecoverySystem;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class OplusRecoverySystem {
    public static void installOplusOtaPackage(Context context, ArrayList<File> arrayList) {
        if (VersionUtils.greaterOrEqualsToR()) {
            com.oplus.ota.OplusRecoverySystem.installOplusOtaPackage(context, arrayList);
        } else {
            OppoRecoverySystem.installOppoOtaPackage(context, arrayList);
        }
    }
}
