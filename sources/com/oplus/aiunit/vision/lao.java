package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.oplus.aiunit.vision.pdo;
import com.pushsdk.R$string;

/* loaded from: classes6.dex */
public final class lao implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f6688a;
    public final /* synthetic */ nbo b;

    public lao(nbo nbo, Context context) {
        this.b = nbo;
        this.f6688a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        NotificationManager notificationManager;
        pdo pdo = pdo.a.f8458a;
        SharedPreferences a2 = pdo.a();
        boolean z2 = false;
        if (a2 != null) {
            z = a2.getBoolean("hasDefaultChannelCreated", false);
        } else {
            z = false;
        }
        if (!z) {
            int i = R$string.system_default_channel;
            Context context = this.f6688a;
            String string = context.getString(i);
            if (TextUtils.isEmpty(string)) {
                string = "System Default Channel";
            }
            this.b.getClass();
            if (!(context == null || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null)) {
                notificationManager.createNotificationChannel(new NotificationChannel("Heytap PUSH", string, 3));
                z2 = true;
            }
            SharedPreferences a3 = pdo.a();
            if (a3 != null) {
                a3.edit().putBoolean("hasDefaultChannelCreated", z2).commit();
            }
        }
    }
}
