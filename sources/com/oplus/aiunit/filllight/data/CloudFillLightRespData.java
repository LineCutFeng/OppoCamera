package com.oplus.aiunit.filllight.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.s13;

/* loaded from: classes7.dex */
public final class CloudFillLightRespData {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1687a;
    public Bitmap b;
    public int c;
    public String d;
    public int e;
    public String f;

    public final Bitmap getGainmap() {
        return this.b;
    }

    public final int getMode() {
        return this.c;
    }

    public final String getReqId() {
        return this.d;
    }

    public final Bitmap getSdr() {
        return this.f1687a;
    }

    public final int getSeqId() {
        return this.e;
    }

    public final String getVersion() {
        return this.f;
    }

    public final void setGainmap(Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setMode(int i) {
        this.c = i;
    }

    public final void setReqId(String str) {
        this.d = str;
    }

    public final void setSdr(Bitmap bitmap) {
        this.f1687a = bitmap;
    }

    public final void setSeqId(int i) {
        this.e = i;
    }

    public final void setVersion(String str) {
        this.f = str;
    }

    public String toString() {
        Bitmap.Config config;
        int mode = getMode();
        String reqId = getReqId();
        Bitmap sdr = getSdr();
        Bitmap.Config config2 = null;
        if (sdr != null) {
            config = sdr.getConfig();
        } else {
            config = null;
        }
        Bitmap gainmap = getGainmap();
        if (gainmap != null) {
            config2 = gainmap.getConfig();
        }
        int seqId = getSeqId();
        String version = getVersion();
        StringBuilder b = s13.b("CloudFillLightRespData{ mode='", mode, "', reqId='", reqId, "', sdr config='");
        b.append(config);
        b.append("', gainmap config='");
        b.append(config2);
        b.append("', seqId='");
        b.append(seqId);
        b.append("', version='");
        b.append(version);
        b.append("'}");
        return b.toString();
    }
}
