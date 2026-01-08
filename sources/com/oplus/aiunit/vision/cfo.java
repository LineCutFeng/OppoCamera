package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class cfo {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2780a;

    public cfo(Context context) {
        this.f2780a = context;
    }

    public final byte[] a(String str, String str2) {
        boolean z;
        if (str == null || str.length() <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String a2 = vdo.a(new StringBuilder(), fhe.b, "/feedback-app/ocs/putobjectapp");
        File file = new File(str);
        try {
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            LogUtil.d("feedbackc.feedbackh", "file buffer size is " + length);
            fileInputStream.read(bArr);
            fileInputStream.close();
            String encodeToString = Base64.encodeToString(bArr, 2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", file.getName());
            jSONObject.put(BusinessConstants.AI_RECALL_RESOURCE_FILE, encodeToString);
            jSONObject.put("id", str2);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, HeaderInfoHelper.getAppCode(this.f2780a));
            return gq1.i(a2, jSONObject.toString());
        } catch (FileNotFoundException unused) {
            LogUtil.e("feedbackc.feedbackh", "FileNotFoundException");
            return null;
        } catch (IOException unused2) {
            LogUtil.e("feedbackc.feedbackh", "IOException");
            return null;
        } catch (Exception unused3) {
            LogUtil.e("feedbackc.feedbackh", "Exception");
            return null;
        }
    }
}
