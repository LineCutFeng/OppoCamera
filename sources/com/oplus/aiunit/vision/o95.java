package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import com.oplus.nearx.track.internal.common.TrackEnv;
import com.platform.usercenter.tools.device.OpenIDHelper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultApkBuildInfo.kt */
/* loaded from: classes11.dex */
public final class o95 implements j01 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7946a = "DefaultApkBuildInfo";
    public t8l b;
    public final Context c;

    public o95(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.j01
    public final t8l c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.j01
    public final t8l d() {
        String str;
        boolean z;
        t8l t8l = this.b;
        if (t8l != null) {
            return t8l;
        }
        synchronized (this) {
            if (this.b != null) {
                i0c.b(tmm.f10424a, this.f7946a, "StdIDSDK buildStdId but stdId is not null", null, 12);
            } else {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                s8l.c(this.c);
                if (s8l.d()) {
                    String f = mhc.f(4, OpenIDHelper.DUID);
                    if (s8l.a()) {
                        str = mhc.f(8, OpenIDHelper.OUID);
                    } else {
                        i0c i0c = tmm.f10424a;
                        String str2 = this.f7946a;
                        i0c.b(i0c, str2, "getOUIDStatus is [" + s8l.a() + ']', null, 12);
                        str = "";
                    }
                    this.b = new t8l(f, str);
                    if (h79.g == TrackEnv.TEST) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i0c i0c2 = tmm.f10424a;
                        String str3 = this.f7946a;
                        i0c.b(i0c2, str3, "stdId=[" + this.b + ']', null, 12);
                    }
                } else {
                    i0c i0c3 = tmm.f10424a;
                    String str4 = this.f7946a;
                    i0c.d(i0c3, str4, "StdIDSDK isSupported[" + s8l.d() + ']', null, 12);
                }
                i0c i0c4 = tmm.f10424a;
                String str5 = this.f7946a;
                i0c.b(i0c4, str5, "StdIDSDK get time=[" + (SystemClock.elapsedRealtime() - elapsedRealtime) + ']', null, 12);
            }
            Unit unit = Unit.INSTANCE;
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.j01
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.j01
    public final void b() {
    }
}
