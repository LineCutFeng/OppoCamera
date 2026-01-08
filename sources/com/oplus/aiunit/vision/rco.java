package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Process;
import android.util.Log;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;

/* loaded from: classes4.dex */
public final class rco {

    /* renamed from: a  reason: collision with root package name */
    public g8b f9377a;
    public n8b b;
    public z7b m;
    public String c = null;
    public String d = null;
    public String e = null;
    public String f = null;
    public int g = 0;
    public boolean h = true;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public Context l = null;
    public final a n = new a();

    /* loaded from: classes4.dex */
    public class a implements jbo {
        public a() {
        }

        public final void a() {
            StringBuilder sb = new StringBuilder();
            rco rco = rco.this;
            sb.append(rco.c);
            sb.append(" upgrade later!");
            Log.d("SauJar", sb.toString());
            rco.f9377a.dismiss();
        }

        public final void b() {
            StringBuilder d = h19.d("Install Button clicked. install ");
            rco rco = rco.this;
            d.append(rco.c);
            d.append("now!");
            Log.d("SauJar", d.toString());
            Intent a2 = rco.a(rco, rco.l, new Intent(caj.b));
            if (a2 != null) {
                a2.putExtra("type", "appJar");
                a2.putExtra(TrackHelper.KEY_ACTION_NAME, 1);
                a2.putExtra("pkgName", rco.c);
                rco.l.startService(a2);
            }
            rco.f9377a.dismiss();
        }

        public final void c() {
            StringBuilder sb = new StringBuilder();
            rco rco = rco.this;
            sb.append(rco.c);
            sb.append(" exit upgrade!");
            Log.d("SauJar", sb.toString());
            rco.f9377a.dismiss();
            rco.getClass();
            Process.killProcess(Process.myPid());
        }

        public final void d() {
            StringBuilder d = h19.d("Upgrade Button clicked. Download ");
            rco rco = rco.this;
            d.append(rco.c);
            d.append("now!");
            Log.d("SauJar", d.toString());
            Intent a2 = rco.a(rco, rco.l, new Intent(caj.b));
            if (a2 != null) {
                a2.putExtra("type", "appJar");
                a2.putExtra(TrackHelper.KEY_ACTION_NAME, 0);
                a2.putExtra("pkgName", rco.c);
                if (rco.k) {
                    a2.putExtra("fileDeleted", true);
                }
                rco.l.startService(a2);
            }
            StringBuilder d2 = h19.d("mpkg = ");
            d2.append(rco.c);
            d2.append(",mContext.getPackageName = ");
            d2.append(rco.l.getPackageName());
            d2.append(",mCanUseOld = ");
            al2.a(d2, rco.h, "SauJar");
            rco.f9377a.dismiss();
            if (!rco.h && rco.c.equals(rco.l.getPackageName())) {
                Context context = rco.l;
                if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                    rco.b.show();
                }
            }
        }
    }

    public static Intent a(rco rco, Context context, Intent intent) {
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.size() != 1) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }
}
