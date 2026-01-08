package com.heytap.addon.oshare;

import com.color.oshare.ColorOshareDevice;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusOshareDevice {
    private ColorOshareDevice mColorOshareDevice;
    private com.oplus.oshare.OplusOshareDevice mOplusOshareDevice;

    public OplusOshareDevice() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusOshareDevice = new com.oplus.oshare.OplusOshareDevice();
        } else {
            this.mColorOshareDevice = new ColorOshareDevice();
        }
    }

    public boolean equals(Object obj) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.equals(obj);
        }
        return this.mColorOshareDevice.equals(obj);
    }

    public ColorOshareDevice getColorOshareDevice() {
        return this.mColorOshareDevice;
    }

    public String getHeadIconUrl() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.getHeadIconUrl();
        }
        return "";
    }

    public String getName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.getName();
        }
        return this.mColorOshareDevice.getName();
    }

    public com.oplus.oshare.OplusOshareDevice getOplusOshareDevice() {
        return this.mOplusOshareDevice;
    }

    public int getProgress() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.getProgress();
        }
        return this.mColorOshareDevice.getProgress();
    }

    public OplusOshareState getState() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return new OplusOshareState(this.mOplusOshareDevice.getState());
        }
        return new OplusOshareState(this.mColorOshareDevice.getState());
    }

    public int getVender() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.getVender();
        }
        return this.mColorOshareDevice.getVender();
    }

    public void setName(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusOshareDevice.setName(str);
        } else {
            this.mColorOshareDevice.setName(str);
        }
    }

    public String toString() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusOshareDevice.toString();
        }
        return this.mColorOshareDevice.toString();
    }

    public OplusOshareDevice(ColorOshareDevice colorOshareDevice) {
        this.mColorOshareDevice = colorOshareDevice;
    }

    public OplusOshareDevice(com.oplus.oshare.OplusOshareDevice oplusOshareDevice) {
        this.mOplusOshareDevice = oplusOshareDevice;
    }
}
