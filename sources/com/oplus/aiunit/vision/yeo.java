package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.util.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class yeo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zeo f12531a;

    public yeo(zeo zeo) {
        this.f12531a = zeo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                teo take = this.f12531a.c.take();
                synchronized (zeo.d) {
                    String str = take.a() + "\n";
                    String str2 = this.f12531a.f12967a;
                    long j = take.f10318a;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
                    weo.c(str, str2, simpleDateFormat.format(new Date(j)));
                }
            } catch (InterruptedException e) {
                LogUtil.e("FbLogUpdater", "exceptionInfo：" + e);
            }
        }
    }
}
