package com.oplus.pay.opensdk.chain;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.ank;
import com.oplus.aiunit.vision.b6a;
import com.oplus.aiunit.vision.dve;
import com.oplus.aiunit.vision.ga3;
import com.oplus.aiunit.vision.oa5;
import com.oplus.aiunit.vision.ttb;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.model.request.QueryPreOrderRequest;
import com.oplus.pay.opensdk.model.response.PreOrderResponse;
import com.oplus.pay.opensdk.model.response.SuccessResponse;
import com.oplus.pay.opensdk.utils.Resource;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.ResponseBody;

/* compiled from: CheckPreOrder.java */
/* loaded from: classes11.dex */
public final class a implements b6a {
    public static /* synthetic */ void b(a aVar, Call call) {
        aVar.getClass();
        try {
            ResponseBody body = call.execute().body();
            Objects.requireNonNull(body);
            String string = body.string();
            dve.a("responseStr：" + string);
            if (!TextUtils.isEmpty(string)) {
                PreOrderResponse preOrderResponse = (PreOrderResponse) ((SuccessResponse) new Gson().fromJson(string, new TypeToken<SuccessResponse<PreOrderResponse>>() { // from class: com.oplus.pay.opensdk.chain.CheckPreOrder$2
                }.getType())).data;
                throw null;
            }
            new Exception("Response is empty");
            throw null;
        } catch (IOException unused) {
            throw null;
        }
    }

    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        QueryPreOrderRequest queryPreOrderRequest = new QueryPreOrderRequest();
        queryPreOrderRequest.prePayToken = preOrderParameters.prePayToken;
        String str = ank.a(queryPreOrderRequest) + "&key=jr00flze1roe1gbvn1nyz56vo7u55ahf";
        dve.b("finalSignatureString:" + str);
        queryPreOrderRequest.sign = oa5.e(str);
        new Gson().toJson(queryPreOrderRequest);
        new ttb(context).show();
        throw null;
    }
}
