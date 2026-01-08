package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* compiled from: CloudJumpHelper.java */
/* loaded from: classes6.dex */
public final class ek3 {
    public static boolean a(Activity activity, @Nullable Intent intent, boolean z) {
        if (!qd3.a(activity)) {
            return false;
        }
        if (intent == null) {
            bw4.f(5, "CloudJumpHelper", "jumpCloud error: no install cloud application");
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            bw4.f(5, "CloudJumpHelper", "jumpCloud error: " + e.getMessage());
            if (!z || !qd3.a(activity)) {
                return false;
            }
            bw4.f(2, "CloudJumpHelper", "jumpMain --> module: null");
            return a(activity, c(activity, null, "android.intent.action.MAIN"), false);
        }
    }

    public static void b(Activity activity) {
        if (qd3.a(activity)) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("htcloud://cloud.heytap.com/route?pageType=2&pageId=24&module=album")));
            } catch (Exception e) {
                bw4.f(5, "CloudJumpHelper", "jump jumpByScheme error: " + e.getMessage());
            }
        }
    }

    @Nullable
    public static Intent c(Activity activity, @Nullable String str, String str2) {
        String a2 = rd3.a(activity);
        if (TextUtils.isEmpty(a2)) {
            bw4.f(5, "CloudJumpHelper", "connectToOcrService. TextUtils.isEmpty(targetName) is true.");
            return null;
        }
        Intent intent = new Intent();
        intent.setPackage(a2);
        intent.setAction(str2);
        intent.putExtra("package", activity.getPackageName());
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("module", str);
        }
        return intent;
    }
}
