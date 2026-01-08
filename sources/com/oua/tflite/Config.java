package com.oua.tflite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oua.util.StringUtil;

/* loaded from: classes4.dex */
public class Config {
    public Device device;
    public int maxBatchSize;
    public String modelPath;
    public int threadNum;

    /* loaded from: classes4.dex */
    public enum Device {
        CPU,
        NNAPI,
        GPU,
        NNPilot_NNAPI
    }

    public Config() {
        this.modelPath = "";
        this.device = Device.CPU;
        this.threadNum = 4;
        this.maxBatchSize = 1;
    }

    public Config clone() {
        return new Config(this);
    }

    public boolean equals(@Nullable Object obj) {
        Config config;
        if (!(obj instanceof Config) || (config = (Config) obj) == null) {
            return false;
        }
        if (config == this || (this.modelPath.equals(config.modelPath) && this.device.equals(config.device) && this.threadNum == config.threadNum)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @NonNull
    public String toString() {
        return StringUtil.toString(this);
    }

    public Config(Config config) {
        this.modelPath = "";
        this.device = Device.CPU;
        this.threadNum = 4;
        this.maxBatchSize = 1;
        this.modelPath = config.modelPath;
        this.device = config.device;
        this.threadNum = config.threadNum;
        this.maxBatchSize = config.maxBatchSize;
    }

    public Config(String str) {
        this.modelPath = "";
        this.device = Device.CPU;
        this.threadNum = 4;
        this.maxBatchSize = 1;
        this.modelPath = str;
    }

    public Config(String str, Device device, int i) {
        this.modelPath = "";
        Device device2 = Device.CPU;
        this.maxBatchSize = 1;
        this.modelPath = str;
        this.device = device;
        this.threadNum = i;
    }

    public Config(String str, Device device, int i, int i2) {
        this.modelPath = "";
        Device device2 = Device.CPU;
        this.modelPath = str;
        this.device = device;
        this.threadNum = i;
        this.maxBatchSize = i2;
    }
}
