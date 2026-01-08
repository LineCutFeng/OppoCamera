package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.x6.b.c;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.j;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.xclient.gdid.a;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: HandleZidChecktor.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public Context f1021a;
    public c b;
    public int c;
    public int d;

    public e(Context context, int i) {
        this(context, i, 0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(56:10|(53:17|(3:110|21|(1:23))|28|(1:33)(1:32)|34|35|36|37|38|39|40|41|42|43|(1:45)|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|(3:64|65|66)|67|68|69|(1:71)(1:72)|73|(1:75)(2:106|76)|79|80|108|81|84|85|(1:87)|88|(2:93|89)|(2:95|(1:97))(1:98)|99|100|103|104)(55:14|(1:16)|28|(1:30)|33|34|35|36|37|38|39|40|41|42|43|(0)|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|(0)|67|68|69|(0)(0)|73|(0)(0)|79|80|108|81|84|85|(0)|88|(3:91|93|89)|112|(0)(0)|99|100|103|104)|25|28|(0)|33|34|35|36|37|38|39|40|41|42|43|(0)|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|(0)|67|68|69|(0)(0)|73|(0)(0)|79|80|108|81|84|85|(0)|88|(1:89)|112|(0)(0)|99|100|103|104) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009c, code lost:
        if (android.text.TextUtils.isEmpty(r6) == false) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x020b, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x020c, code lost:
        com.baidu.mshield.x6.f.f.b(r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00aa A[Catch: all -> 0x026e, TryCatch #1 {all -> 0x0271, blocks: (B:4:0x0006, B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x0017, B:12:0x0073, B:14:0x0079, B:17:0x0080, B:19:0x0086, B:27:0x00a1, B:28:0x00a4, B:30:0x00aa, B:34:0x00b2, B:36:0x00c6, B:38:0x00d7, B:40:0x00f9, B:42:0x010a, B:46:0x0121, B:48:0x0128, B:50:0x0142, B:52:0x014b, B:54:0x0159, B:56:0x0169, B:58:0x017a, B:60:0x0187, B:62:0x0194, B:64:0x01a5, B:66:0x01af, B:67:0x01b6, B:69:0x01c1, B:73:0x01cc, B:75:0x01db, B:78:0x01f9, B:79:0x01fc, B:83:0x020c, B:85:0x0211, B:88:0x0219, B:93:0x0238, B:95:0x024e, B:97:0x0259, B:98:0x0266, B:99:0x026c), top: B:105:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01a5 A[Catch: all -> 0x026e, TRY_LEAVE, TryCatch #1 {all -> 0x0271, blocks: (B:4:0x0006, B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x0017, B:12:0x0073, B:14:0x0079, B:17:0x0080, B:19:0x0086, B:27:0x00a1, B:28:0x00a4, B:30:0x00aa, B:34:0x00b2, B:36:0x00c6, B:38:0x00d7, B:40:0x00f9, B:42:0x010a, B:46:0x0121, B:48:0x0128, B:50:0x0142, B:52:0x014b, B:54:0x0159, B:56:0x0169, B:58:0x017a, B:60:0x0187, B:62:0x0194, B:64:0x01a5, B:66:0x01af, B:67:0x01b6, B:69:0x01c1, B:73:0x01cc, B:75:0x01db, B:78:0x01f9, B:79:0x01fc, B:83:0x020c, B:85:0x0211, B:88:0x0219, B:93:0x0238, B:95:0x024e, B:97:0x0259, B:98:0x0266, B:99:0x026c), top: B:105:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01ca  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01db A[Catch: all -> 0x026e, TRY_LEAVE, TryCatch #1 {all -> 0x0271, blocks: (B:4:0x0006, B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x0017, B:12:0x0073, B:14:0x0079, B:17:0x0080, B:19:0x0086, B:27:0x00a1, B:28:0x00a4, B:30:0x00aa, B:34:0x00b2, B:36:0x00c6, B:38:0x00d7, B:40:0x00f9, B:42:0x010a, B:46:0x0121, B:48:0x0128, B:50:0x0142, B:52:0x014b, B:54:0x0159, B:56:0x0169, B:58:0x017a, B:60:0x0187, B:62:0x0194, B:64:0x01a5, B:66:0x01af, B:67:0x01b6, B:69:0x01c1, B:73:0x01cc, B:75:0x01db, B:78:0x01f9, B:79:0x01fc, B:83:0x020c, B:85:0x0211, B:88:0x0219, B:93:0x0238, B:95:0x024e, B:97:0x0259, B:98:0x0266, B:99:0x026c), top: B:105:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x024e A[Catch: all -> 0x026e, TryCatch #1 {all -> 0x0271, blocks: (B:4:0x0006, B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x0017, B:12:0x0073, B:14:0x0079, B:17:0x0080, B:19:0x0086, B:27:0x00a1, B:28:0x00a4, B:30:0x00aa, B:34:0x00b2, B:36:0x00c6, B:38:0x00d7, B:40:0x00f9, B:42:0x010a, B:46:0x0121, B:48:0x0128, B:50:0x0142, B:52:0x014b, B:54:0x0159, B:56:0x0169, B:58:0x017a, B:60:0x0187, B:62:0x0194, B:64:0x01a5, B:66:0x01af, B:67:0x01b6, B:69:0x01c1, B:73:0x01cc, B:75:0x01db, B:78:0x01f9, B:79:0x01fc, B:83:0x020c, B:85:0x0211, B:88:0x0219, B:93:0x0238, B:95:0x024e, B:97:0x0259, B:98:0x0266, B:99:0x026c), top: B:105:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0266 A[Catch: all -> 0x026e, TryCatch #1 {all -> 0x0271, blocks: (B:4:0x0006, B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x0017, B:12:0x0073, B:14:0x0079, B:17:0x0080, B:19:0x0086, B:27:0x00a1, B:28:0x00a4, B:30:0x00aa, B:34:0x00b2, B:36:0x00c6, B:38:0x00d7, B:40:0x00f9, B:42:0x010a, B:46:0x0121, B:48:0x0128, B:50:0x0142, B:52:0x014b, B:54:0x0159, B:56:0x0169, B:58:0x017a, B:60:0x0187, B:62:0x0194, B:64:0x01a5, B:66:0x01af, B:67:0x01b6, B:69:0x01c1, B:73:0x01cc, B:75:0x01db, B:78:0x01f9, B:79:0x01fc, B:83:0x020c, B:85:0x0211, B:88:0x0219, B:93:0x0238, B:95:0x024e, B:97:0x0259, B:98:0x0266, B:99:0x026c), top: B:105:0x0006 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
        // Method dump skipped, instructions count: 632
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.e.a():void");
    }

    public e(Context context, int i, int i2) {
        this.f1021a = context;
        this.c = i;
        this.d = i2;
        this.b = new c(context);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [int, boolean] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fc A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:17:0x005e, B:22:0x0074, B:27:0x007f, B:31:0x0096, B:34:0x00c9, B:39:0x00f3, B:41:0x00fc, B:43:0x0103, B:47:0x0112, B:48:0x014a, B:19:0x0063), top: B:52:0x005e }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0103 A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #1 {all -> 0x0173, blocks: (B:17:0x005e, B:22:0x0074, B:27:0x007f, B:31:0x0096, B:34:0x00c9, B:39:0x00f3, B:41:0x00fc, B:43:0x0103, B:47:0x0112, B:48:0x014a, B:19:0x0063), top: B:52:0x005e }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(org.json.JSONObject r15) {
        /*
        // Method dump skipped, instructions count: 376
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.e.e.a(org.json.JSONObject):void");
    }

    public final String a(String str, boolean z) {
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                int optInt = optJSONObject.optInt("eid");
                int optInt2 = optJSONObject.optInt("pattern");
                String optString = optJSONObject.optString(MapController.ITEM_LAYER_TAG);
                String optString2 = optJSONObject.optString("value");
                if (optInt2 != 0) {
                    str2 = "";
                    if (optInt2 == 2 || optInt2 == 3) {
                        String[] split = optString.split("\\|");
                        String str4 = split[0];
                        String str5 = split[1];
                        if (split.length == 3) {
                            str2 = split[2];
                        }
                        if (optInt2 == 2) {
                            if (z) {
                                str3 = (String) a.a(25, optString, optString2, (Object) null);
                            } else {
                                str3 = j.b(str4, str5, str2, optString2);
                            }
                        } else if (z) {
                            str3 = (String) a.a(26, optString, optString2, (Object) null);
                        } else {
                            str3 = j.a(str4, str5, str2, optString2);
                        }
                    }
                    jSONObject.put(String.valueOf(optInt), str2);
                } else if (z) {
                    str3 = (String) a.a(24, optString, optString2, (Object) null);
                } else {
                    str3 = String.valueOf(f.c(optString));
                }
                str2 = str3;
                jSONObject.put(String.valueOf(optInt), str2);
            }
        } catch (Throwable th) {
            f.b(th);
        }
        return jSONObject.toString();
    }
}
