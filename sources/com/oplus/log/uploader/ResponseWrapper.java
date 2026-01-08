package com.oplus.log.uploader;

import android.util.Log;
import com.oplus.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ResponseWrapper {
    private String TAG = getClass().getSimpleName();
    private String message;
    private int statusCode;

    public ResponseWrapper(int i) {
        this.statusCode = i;
    }

    public String getMessage() {
        return this.message;
    }

    public String getReportId() {
        try {
            return new JSONObject(this.message).getJSONObject("data").optString("reportId");
        } catch (JSONException e) {
            if (Logger.isDebug()) {
                e.printStackTrace();
                return "";
            }
            String str = this.TAG;
            Log.e(str, "json exception:" + e.toString());
            return "";
        }
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public ResponseWrapper(int i, String str) {
        this.statusCode = i;
        this.message = str;
    }
}
