package com.oplus.aiunit.vision;

import android.app.NotificationManager;
import android.content.Context;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.statis.StatisticUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class sbo implements xco {

    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DataMessage f9837a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ IDataMessageCallBackService c;

        public a(DataMessage dataMessage, Context context, IDataMessageCallBackService iDataMessageCallBackService) {
            this.f9837a = dataMessage;
            this.b = context;
            this.c = iDataMessageCallBackService;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DataMessage dataMessage = this.f9837a;
            int msgCommand = dataMessage.getMsgCommand();
            Context context = this.b;
            if (msgCommand == 1) {
                sbo.this.getClass();
                if (context == null) {
                    x7i.a("context is null");
                    return;
                }
                x7i.a("Receive revokeMessage  extra : " + dataMessage.getStatisticsExtra() + "notifyId :" + dataMessage.getNotifyID() + "messageId : " + dataMessage.getTaskID());
                ((NotificationManager) context.getSystemService("notification")).cancel(dataMessage.getNotifyID());
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(dataMessage);
                hashMap.put(dataMessage.getEventId(), arrayList);
                StatisticUtils.statisticEvent(context, hashMap);
                return;
            }
            this.c.processMessage(context, dataMessage);
        }
    }

    @Override // com.oplus.aiunit.vision.xco
    public final void a(Context context, BaseMode baseMode, IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode.getType() == 4103) {
            DataMessage dataMessage = (DataMessage) baseMode;
            if (iDataMessageCallBackService != null) {
                beo.b.post(new a(dataMessage, context, iDataMessageCallBackService));
            }
        }
    }
}
