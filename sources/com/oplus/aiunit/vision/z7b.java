package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class z7b {
    private l8b mSauSelfUpdateAgent;

    public String getApkDescription() {
        l8b l8b = this.mSauSelfUpdateAgent;
        if (l8b != null) {
            return l8b.c();
        }
        return null;
    }

    public long getApkUpdateSize() {
        l8b l8b = this.mSauSelfUpdateAgent;
        if (l8b != null) {
            return l8b.d();
        }
        return -1;
    }

    public int getApkUpdateVersion() {
        l8b l8b = this.mSauSelfUpdateAgent;
        if (l8b != null) {
            return l8b.e();
        }
        return -1;
    }

    public String getApkVersionName() {
        l8b l8b = this.mSauSelfUpdateAgent;
        if (l8b != null) {
            return l8b.f();
        }
        return null;
    }

    public boolean getcanUseOld() {
        l8b l8b = this.mSauSelfUpdateAgent;
        if (l8b != null) {
            return l8b.a();
        }
        return false;
    }

    public void setSauSelfUpdateAgent(l8b l8b) {
        this.mSauSelfUpdateAgent = l8b;
    }

    public void onClickDownloadAndInstallNegativeButton() {
    }

    public void onClickDownloadAndInstallPositiveButton() {
    }

    public void onClickOnlyInstallNegativeButton() {
    }

    public void onClickOnlyInstallPositiveButton() {
    }

    public void onCheckResultBack(int i, int i2, boolean z) {
    }
}
