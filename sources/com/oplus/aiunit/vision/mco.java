package com.oplus.aiunit.vision;

import com.heytap.msp.push.mode.BaseMode;

/* loaded from: classes6.dex */
public final class mco extends BaseMode {

    /* renamed from: a  reason: collision with root package name */
    public int f7125a;
    public String b;
    public int c = -2;
    public String d;

    @Override // com.heytap.msp.push.mode.BaseMode
    public final int getType() {
        return 4105;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallBackResult{, mRegisterID='null', mSdkVersion='null', mCommand=");
        sb.append(this.f7125a);
        sb.append("', mContent='");
        sb.append(this.b);
        sb.append("', mAppPackage=");
        sb.append(this.d);
        sb.append("', mResponseCode=");
        return kj1.a(sb, this.c, '}');
    }
}
