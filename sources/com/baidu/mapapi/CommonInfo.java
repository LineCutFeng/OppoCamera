package com.baidu.mapapi;

/* loaded from: classes.dex */
public class CommonInfo {

    /* renamed from: a  reason: collision with root package name */
    private String f562a;
    private String b;
    private String c;
    private String d;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f563a = "";
        private String b = "";
        private String c = "";
        private String d = "";

        public Builder androidId(String str) {
            this.b = str;
            return this;
        }

        public CommonInfo build() {
            return new CommonInfo(this.b, this.f563a, this.c, this.d);
        }

        public Builder channel(String str) {
            this.c = str;
            return this;
        }

        public Builder oaid(String str) {
            this.f563a = str;
            return this;
        }

        public Builder shareDeviceId(String str) {
            this.d = str;
            return this;
        }
    }

    public String getAndroidID() {
        return this.b;
    }

    public String getChannel() {
        return this.c;
    }

    public String getOAID() {
        return this.f562a;
    }

    public String getShareDeviceId() {
        return this.d;
    }

    public void updateShareDeviceId(String str) {
        this.d = str;
    }

    private CommonInfo(String str, String str2, String str3, String str4) {
        this.b = str;
        this.f562a = str2;
        this.c = str3;
        this.d = str4;
    }
}
