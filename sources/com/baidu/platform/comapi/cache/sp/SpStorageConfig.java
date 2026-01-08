package com.baidu.platform.comapi.cache.sp;

/* loaded from: classes.dex */
public class SpStorageConfig {

    /* renamed from: a  reason: collision with root package name */
    private String f1064a;
    private boolean b;

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f1065a;
        private boolean b;

        public Builder() {
            this(null);
        }

        public SpStorageConfig build() {
            return new SpStorageConfig(this.f1065a, this.b);
        }

        public Builder setCacheModel(boolean z) {
            this.b = z;
            return this;
        }

        public Builder setStorageName(String str) {
            this.f1065a = str;
            return this;
        }

        public Builder(SpStorageConfig spStorageConfig) {
            if (spStorageConfig != null) {
                this.f1065a = spStorageConfig.f1064a;
                this.b = spStorageConfig.b;
            }
        }
    }

    public String getStorageName() {
        return this.f1064a;
    }

    public boolean isCacheModel() {
        return this.b;
    }

    private SpStorageConfig() {
    }

    private SpStorageConfig(String str, boolean z) {
        this.f1064a = str;
        this.b = z;
    }
}
