package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.s8l;
import com.platform.usercenter.common.util.AcLogUtil;

/* compiled from: AcOpenIdHelper.java */
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile f0 f428a;
    public Context b;
    public String c;
    public boolean d;

    public f0(Context context) {
        this.b = context.getApplicationContext();
    }

    public static f0 a(Context context) {
        if (f428a == null) {
            synchronized (f0.class) {
                if (f428a == null) {
                    f428a = new f0(context);
                }
            }
        }
        return f428a;
    }

    @WorkerThread
    public synchronized String a() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        try {
            if (!this.d) {
                AcLogUtil.i("AcOpenIdHelper", "initStdId");
                try {
                    s8l.c(this.b);
                    this.d = true;
                    AcLogUtil.i("AcOpenIdHelper", "init stdid finish");
                } catch (Exception unused) {
                    AcLogUtil.e("AcOpenIdHelper", "init stdid fail!");
                }
            }
            this.c = s8l.b(4).c;
            AcLogUtil.i("AcOpenIdHelper", "getDuid finish! duid is null? " + TextUtils.isEmpty(this.c));
        } catch (Exception e) {
            AcLogUtil.e("AcOpenIdHelper", "getDuid error: " + e);
        }
        return this.c;
    }
}
