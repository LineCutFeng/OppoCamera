package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.ifo;
import com.oplus.aiunit.vision.ldo;
import com.oplus.aiunit.vision.nge;
import com.oplus.aiunit.vision.wfo;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.a.c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class h<O extends a.c> implements Handler.Callback {
    public static volatile h c;
    public static final Map<a.f, nge> d = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Context f15980a;
    public final ldo b;

    /* loaded from: classes11.dex */
    public class a implements ifo {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseOplusApi f15981a;

        public a(BaseOplusApi baseOplusApi) {
            this.f15981a = baseOplusApi;
        }
    }

    /* loaded from: classes11.dex */
    public class b implements wfo {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseOplusApi f15982a;

        public b(BaseOplusApi baseOplusApi) {
            this.f15982a = baseOplusApi;
        }
    }

    public h(Context context, Looper looper) {
        if (context.getApplicationContext() != null) {
            this.f15980a = context.getApplicationContext();
        } else {
            this.f15980a = context;
        }
        this.b = new ldo(looper, this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.ocs.base.common.api.BaseOplusApi r6, com.oplus.aiunit.vision.jc3 r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x005f
            if (r7 == 0) goto L_0x0057
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            com.oplus.ocs.base.common.api.a r1 = r6.getApi()
            com.oplus.ocs.base.common.api.a$f r1 = r1.a()
            boolean r1 = r0.containsKey(r1)
            if (r1 != 0) goto L_0x0056
            com.oplus.ocs.base.common.api.i r1 = new com.oplus.ocs.base.common.api.i
            com.oplus.ocs.base.common.api.a r2 = r6.getApi()
            com.oplus.ocs.base.common.api.a$c r3 = r6.getApiOptions()
            android.content.Context r4 = r5.f15980a
            r1.<init>(r4, r2, r3, r7)
            com.oplus.ocs.base.common.api.h$a r7 = new com.oplus.ocs.base.common.api.h$a
            r7.<init>(r6)
            com.oplus.ocs.base.common.api.a$e r2 = r1.b
            if (r2 == 0) goto L_0x002f
            r2.setOnClearListener(r7)
        L_0x002f:
            com.oplus.ocs.base.common.api.h$b r7 = new com.oplus.ocs.base.common.api.h$b
            r7.<init>(r6)
            if (r2 == 0) goto L_0x0039
            r2.setOnCapabilityAuthListener(r7)
        L_0x0039:
            com.oplus.ocs.base.common.api.a r7 = r6.getApi()
            com.oplus.ocs.base.common.api.a$f r7 = r7.a()
            r0.put(r7, r1)
            com.oplus.ocs.base.common.api.a r6 = r6.getApi()
            com.oplus.aiunit.vision.ldo r5 = r5.b
            android.os.Message r7 = r5.obtainMessage()
            r0 = 0
            r7.what = r0
            r7.obj = r6
            r5.sendMessage(r7)
        L_0x0056:
            return
        L_0x0057:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "clientsettings not be null"
            r5.<init>(r6)
            throw r5
        L_0x005f:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "oplusApi not be null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.h.a(com.oplus.ocs.base.common.api.BaseOplusApi, com.oplus.aiunit.vision.jc3):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.ConcurrentHashMap, java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // android.os.Handler.Callback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r3) {
        /*
            r2 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "handle message "
            r2.<init>(r0)
            int r0 = r3.what
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "OplusApiManager"
            com.oplus.ocs.base.utils.CapabilityBaseLog.d(r0, r2)
            int r2 = r3.what
            java.util.Map<com.oplus.ocs.base.common.api.a$f, com.oplus.aiunit.vision.nge> r0 = com.oplus.ocs.base.common.api.h.d
            if (r2 == 0) goto L_0x003f
            r1 = 1
            if (r2 == r1) goto L_0x001f
            goto L_0x0057
        L_0x001f:
            java.lang.Object r2 = r3.obj
            com.oplus.ocs.base.common.api.a r2 = (com.oplus.ocs.base.common.api.a) r2
            if (r2 == 0) goto L_0x0057
            r2.a()
            com.oplus.ocs.base.common.api.a$f r3 = r2.a()
            java.lang.Object r3 = r0.get(r3)
            com.oplus.aiunit.vision.nge r3 = (com.oplus.aiunit.vision.nge) r3
            if (r3 == 0) goto L_0x0057
            r3.disconnect()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            r0.remove(r2)
            goto L_0x0057
        L_0x003f:
            java.lang.Object r2 = r3.obj
            com.oplus.ocs.base.common.api.a r2 = (com.oplus.ocs.base.common.api.a) r2
            if (r2 == 0) goto L_0x0057
            r2.a()
            com.oplus.ocs.base.common.api.a$f r2 = r2.a()
            java.lang.Object r2 = r0.get(r2)
            com.oplus.aiunit.vision.nge r2 = (com.oplus.aiunit.vision.nge) r2
            if (r2 == 0) goto L_0x0057
            r2.connect()
        L_0x0057:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.base.common.api.h.handleMessage(android.os.Message):boolean");
    }
}
