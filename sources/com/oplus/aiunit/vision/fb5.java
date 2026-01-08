package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.annotation.NonNull;
import java.net.HttpURLConnection;
import java.net.URL;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultLottieNetworkFetcher.java */
/* loaded from: classes.dex */
public final class fb5 {
    @JvmStatic
    public static final boolean a(ResolveInfo resolveInfo) {
        String str;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        String str2 = null;
        if (activityInfo != null) {
            str = activityInfo.packageName;
        } else {
            str = null;
        }
        if (str == null) {
            return false;
        }
        if (activityInfo != null) {
            str2 = activityInfo.name;
        }
        if (str2 == null) {
            return false;
        }
        String flattenToShortString = new ComponentName(activityInfo.packageName, activityInfo.name).flattenToShortString();
        Intrinsics.checkNotNullExpressionValue(flattenToShortString, "flattenToShortString(...)");
        boolean areEqual = Intrinsics.areEqual(flattenToShortString, "com.google.android.gms/.nearby.sharing.ShareSheetActivity");
        boolean areEqual2 = Intrinsics.areEqual(flattenToShortString, "com.google.android.gms/.nearby.sharing.send.SendActivity");
        boolean areEqual3 = Intrinsics.areEqual(flattenToShortString, "com.google.android.gms/.nearby.sharing.main.MainActivity");
        if (areEqual || areEqual2 || areEqual3) {
            return true;
        }
        return false;
    }

    @NonNull
    public static eb5 b(@NonNull String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new eb5(httpURLConnection);
    }
}
