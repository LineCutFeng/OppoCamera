package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.dsd;
import java.util.HashMap;

/* compiled from: OTrackContext.java */
/* loaded from: classes11.dex */
public final class esd {
    public static final HashMap c = new HashMap();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f3830a;
    public dsd b;

    public esd(@NonNull Context context, @Nullable dsd dsd) {
        this.f3830a = context;
        if (dsd != null) {
            if (TextUtils.isEmpty(dsd.f3398a)) {
                dsd.f3398a = m01.c(context);
            }
            if (TextUtils.isEmpty(dsd.b)) {
                dsd.b = m01.d(context);
            }
            if (TextUtils.isEmpty(dsd.c)) {
                dsd.c = m01.b(context);
            }
        } else {
            dsd = a(context);
        }
        this.b = dsd;
    }

    public static dsd a(Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("OplusTrack-OTrackContext", "createDefaultConfig PackageManager.NameNotFoundException.");
            packageInfo = null;
        }
        if (packageInfo == null) {
            return dsd.d;
        }
        dsd.a aVar = new dsd.a();
        aVar.f3399a = packageInfo.packageName;
        aVar.b = packageInfo.versionName;
        aVar.c = packageInfo.applicationInfo.loadLabel(packageManager).toString();
        return new dsd(aVar);
    }

    @NonNull
    public final dsd b() {
        if (dsd.d.equals(this.b)) {
            this.b = a(this.f3830a);
        }
        return this.b;
    }
}
