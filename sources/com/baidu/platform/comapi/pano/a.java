package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.oplus.aiunit.vision.wdo;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PanoHttpUtil.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    AsyncHttpClient f1153a = new AsyncHttpClient();

    /* compiled from: PanoHttpUtil.java */
    /* renamed from: com.baidu.platform.comapi.pano.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0050a extends HttpClient.ProtoResultCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f1154a;

        public C0050a(b bVar) {
            this.f1154a = bVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            this.f1154a.a(httpStateError);
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            this.f1154a.a((b) a.this.a(str));
        }
    }

    /* compiled from: PanoHttpUtil.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(HttpClient.HttpStateError httpStateError);

        void a(T t);
    }

    public void a(String str, b<b> bVar) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme(ProxyConfig.MATCH_HTTPS);
        } else {
            builder.scheme(ProxyConfig.MATCH_HTTP);
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        a(builder, "qt", "poi");
        a(builder, "uid", str);
        a(builder, TrackHelper.KEY_ACTION_NAME, "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            bVar.a((b<b>) new b(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        a(builder, "token", authToken);
        this.f1153a.get(a(builder), new C0050a(bVar));
    }

    private void a(Uri.Builder builder, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }

    private String a(Uri.Builder builder) {
        StringBuilder a2 = wdo.a(builder.build().toString());
        a2.append(HttpClient.getPhoneInfo());
        Uri.Builder buildUpon = Uri.parse(a2.toString()).buildUpon();
        buildUpon.appendQueryParameter(BuildHeader.SIGN, AppMD5.getSignMD5String(buildUpon.build().getEncodedQuery()));
        return buildUpon.build().toString();
    }

    /* access modifiers changed from: private */
    public b a(String str) {
        if (str == null || str.equals("")) {
            return new b(PanoStateError.PANO_NOT_FOUND);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("result");
            if (optJSONObject == null) {
                return new b(PanoStateError.PANO_NOT_FOUND);
            }
            if (optJSONObject.optInt("error") != 0) {
                return new b(PanoStateError.PANO_UID_ERROR);
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("content");
            if (optJSONArray == null) {
                return new b(PanoStateError.PANO_NOT_FOUND);
            }
            b bVar = null;
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i).optJSONObject("poiinfo");
                if (optJSONObject2 != null) {
                    bVar = new b(PanoStateError.PANO_NO_ERROR);
                    bVar.a(optJSONObject2.optString("PID"));
                    bVar.a(optJSONObject2.optInt("hasstreet"));
                }
            }
            return bVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return new b(PanoStateError.PANO_NOT_FOUND);
        }
    }
}
