package com.oplus.ocs.base.common.api;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.ldo;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

/* access modifiers changed from: package-private */
@Keep
/* loaded from: classes11.dex */
public class BaseClientHandler extends ldo {
    static volatile int sThreadNum;
    private final String TAG = "BaseClientHandler";
    private BaseApiClient mBaseClient;

    private BaseClientHandler(Looper looper, BaseApiClient baseApiClient) {
        super(looper);
        this.mBaseClient = baseApiClient;
    }

    public static synchronized BaseClientHandler newInstance(BaseApiClient baseApiClient) {
        synchronized (BaseClientHandler.class) {
            StringBuilder sb = new StringBuilder(InternalClientConstants.BASE_CLIENT_HANDLER);
            int i = sThreadNum;
            sThreadNum = i + 1;
            sb.append(i);
            HandlerThread handlerThread = new HandlerThread(sb.toString());
            handlerThread.start();
            if (handlerThread.getLooper() != null) {
                return new BaseClientHandler(handlerThread.getLooper(), baseApiClient);
            }
            return new BaseClientHandler(Looper.getMainLooper(), baseApiClient);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        CapabilityBaseLog.d("BaseClientHandler", "base client handler what " + i);
        if (i == 1) {
            this.mBaseClient.onAuthenticateSucceed((CapabilityInfo) message.obj);
        } else if (i == 2) {
            this.mBaseClient.onAuthenticateFailed(message.arg1);
        } else if (i == 3) {
            this.mBaseClient.authenticate();
        } else if (i == 5) {
            this.mBaseClient.handleQueQue();
        }
    }
}
