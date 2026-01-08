package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.con;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class WatermarkContent {
    private con mCameraAddress;
    private String mDeviceName;
    private String mLocation;
    private double[] mLocationArray;
    private String mMake;
    private ShootingInfo mShootingInfo;
    private String mTime;

    public WatermarkContent() {
        this.mMake = "";
        this.mDeviceName = Build.MODEL;
        this.mLocation = "";
        this.mTime = "";
        this.mShootingInfo = new ShootingInfo();
        this.mLocationArray = new double[]{Double.NaN, Double.NaN};
        this.mCameraAddress = null;
    }

    @NonNull
    public WatermarkContent copy(String str, String str2, String str3, String str4, ShootingInfo shootingInfo, double[] dArr, con con) {
        return new WatermarkContent(str, str2, str3, str4, shootingInfo, dArr, con);
    }

    public con getCameraAddress() {
        return this.mCameraAddress;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getLocation() {
        return this.mLocation;
    }

    public double[] getLocationArray() {
        return this.mLocationArray;
    }

    public String getMake() {
        return this.mMake;
    }

    public ShootingInfo getShootingInfo() {
        return this.mShootingInfo;
    }

    public String getTime() {
        return this.mTime;
    }

    public boolean isShotOnOneplusDevice(Context context) {
        String str = this.mMake;
        if (str == null) {
            str = Build.BRAND;
        }
        return str.toLowerCase().contains(context.getResources().getString(R.string.common_oneplus_brand_exp).toLowerCase());
    }

    public boolean isShotOnOppoDevice(Context context) {
        String str = this.mMake;
        if (str == null) {
            str = Build.BRAND;
        }
        return str.toLowerCase().contains(context.getResources().getString(R.string.common_oppo_brand_exp).toLowerCase());
    }

    public boolean isShotOnRealmeDevice(Context context) {
        String str = this.mMake;
        if (str == null) {
            str = Build.BRAND;
        }
        return str.toLowerCase().contains(context.getResources().getString(R.string.common_realme_brand_exp).toLowerCase());
    }

    public void setCameraAddress(con con) {
        this.mCameraAddress = con;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setLocation(String str) {
        this.mLocation = str;
    }

    public void setLocationArray(double[] dArr) {
        this.mLocationArray = dArr;
    }

    public void setMake(String str) {
        this.mMake = str;
    }

    public void setShootingInfo(ShootingInfo shootingInfo) {
        this.mShootingInfo = shootingInfo;
    }

    public void setTime(String str) {
        this.mTime = str;
    }

    @NonNull
    public String toString() {
        return "WatermarkContent(, make=" + this.mMake + ", deviceName=" + this.mDeviceName + ", location=" + this.mLocation + ", time=" + this.mTime + ", shootingInfo=" + this.mShootingInfo + ", locationArray=" + Arrays.toString(this.mLocationArray) + ")";
    }

    public WatermarkContent(String str, String str2, String str3, String str4, ShootingInfo shootingInfo, double[] dArr, con con) {
        this.mMake = "";
        this.mDeviceName = Build.MODEL;
        this.mLocation = "";
        this.mTime = "";
        new ShootingInfo();
        this.mMake = str;
        this.mDeviceName = str2;
        this.mLocation = str3;
        this.mTime = str4;
        this.mShootingInfo = shootingInfo;
        this.mLocationArray = dArr;
        this.mCameraAddress = con;
    }
}
