package com.oplus.pay.opensdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.b8l;
import com.oplus.aiunit.vision.dve;
import com.oplus.aiunit.vision.eve;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class PaySdkReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        dve.b("action：" + intent.getAction());
        if (intent.getAction().equalsIgnoreCase(eve.f)) {
            try {
                String stringExtra = intent.getStringExtra("response");
                dve.b("response：" + stringExtra);
                JSONObject jSONObject = new JSONObject(stringExtra);
                if (jSONObject.has("reportToSdk")) {
                    z = jSONObject.getBoolean("reportToSdk");
                } else {
                    z = false;
                }
                if (z) {
                    String str = "";
                    if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE)) {
                        str = jSONObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(GalleryOpenProvider.COLUMN_RESULT_ID, str);
                    hashMap.put("fail_package", "APK");
                    b8l.a.f2262a.b(context, "event_id_pay_center_start_up_status", hashMap);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
