package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.callback.IGetAppNotificationCallBackService;
import com.heytap.msp.push.callback.ISetAppNotificationCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.oplus.aiunit.vision.j9i;

/* loaded from: classes6.dex */
public final class kao implements xco {

    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mco f6251a;

        public a(mco mco) {
            this.f6251a = mco;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            int i;
            j9i j9i = j9i.a.f5815a;
            kao.this.getClass();
            mco mco = this.f6251a;
            if (mco == null) {
                str = "message is null , please check param of parseCommandMessage(2)";
            } else if (j9i == null) {
                str = "pushService is null , please check param of parseCommandMessage(2)";
            } else {
                ICallBackResultService iCallBackResultService = j9i.g;
                if (iCallBackResultService == null) {
                    str = "pushService.getPushCallback() is null , please check param of parseCommandMessage(2)";
                } else {
                    int i2 = mco.f7125a;
                    if (i2 == 12287) {
                        iCallBackResultService.onError(mco.c, mco.b);
                        return;
                    } else if (i2 == 12298) {
                        iCallBackResultService.onSetPushTime(mco.c, mco.b);
                        return;
                    } else if (i2 == 12306) {
                        iCallBackResultService.onGetPushStatus(mco.c, r9n.e(mco.b));
                        return;
                    } else if (i2 == 12309) {
                        iCallBackResultService.onGetNotificationStatus(mco.c, r9n.e(mco.b));
                        return;
                    } else if (i2 == 12289) {
                        int i3 = mco.c;
                        if (i3 == 0) {
                            j9i.f = mco.b;
                        }
                        iCallBackResultService.onRegister(i3, mco.b);
                        return;
                    } else if (i2 != 12290) {
                        switch (i2) {
                            case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_OPEN:
                            case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_CLOSE:
                                ISetAppNotificationCallBackService iSetAppNotificationCallBackService = j9i.h;
                                if (iSetAppNotificationCallBackService != null) {
                                    iSetAppNotificationCallBackService.onSetAppNotificationSwitch(mco.c);
                                    return;
                                }
                                return;
                            case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_GET:
                                try {
                                    i = Integer.parseInt(mco.b);
                                } catch (Exception unused) {
                                    i = 0;
                                }
                                IGetAppNotificationCallBackService iGetAppNotificationCallBackService = j9i.i;
                                if (iGetAppNotificationCallBackService != null) {
                                    iGetAppNotificationCallBackService.onGetAppNotificationSwitch(mco.c, i);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    } else {
                        iCallBackResultService.onUnRegister(mco.c);
                        return;
                    }
                }
            }
            x7i.d(str);
        }
    }

    @Override // com.oplus.aiunit.vision.xco
    public final void a(Context context, BaseMode baseMode, IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode.getType() == 4105) {
            mco mco = (mco) baseMode;
            x7i.a("mcssdk-CallBackResultProcessor:" + mco.toString());
            beo.b.post(new a(mco));
        }
    }
}
