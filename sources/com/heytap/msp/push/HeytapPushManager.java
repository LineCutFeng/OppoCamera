package com.heytap.msp.push;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.IGetAppNotificationCallBackService;
import com.heytap.msp.push.callback.ISetAppNotificationCallBackService;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.mode.MessageStat;
import com.heytap.msp.push.statis.StatisticUtils;
import com.oplus.aiunit.vision.beo;
import com.oplus.aiunit.vision.i9i;
import com.oplus.aiunit.vision.j7l;
import com.oplus.aiunit.vision.j9i;
import com.oplus.aiunit.vision.lao;
import com.oplus.aiunit.vision.nbo;
import com.oplus.aiunit.vision.r9n;
import com.oplus.aiunit.vision.x7i;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class HeytapPushManager {
    public static void clearNotificationType() {
        clearNotificationType(null);
    }

    public static void clearNotifications() {
        clearNotifications(null);
    }

    public static void disableAppNotificationSwitch(ISetAppNotificationCallBackService iSetAppNotificationCallBackService) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.h = iSetAppNotificationCallBackService;
            j9i.k(MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_CLOSE, null);
        } else if (j9i.g != null) {
            j9i.h.onSetAppNotificationSwitch(-2);
        }
    }

    public static void enableAppNotificationSwitch(ISetAppNotificationCallBackService iSetAppNotificationCallBackService) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.h = iSetAppNotificationCallBackService;
            j9i.k(MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_OPEN, null);
            return;
        }
        ISetAppNotificationCallBackService iSetAppNotificationCallBackService2 = j9i.h;
        if (iSetAppNotificationCallBackService2 != null) {
            iSetAppNotificationCallBackService2.onSetAppNotificationSwitch(-2);
        }
    }

    public static void getAppNotificationSwitch(IGetAppNotificationCallBackService iGetAppNotificationCallBackService) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.i = iGetAppNotificationCallBackService;
            j9i.k(MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_GET, null);
            return;
        }
        IGetAppNotificationCallBackService iGetAppNotificationCallBackService2 = j9i.i;
        if (iGetAppNotificationCallBackService2 != null) {
            iGetAppNotificationCallBackService2.onGetAppNotificationSwitch(-2, 0);
        }
    }

    public static String getMcsPackageName(Context context) {
        j9i.a.f5815a.getClass();
        return j9i.f(context);
    }

    public static void getNotificationStatus() {
        getNotificationStatus(null);
    }

    public static ICallBackResultService getPushCallback() {
        return j9i.a.f5815a.g;
    }

    public static void getPushStatus() {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_GET_PUSH_STATUS, null);
            return;
        }
        ICallBackResultService iCallBackResultService = j9i.g;
        if (iCallBackResultService != null) {
            iCallBackResultService.onGetPushStatus(-2, 0);
        }
    }

    public static int getPushVersionCode() {
        j9i j9i = j9i.a.f5815a;
        if (!j9i.c()) {
            return 0;
        }
        Context context = j9i.f5814a;
        return r9n.b(context, j9i.f(context));
    }

    public static String getPushVersionName() {
        j9i j9i = j9i.a.f5815a;
        if (!j9i.c()) {
            return "";
        }
        Context context = j9i.f5814a;
        return r9n.c(context, j9i.f(context));
    }

    public static String getReceiveSdkAction(Context context) {
        j9i.a.f5815a.getClass();
        return j9i.h(context);
    }

    public static void getRegister() {
        getRegister(null);
    }

    public static String getRegisterID() {
        return j9i.a.f5815a.f;
    }

    public static int getSDKVersionCode() {
        return 3000;
    }

    public static String getSDKVersionName() {
        return "3.0.0";
    }

    public static void init(Context context, boolean z) {
        j9i j9i = j9i.a.f5815a;
        if (context != null) {
            j9i.i(context);
            beo.f2335a.execute(new lao(new nbo(), j9i.f5814a));
            x7i.c = z;
            x7i.f12003a = z;
            x7i.b = z;
            return;
        }
        j9i.getClass();
        throw new IllegalArgumentException("context can't be null");
    }

    public static boolean isSupportPush(Context context) {
        return j9i.a.f5815a.j(context);
    }

    public static void openNotificationSettings() {
        openNotificationSettings(null);
    }

    public static void pausePush() {
        pausePush(null);
    }

    public static void register(Context context, String str, String str2, ICallBackResultService iCallBackResultService) {
        register(context, str, str2, null, iCallBackResultService);
    }

    public static void requestNotificationPermission() {
        j9i j9i = j9i.a.f5815a;
        if (!j9i.c()) {
            x7i.c("please call the register first!");
        } else if (j9i.b(MessageConstant$CommandId.COMMAND_NOTIFICATION_ALLOWANCE)) {
            ICallBackResultService iCallBackResultService = j9i.g;
            if (iCallBackResultService != null) {
                iCallBackResultService.onError(j9i.d(MessageConstant$CommandId.COMMAND_NOTIFICATION_ALLOWANCE), "api_call_too_frequently");
            }
        } else {
            Intent e = j9i.e(null, MessageConstant$CommandId.COMMAND_NOTIFICATION_ALLOWANCE, "");
            j9i.f5814a.bindService(e, new i9i(j9i, e), 1);
        }
    }

    public static void resumePush() {
        resumePush(null);
    }

    public static void setAppKeySecret(String str, String str2) {
        j9i j9i = j9i.a.f5815a;
        j9i.d = str;
        j9i.e = str2;
    }

    public static void setNotificationType(int i) {
        setNotificationType(i, null);
    }

    public static void setPushCallback(ICallBackResultService iCallBackResultService) {
        j9i.a.f5815a.g = iCallBackResultService;
    }

    public static void setPushTime(List<Integer> list, int i, int i2, int i3, int i4) {
        setPushTime(list, i, i2, i3, i4, null);
    }

    public static void setRegisterID(String str) {
        j9i.a.f5815a.f = str;
    }

    public static void statisticEvent(Context context, String str, DataMessage dataMessage) {
        StatisticUtils.statisticEvent(context, str, dataMessage);
    }

    @Deprecated
    public static void statisticMessage(Context context, MessageStat messageStat) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(messageStat);
        j7l.b(context, linkedList);
    }

    public static void unRegister() {
        unRegister(null);
    }

    public static void clearNotificationType(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE, jSONObject);
        } else {
            x7i.c("please call the register first!");
        }
    }

    public static void clearNotifications(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.k(MessageConstant$CommandId.COMMAND_CLEAR_PKG_NOTIFICATION, jSONObject);
        } else {
            x7i.c("please call the register first!");
        }
    }

    public static void getNotificationStatus(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_GET_NOTIFICATION_STATUS, jSONObject);
            return;
        }
        ICallBackResultService iCallBackResultService = j9i.g;
        if (iCallBackResultService != null) {
            iCallBackResultService.onGetNotificationStatus(-2, 0);
        }
    }

    public static void getRegister(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.k(12289, jSONObject);
            return;
        }
        ICallBackResultService iCallBackResultService = j9i.g;
        if (iCallBackResultService != null) {
            iCallBackResultService.onRegister(-2, null);
        }
    }

    public static void openNotificationSettings(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_SET_NOTIFICATION_SETTINGS, jSONObject);
        } else {
            x7i.c("please call the register first!");
        }
    }

    public static void pausePush(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_PAUSE_PUSH, jSONObject);
        } else {
            x7i.c("please call the register first!");
        }
    }

    public static void register(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        int i;
        String str3;
        j9i j9i = j9i.a.f5815a;
        if (context == null) {
            j9i.getClass();
            if (iCallBackResultService == null) {
                return;
            }
        } else {
            if (j9i.f5814a == null) {
                j9i.f5814a = context.getApplicationContext();
            }
            if (j9i.j(j9i.f5814a)) {
                j9i.d = str;
                j9i.e = str2;
                j9i.g = iCallBackResultService;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    try {
                        i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                    } catch (Exception e) {
                        x7i.a("getVersionCode--Exception:" + e.getMessage());
                        i = 0;
                    }
                    jSONObject.putOpt("appVersionCode", Integer.valueOf(i));
                    try {
                        str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                    } catch (Exception e2) {
                        x7i.a("getVersionName--Exception:" + e2.getMessage());
                        str3 = "0";
                    }
                    jSONObject.putOpt("appVersionName", str3);
                } catch (JSONException e3) {
                    x7i.d("register-Exception:" + e3.getMessage());
                }
                j9i.k(12289, jSONObject);
                return;
            } else if (iCallBackResultService == null) {
                return;
            }
        }
        iCallBackResultService.onRegister(-2, null);
    }

    public static void resumePush(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.k(MessageConstant$CommandId.COMMAND_RESUME_PUSH, jSONObject);
        } else {
            x7i.c("please call the register first!");
        }
    }

    public static void setNotificationType(int i, JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.a()) {
            j9i.l(jSONObject, MessageConstant$CommandId.COMMAND_SET_NOTIFICATION_TYPE, i + "");
            return;
        }
        x7i.c("please call the register first!");
    }

    public static void setPushTime(List<Integer> list, int i, int i2, int i3, int i4, JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (!j9i.a()) {
            ICallBackResultService iCallBackResultService = j9i.g;
            if (iCallBackResultService != null) {
                iCallBackResultService.onSetPushTime(-2, "please call the register first!");
            }
        } else if (list == null || list.size() <= 0 || i < 0 || i2 < 0 || i3 < i || i3 > 23 || i4 < i2 || i4 > 59) {
            throw new IllegalArgumentException("params are not all right,please check params");
        } else {
            try {
                JSONObject jSONObject2 = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (Integer num : list) {
                    sb.append(num);
                    sb.append(BuildHeader.CONNECT_CHAR);
                }
                jSONObject2.put("weekDays", sb.toString());
                jSONObject2.put("startHour", i);
                jSONObject2.put("startMin", i2);
                jSONObject2.put("endHour", i3);
                jSONObject2.put("endMin", i4);
                j9i.l(jSONObject, MessageConstant$CommandId.COMMAND_SET_PUSH_TIME, jSONObject2.toString());
            } catch (JSONException e) {
                x7i.c(e.getLocalizedMessage());
            }
        }
    }

    @Deprecated
    public static void statisticMessage(Context context, List<MessageStat> list) {
        j7l.b(context, list);
    }

    public static void unRegister(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        j9i j9i = j9i.a.f5815a;
        j9i.d = str;
        j9i.e = str2;
        j9i.f5814a = context.getApplicationContext();
        j9i.g = iCallBackResultService;
        if (j9i.c()) {
            j9i.k(MessageConstant$CommandId.COMMAND_UNREGISTER, jSONObject);
            return;
        }
        ICallBackResultService iCallBackResultService2 = j9i.g;
        if (iCallBackResultService2 != null) {
            iCallBackResultService2.onUnRegister(-2);
        }
    }

    public static void unRegister(JSONObject jSONObject) {
        j9i j9i = j9i.a.f5815a;
        if (j9i.c()) {
            j9i.k(MessageConstant$CommandId.COMMAND_UNREGISTER, jSONObject);
            return;
        }
        ICallBackResultService iCallBackResultService = j9i.g;
        if (iCallBackResultService != null) {
            iCallBackResultService.onUnRegister(-2);
        }
    }
}
