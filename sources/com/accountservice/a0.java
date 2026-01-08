package com.accountservice;

import android.content.Context;
import com.oplus.aiunit.vision.q4a;
import com.platform.usercenter.common.util.AcEnvUtil;
import java.util.Map;

/* compiled from: AcIdSdkBizHeader.java */
/* loaded from: classes.dex */
public class a0 implements q4a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f420a;

    public a0(Context context) {
        this.f420a = context;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String extApp() {
        return "/" + AcEnvUtil.getPkgVersionCode(this.f420a) + "/" + AcEnvUtil.getPkgName(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String fromPkg(Context context) {
        return AcEnvUtil.getPkgName(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public int fromPkgVersion(Context context, String str) {
        return AcEnvUtil.getPkgVersionCode(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String getAcPackage() {
        return c0.a(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public int getAcVersion() {
        return c0.b(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getApid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ Map getAppMap() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getAuid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ Map getCommonHeader() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getDuid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getGuid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getImei() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getImei1() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getMac() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getOuid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ int getPayVersion() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSerial() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSerialNum() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSerialNumberForUser() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot0Iccid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot0Imsi() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot0PhoneNum() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot1Iccid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot1Imsi() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getSlot1PhoneNum() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String getUcPackage() {
        return c0.a(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public int getUcVersion() {
        return c0.b(this.f420a);
    }

    @Override // com.oplus.aiunit.vision.q4a
    public /* bridge */ /* synthetic */ String getWifiSsid() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String instantVerson() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String pushId() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.q4a
    public String userDeviceID() {
        return null;
    }
}
