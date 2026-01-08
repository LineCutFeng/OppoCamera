package com.baidu.mshield.x6.e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.x6.f.f;
import org.json.JSONObject;

/* compiled from: PraseOnlineData.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public Context f1024a;

    public g(Context context, int i) {
        this.f1024a = context;
    }

    public JSONObject a() {
        try {
            return b();
        } catch (Throwable th) {
            this.a(th);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:70:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01c6 A[Catch: all -> 0x02de, TRY_LEAVE, TryCatch #5 {all -> 0x02de, blocks: (B:3:0x0010, B:5:0x0025, B:7:0x002e, B:9:0x0037, B:11:0x0048, B:13:0x0059, B:15:0x007c, B:20:0x008b, B:22:0x0090, B:24:0x0099, B:46:0x00fb, B:48:0x0111, B:63:0x0181, B:68:0x0196, B:71:0x019d, B:73:0x01c6, B:75:0x01e2, B:77:0x01f0, B:79:0x01f6, B:80:0x01fa, B:82:0x0200, B:83:0x020a, B:84:0x021e, B:86:0x0246, B:88:0x024f, B:89:0x0256, B:91:0x0260, B:93:0x026c, B:95:0x028b, B:97:0x0291, B:98:0x0295, B:100:0x029b, B:101:0x02a5, B:102:0x02b9, B:103:0x02be, B:26:0x00b4, B:34:0x00db, B:39:0x00e5, B:41:0x00ea, B:45:0x00f3, B:65:0x0186), top: B:114:0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0260 A[Catch: all -> 0x02de, TryCatch #5 {all -> 0x02de, blocks: (B:3:0x0010, B:5:0x0025, B:7:0x002e, B:9:0x0037, B:11:0x0048, B:13:0x0059, B:15:0x007c, B:20:0x008b, B:22:0x0090, B:24:0x0099, B:46:0x00fb, B:48:0x0111, B:63:0x0181, B:68:0x0196, B:71:0x019d, B:73:0x01c6, B:75:0x01e2, B:77:0x01f0, B:79:0x01f6, B:80:0x01fa, B:82:0x0200, B:83:0x020a, B:84:0x021e, B:86:0x0246, B:88:0x024f, B:89:0x0256, B:91:0x0260, B:93:0x026c, B:95:0x028b, B:97:0x0291, B:98:0x0295, B:100:0x029b, B:101:0x02a5, B:102:0x02b9, B:103:0x02be, B:26:0x00b4, B:34:0x00db, B:39:0x00e5, B:41:0x00ea, B:45:0x00f3, B:65:0x0186), top: B:114:0x0010 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject b() {
        /*
        // Method dump skipped, instructions count: 740
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.g.b():org.json.JSONObject");
    }

    public final void a(Throwable th) {
        f.b(th);
    }

    public static String a(Context context) {
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver == null) {
                return null;
            }
            String stringExtra = registerReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? "unknown" : stringExtra;
        } catch (Exception e) {
            f.b(e);
            return null;
        }
    }
}
