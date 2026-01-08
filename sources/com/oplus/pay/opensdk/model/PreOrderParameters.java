package com.oplus.pay.opensdk.model;

import android.util.Log;
import androidx.annotation.Keep;
import com.client.platform.opensdk.pay.XORUtils;
import com.oplus.aiunit.vision.dve;
import com.oplus.aiunit.vision.mz4;
import java.lang.reflect.Field;
import org.json.JSONObject;

@Keep
/* loaded from: classes11.dex */
public class PreOrderParameters extends ObtainParameters {
    public String acrossScreen;
    public String mAttach = "";
    public String mAutoOrderChannel;
    public String mChannelId;
    public String mCountryCode;
    public String mCurrencyName;
    public String mToken;
    public String prePayToken;

    public String convert() {
        JSONObject jSONObject = new JSONObject();
        Field[] fields = getClass().getFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                if ("mTagKey".equals(field.getName())) {
                    jSONObject.put(XORUtils.encrypt("eIxxCmq", 8), field.get(this));
                } else {
                    jSONObject.put(field.getName(), field.get(this));
                }
            } catch (Exception e) {
                String b = mz4.b(e, new StringBuilder("convert error. exception : "));
                if (dve.d()) {
                    Log.i("PayLog:" + dve.c(), b);
                }
            }
        }
        return jSONObject.toString();
    }

    public String toString() {
        return convert();
    }
}
