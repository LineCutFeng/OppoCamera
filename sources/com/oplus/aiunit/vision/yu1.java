package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: BaseResourceBean.java */
/* loaded from: classes11.dex */
public class yu1 implements q4a {
    @Override // com.oplus.aiunit.vision.q4a
    public final String extApp() {
        StringBuilder sb = new StringBuilder("/");
        Context context = m21.f7015a;
        int i = l01.f6563a;
        sb.append(l01.a(context, context.getPackageName()));
        sb.append("/");
        sb.append(m21.f7015a.getPackageName());
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.q4a
    public final String fromPkg(Context context) {
        return context.getPackageName();
    }

    @Override // com.oplus.aiunit.vision.q4a
    public final int fromPkgVersion(Context context, String str) {
        return l01.a(context, str);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public final String instantVerson() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public final String pushId() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public final String userDeviceID() {
        return null;
    }
}
