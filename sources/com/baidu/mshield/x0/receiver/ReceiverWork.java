package com.baidu.mshield.x0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x0.d.h.b;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.util.List;

/* loaded from: classes.dex */
public class ReceiverWork extends BroadcastReceiver {

    /* loaded from: classes.dex */
    public class a extends b {
        public final /* synthetic */ Context b;
        public final /* synthetic */ Intent c;

        public a(ReceiverWork receiverWork, Context context, Intent intent) {
            this.b = context;
            this.c = intent;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            ReceiverWork.b(this.b, this.c);
            ReceiverWork.a(this.b, this.c);
        }
    }

    public static void a(Context context, Intent intent) {
        try {
            if (!EngineImpl.isUnload && intent != null && "com.baidu.mshield.x0.alarm.action".equals(intent.getAction())) {
                com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
                long b = ((long) com.baidu.mshield.x0.d.b.b(context)) * 60000;
                aVar.e(System.currentTimeMillis() + b);
                com.baidu.mshield.x0.d.b.a(context, b);
                List<com.baidu.mshield.x0.d.a> a2 = com.baidu.mshield.x0.f.a.a(context).a();
                long currentTimeMillis = System.currentTimeMillis() + 300000;
                for (com.baidu.mshield.x0.d.a aVar2 : a2) {
                    com.baidu.mshield.b.c.a.b("rec t:" + d.a(aVar2.c, TimeUtil.FULL_FORMAT) + " ac:" + aVar2.f992a);
                    if (currentTimeMillis >= aVar2.c) {
                        com.baidu.mshield.x0.k.a.a(context, aVar2.f992a);
                    }
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void b(Context context, Intent intent) {
        if (!EngineImpl.isUnload) {
            com.baidu.mshield.x0.k.a.a(context, intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.baidu.mshield.x0.d.h.d.b().a(new a(this, context, intent));
    }
}
