package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.zm7;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.io.FileUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AcFreqController.java */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public List<y> f446a;

    public w(Context context, List<y> list) {
        this.f446a = list;
    }

    public String a(String str) {
        for (y yVar : this.f446a) {
            if (yVar.b(str)) {
                StringBuilder b = zm7.b(str, " request is interrupted by ");
                b.append(yVar.a());
                AcLogUtil.i("AcFreqController", b.toString());
                return yVar.a();
            }
        }
        for (y yVar2 : this.f446a) {
            yVar2.a(str);
        }
        return null;
    }

    /* compiled from: AcFreqController.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Context f447a;
        public JSONObject b;
        public List<y> c;

        public a(Context context, String str) {
            this.f447a = context;
            try {
                String str2 = (String) k0.a(context).a(AcConstants.SP_KEY_SDK_CONFIG, "");
                if (TextUtils.isEmpty(str2)) {
                    AcLogUtil.i("AcFreqController", "read default json");
                    str2 = FileUtils.readStringFromAssert(context, "app_req_feq_config.json");
                }
                if (!TextUtils.isEmpty(str2)) {
                    AcLogUtil.i("AcFreqController", "parse config json");
                    this.b = new JSONObject(str2).getJSONObject(str);
                }
            } catch (Exception e) {
                AcLogUtil.e("AcFreqController", "parse config error! " + e);
            }
            if (this.b == null) {
                this.b = new JSONObject();
            }
            this.c = new ArrayList();
        }

        public a a(String str) {
            if (str.equals("STRATEGY_ERROR")) {
                this.c.add(new u(this.b, this.f447a));
            } else if (!str.equals("STRATEGY_SUCCESS")) {
                AcLogUtil.e("AcFreqController", "addStrategy error! no strategy: ".concat(str));
            } else {
                this.c.add(new x(this.b, this.f447a));
            }
            return this;
        }

        @NonNull
        public w a() {
            return new w(this.f447a, this.c);
        }
    }

    public void a(String str, AcApiResponse<?> acApiResponse) {
        for (y yVar : this.f446a) {
            yVar.a(str, acApiResponse);
        }
    }
}
