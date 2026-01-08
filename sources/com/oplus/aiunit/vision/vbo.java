package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.mode.MessageStat;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class vbo extends wco {
    @Override // com.oplus.aiunit.vision.hdo
    public final BaseMode a(Context context, int i, Intent intent) {
        MessageStat messageStat;
        int i2;
        DataMessage dataMessage = null;
        if (4103 != i && 4098 != i && 4108 != i) {
            return null;
        }
        try {
            DataMessage dataMessage2 = new DataMessage();
            dataMessage2.setMessageID(x16.e(intent.getStringExtra("messageID")));
            dataMessage2.setTaskID(x16.e(intent.getStringExtra("taskID")));
            dataMessage2.setGlobalId(x16.e(intent.getStringExtra("globalID")));
            dataMessage2.setAppPackage(x16.e(intent.getStringExtra("appPackage")));
            dataMessage2.setTitle(x16.e(intent.getStringExtra("title")));
            dataMessage2.setContent(x16.e(intent.getStringExtra("content")));
            dataMessage2.setDescription(x16.e(intent.getStringExtra("description")));
            String e = x16.e(intent.getStringExtra("notifyID"));
            int i3 = 0;
            if (TextUtils.isEmpty(e)) {
                i2 = 0;
            } else {
                i2 = Integer.parseInt(e);
            }
            dataMessage2.setNotifyID(i2);
            dataMessage2.setMiniProgramPkg(x16.e(intent.getStringExtra("miniProgramPkg")));
            dataMessage2.setMessageType(i);
            dataMessage2.setEventId(x16.e(intent.getStringExtra("eventId")));
            dataMessage2.setStatisticsExtra(x16.e(intent.getStringExtra("statistics_extra")));
            String e2 = x16.e(intent.getStringExtra("data_extra"));
            dataMessage2.setDataExtra(e2);
            String str = "";
            if (!TextUtils.isEmpty(e2)) {
                try {
                    str = new JSONObject(e2).optString("msg_command");
                } catch (JSONException e3) {
                    x7i.a(e3.getMessage());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                i3 = Integer.parseInt(str);
            }
            dataMessage2.setMsgCommand(i3);
            dataMessage2.setBalanceTime(x16.e(intent.getStringExtra("balanceTime")));
            dataMessage2.setStartDate(x16.e(intent.getStringExtra("startDate")));
            dataMessage2.setEndDate(x16.e(intent.getStringExtra("endDate")));
            dataMessage2.setTimeRanges(x16.e(intent.getStringExtra("timeRanges")));
            dataMessage2.setRule(x16.e(intent.getStringExtra("rule")));
            dataMessage2.setForcedDelivery(x16.e(intent.getStringExtra("forcedDelivery")));
            dataMessage2.setDistinctContent(x16.e(intent.getStringExtra("distinctBycontent")));
            dataMessage2.setAppId(x16.e(intent.getStringExtra("appID")));
            dataMessage = dataMessage2;
        } catch (Exception e4) {
            x7i.a("OnHandleIntent--" + e4.getMessage());
        }
        ArrayList arrayList = new ArrayList();
        String packageName = context.getPackageName();
        if (dataMessage == null) {
            messageStat = new MessageStat(packageName, "push_transmit");
        } else {
            messageStat = new MessageStat(dataMessage.getMessageType(), packageName, dataMessage.getGlobalId(), dataMessage.getTaskID(), "push_transmit", null, dataMessage.getStatisticsExtra(), dataMessage.getDataExtra());
        }
        arrayList.add(messageStat);
        j7l.b(context, arrayList);
        return dataMessage;
    }
}
