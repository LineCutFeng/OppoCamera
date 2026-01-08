package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.os.Build;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cic;

/* loaded from: classes4.dex */
public class PhoneInfo {
    private int mFirstApiLevel;
    private boolean mIsIPUFunctionSupported;
    private boolean mIsOneplusBrand;
    private boolean mIsRealmeBrand;
    private boolean mIsRegionCN;
    private boolean mIsTablet;
    private String mMarketName;

    public PhoneInfo() {
        this.mMarketName = Build.MODEL;
        this.mIsRealmeBrand = false;
        this.mIsOneplusBrand = false;
        this.mIsRegionCN = false;
        this.mIsTablet = false;
        this.mIsIPUFunctionSupported = false;
        this.mFirstApiLevel = 0;
    }

    @NonNull
    public PhoneInfo copy(@NonNull String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        return new PhoneInfo(str, z, z2, z3, z4, z5, i);
    }

    public String getMarketName() {
        return this.mMarketName;
    }

    public boolean isFirstAPILevelBeforeU() {
        boolean z;
        if (this.mFirstApiLevel >= 34) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public boolean isIPUFunctionSupported() {
        return this.mIsIPUFunctionSupported;
    }

    public boolean isOneplusBrand() {
        return this.mIsOneplusBrand;
    }

    public boolean isRealmeBrand() {
        return this.mIsRealmeBrand;
    }

    public boolean isRegionCN() {
        return this.mIsRegionCN;
    }

    public boolean isTablet() {
        return this.mIsTablet;
    }

    public void setFirstApiLevel(int i) {
        this.mFirstApiLevel = i;
    }

    public void setIPUFunctionSupported(boolean z) {
        this.mIsIPUFunctionSupported = z;
    }

    public void setMarketName(String str) {
        this.mMarketName = str;
    }

    public void setOneplusBrand(boolean z) {
        this.mIsOneplusBrand = z;
    }

    public void setRealmeBrand(boolean z) {
        this.mIsRealmeBrand = z;
    }

    public void setRegionCN(boolean z) {
        this.mIsRegionCN = z;
    }

    public void setTablet(boolean z) {
        this.mIsTablet = z;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PhoneInfo(mMarketName=");
        sb.append(this.mMarketName);
        sb.append(", mIsRealmeBrand=");
        sb.append(this.mIsRealmeBrand);
        sb.append(", mIsOneplusBrand=");
        sb.append(this.mIsOneplusBrand);
        sb.append(", mIsRegionCN=");
        sb.append(this.mIsRegionCN);
        sb.append(", mIsTablet=");
        sb.append(this.mIsTablet);
        sb.append(", mFirstApiLevel=");
        return cic.a(sb, this.mFirstApiLevel, ")");
    }

    public PhoneInfo(@NonNull String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        String str2 = Build.MODEL;
        this.mMarketName = str;
        this.mIsRealmeBrand = z;
        this.mIsOneplusBrand = z2;
        this.mIsRegionCN = z3;
        this.mIsTablet = z4;
        this.mIsIPUFunctionSupported = z5;
        this.mFirstApiLevel = i;
    }
}
