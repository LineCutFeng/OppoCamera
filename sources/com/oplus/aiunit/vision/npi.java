package com.oplus.aiunit.vision;

/* compiled from: RemoteDeviceInfo.java */
/* loaded from: classes7.dex */
public final class npi {

    /* renamed from: a  reason: collision with root package name */
    public String f7703a = null;
    public String b = null;
    public String c = null;
    public String d = null;
    public String e = null;
    public String f = null;
    public String g = null;
    public boolean h = false;
    public boolean i = false;

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteDeviceInfo {mManufacturer='");
        sb.append(this.f7703a);
        sb.append("', mModel='");
        sb.append(this.b);
        sb.append("', mHwVersion='");
        sb.append(this.c);
        sb.append("', mSwVersion='");
        sb.append(this.d);
        sb.append("', mUuid='");
        sb.append(this.e);
        sb.append("', mLocalAddress='");
        sb.append(this.f);
        sb.append("', mDeviceName='");
        sb.append(this.g);
        sb.append("', mSupportProprietary='");
        sb.append(this.h);
        sb.append("', mCanInstallCustomizedVer='");
        return c21.b(sb, this.i, "'}");
    }
}
