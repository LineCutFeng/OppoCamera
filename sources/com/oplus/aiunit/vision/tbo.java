package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.oplus.aiunit.vision.j9i;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class tbo {

    /* loaded from: classes6.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f10282a;
        public final /* synthetic */ Intent b;
        public final /* synthetic */ IDataMessageCallBackService c;

        public a(Context context, Intent intent, IDataMessageCallBackService iDataMessageCallBackService) {
            this.f10282a = context;
            this.b = intent;
            this.c = iDataMessageCallBackService;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            ArrayList<BaseMode> arrayList;
            BaseMode a2;
            Context context = this.f10282a;
            Intent intent = this.b;
            if (intent == null) {
                arrayList = null;
            } else {
                try {
                    i = Integer.parseInt(x16.e(intent.getStringExtra("type")));
                } catch (Exception e) {
                    x7i.d("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
                    i = 4096;
                }
                x7i.a("MessageParser--getMessageByIntent--type:" + i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = j9i.a.f5815a.c.iterator();
                while (it.hasNext()) {
                    hdo hdo = (hdo) it.next();
                    if (!(hdo == null || (a2 = hdo.a(context, i, intent)) == null)) {
                        arrayList2.add(a2);
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList != null) {
                for (BaseMode baseMode : arrayList) {
                    if (baseMode != null) {
                        Iterator it2 = j9i.a.f5815a.b.iterator();
                        while (it2.hasNext()) {
                            xco xco = (xco) it2.next();
                            if (xco != null) {
                                xco.a(context, baseMode, this.c);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void a(Context context, Intent intent, IDataMessageCallBackService iDataMessageCallBackService) {
        String str;
        if (context == null) {
            str = "context is null , please check param of parseIntent()";
        } else if (intent == null) {
            str = "intent is null , please check param of parseIntent()";
        } else if (iDataMessageCallBackService == null) {
            str = "callback is null , please check param of parseIntent()";
        } else if (!j9i.a.f5815a.j(context)) {
            str = "push is null ,please check system has push";
        } else {
            beo.f2335a.execute(new a(context, intent, iDataMessageCallBackService));
            return;
        }
        x7i.d(str);
    }
}
