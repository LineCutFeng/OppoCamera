package com.platform.usercenter.common.net.newnet;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.as;
import com.oplus.aiunit.vision.c2a;
import com.oplus.aiunit.vision.kr;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.rr;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.xv2;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.platform.usercenter.ac.env.AccountUrlManager;
import com.platform.usercenter.common.net.newnet.constant.AcIdSdkNetConstant;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;
import com.platform.usercenter.common.net.newnet.interceptor.AcIdSdkPreHeaderInterceptor;
import com.platform.usercenter.common.util.AcDeviceUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import javax.net.ssl.SSLHandshakeException;

@Keep
/* loaded from: classes4.dex */
public class AcIdSdkNetManager {
    private static final String TAG = "AcIdSdkNetManager.";
    private static volatile AcIdSdkNetManager mInstance;

    /* loaded from: classes4.dex */
    public class a implements c2a {
        public a(AcIdSdkNetManager acIdSdkNetManager) {
        }

        public void d(String str, String str2) {
            AcLogUtil.d(AcIdSdkNetManager.TAG + str, str2);
        }

        @Override // com.oplus.aiunit.vision.c2a
        public void e(String str, String str2) {
            AcLogUtil.e(AcIdSdkNetManager.TAG + str, str2);
        }

        @Override // com.oplus.aiunit.vision.c2a
        public void i(String str, String str2) {
            AcLogUtil.i(AcIdSdkNetManager.TAG + str, str2);
        }

        public void w(String str, String str2) {
            AcLogUtil.w(AcIdSdkNetManager.TAG + str, str2);
        }
    }

    private AcIdSdkNetManager() {
    }

    public static AcIdSdkNetManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (AcIdSdkNetManager.class) {
                if (mInstance == null) {
                    mInstance = new AcIdSdkNetManager();
                    mInstance.init(context);
                }
            }
        }
        return mInstance;
    }

    private String getMessageByCode(int i) {
        switch (i) {
            case -417006:
                return "Device network is not available";
            case -417005:
                return IndexProtocol.ERROR_MSG_UNKNOWN;
            case -417004:
                return "Network response error";
            case -417003:
                return "Network request failed";
            case -417002:
                return "SSL certificate error";
            case -417001:
                return "Connection failed. Check your network settings or try again later.";
            default:
                return "unKnown";
        }
    }

    @NonNull
    private static <T, E> String getNetMessage(nyi<AcIdSdkNetResponse<T, E>> nyi) {
        String c = nyi.c();
        StringBuilder sb = new StringBuilder();
        sb.append(nyi.a());
        if (c == null) {
            c = "";
        }
        sb.append(c);
        return sb.toString();
    }

    private <T, E> AcIdSdkNetResponse<T, E> handleRetrofitError(Throwable th) {
        int i;
        String str;
        if (!(th instanceof IOException)) {
            i = -417005;
        } else if ((th instanceof SSLHandshakeException) && !TextUtils.isEmpty(th.getMessage()) && (th.getMessage().contains("CertificateExpiredException") || th.getMessage().contains("CertificateNotYetValidException"))) {
            i = -417002;
        } else if (th instanceof UnknownHostException) {
            i = -417006;
        } else {
            i = -417001;
        }
        if (th.getMessage() != null) {
            str = th.getMessage();
        } else {
            str = "";
        }
        String str2 = TAG;
        StringBuilder b = s13.b("RetrofitCall onFailure code=", i, " msg=", str, ", t = ");
        b.append(th);
        AcLogUtil.e(str2, b.toString());
        return AcIdSdkNetResponse.createError(i, getMessageByCode(i), str);
    }

    private void init(Context context) {
        AcLogUtil.d(TAG, "init AcIdSdkNetManager");
        rr rrVar = new rr();
        rrVar.f9585a = AcIdSdkNetConstant.a.f16311a;
        rrVar.b = AcIdSdkNetConstant.a.b;
        rrVar.c = AccountUrlManager.getServerUrl(AcDeviceUtil.isOverseaOp(context));
        rrVar.d = 20;
        rrVar.f = 20;
        rrVar.e = 20;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AcIdSdkPreHeaderInterceptor(context));
        boolean z = UCRuntimeEnvironment.sIsExp;
        s58.f9765a = new a(this);
        as asVar = as.a.f2051a;
        asVar.f2050a = context;
        asVar.b = rrVar;
        asVar.c = arrayList;
        kr.b = z;
        kr.c = rrVar.f9585a;
        kr.d = rrVar.b;
    }

    private static <T, E> boolean isResponseSuccessful(nyi<AcIdSdkNetResponse<T, E>> nyi) {
        if (nyi == null || nyi.a() != 200) {
            return false;
        }
        return true;
    }

    public <T> T getAcNetRequestService(Class<T> cls) {
        as asVar = as.a.f2051a;
        u4j u4j = asVar.d;
        if (u4j == null) {
            synchronized (asVar) {
                if (u4j == null) {
                    u4j = asVar.a();
                    asVar.d = u4j;
                }
            }
        }
        return (T) u4j.b(cls);
    }

    public <T, E> AcIdSdkNetResponse<T, E> retrofitCallSync(xv2<AcIdSdkNetResponse<T, E>> xv2) {
        Object obj;
        try {
            nyi<AcIdSdkNetResponse<T, E>> execute = xv2.execute();
            if (!isResponseSuccessful(execute)) {
                return AcIdSdkNetResponse.createError(-417003, getMessageByCode(-417003), getNetMessage(execute));
            }
            AcIdSdkNetResponse<T, E> acIdSdkNetResponse = execute.b;
            String str = TAG;
            StringBuilder sb = new StringBuilder("RetrofitCall onResponse httpCode: code=");
            sb.append(execute.a());
            sb.append(", bizCode: ");
            if (acIdSdkNetResponse == null) {
                obj = "null";
            } else {
                obj = Integer.valueOf(acIdSdkNetResponse.getCode());
            }
            sb.append(obj);
            AcLogUtil.i(str, sb.toString());
            if (acIdSdkNetResponse == null) {
                return AcIdSdkNetResponse.createError(-417004, getMessageByCode(-417004), getNetMessage(execute));
            }
            return acIdSdkNetResponse;
        } catch (Throwable th) {
            return handleRetrofitError(th);
        }
    }
}
