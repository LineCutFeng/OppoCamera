package com.baidu.lbsapi.auth;

import android.content.Context;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.onb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a */
    private Context f551a;
    private List b = null;
    private a c = null;

    /* loaded from: classes.dex */
    public interface a {
        void a(Object obj);
    }

    public g(Context context) {
        this.f551a = context;
    }

    private List a(HashMap hashMap, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            HashMap hashMap2 = new HashMap();
            for (String str : hashMap.keySet()) {
                String str2 = str.toString();
                hashMap2.put(str2, hashMap.get(str2));
            }
            arrayList.add(hashMap2);
        } else {
            for (String str3 : strArr) {
                HashMap hashMap3 = new HashMap();
                for (String str4 : hashMap.keySet()) {
                    String str5 = str4.toString();
                    hashMap3.put(str5, hashMap.get(str5));
                }
                hashMap3.put("mcode", str3);
                arrayList.add(hashMap3);
            }
        }
        return arrayList;
    }

    private void a(String str) {
        JSONObject jSONObject;
        if (str == null) {
            str = "";
        }
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("status", -1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(jSONObject.toString());
        }
    }

    public void a(HashMap hashMap, String[] strArr, String str, int i, String str2, String str3, a aVar) {
        this.b = a(hashMap, strArr);
        this.c = aVar;
        new Thread(new h(this, str, i, str2, str3)).start();
    }

    public void a(List list, String str, int i, String str2, String str3) {
        int i2;
        b.a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list == null || list.size() == 0) {
            b.c("syncConnect failed,params list is null or size is 0");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < list.size()) {
            b.a(onb.a("syncConnect resuest ", i3, "  start!!!"));
            HashMap hashMap = (HashMap) list.get(i3);
            i iVar = new i(this.f551a);
            if (iVar.a()) {
                String a2 = iVar.a(hashMap, str, i, str2, str3);
                if (a2 == null) {
                    a2 = "";
                }
                b.a(dl2.a("syncConnect resuest ", i3, "  result:", a2));
                arrayList.add(a2);
                try {
                    JSONObject jSONObject = new JSONObject(a2);
                    if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                        b.a("auth end and break");
                        a(a2);
                        return;
                    }
                } catch (JSONException unused) {
                    b.a("continue-------------------------------");
                }
            } else {
                b.a("Current network is not available.");
                arrayList.add(ErrorMessage.a("Current network is not available."));
            }
            b.a("syncConnect end");
            i3++;
        }
        StringBuilder a3 = be8.a("--iiiiii:", i3, "<><>paramList.size():");
        a3.append(list.size());
        a3.append("<><>authResults.size():");
        a3.append(arrayList.size());
        b.a(a3.toString());
        if (list.size() > 0 && i3 == list.size() && arrayList.size() > 0 && i3 == arrayList.size() && i3 - 1 > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i2));
                if (jSONObject2.has("status") && jSONObject2.getInt("status") != 0) {
                    b.a("i-1 result is not 0,return first result");
                    a((String) arrayList.get(0));
                }
            } catch (JSONException e) {
                a(ErrorMessage.a("JSONException:" + e.getMessage()));
            }
        }
    }
}
