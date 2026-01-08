package com.oplus.deepthinker.sdk.app.feature.eventassociation;

import com.oplus.aiunit.vision.mu7;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class PerformanceOfLongCharging implements Serializable {
    private static final long serialVersionUID = 3578136292978560538L;
    private long mDuration;
    private float mProbabilityOfApps;
    private float mProbabilityOfLocation;
    private float mProbabilityOfTime;
    private float mProbabilityOfTotal;

    public long getDuration() {
        return this.mDuration;
    }

    public float getProbabilityOfApps() {
        return this.mProbabilityOfApps;
    }

    public float getProbabilityOfLocation() {
        return this.mProbabilityOfLocation;
    }

    public float getProbabilityOfTime() {
        return this.mProbabilityOfTime;
    }

    public float getProbabilityOfTotal() {
        return this.mProbabilityOfTotal;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setProbabilityOfLocation(float f) {
        this.mProbabilityOfLocation = f;
    }

    public void setProbabilityOfTime(float f) {
        this.mProbabilityOfTime = f;
    }

    public void setProbabilityOfTotal(float f) {
        this.mProbabilityOfTotal = f;
    }

    public void setPropOfApps(float f) {
        this.mProbabilityOfApps = f;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("PerformanceOfLongCharging{probabilityOfLocation=");
        sb.append(this.mProbabilityOfLocation);
        sb.append(", probabilityOfApps=");
        sb.append(this.mProbabilityOfApps);
        sb.append(", probabilityOfTime=");
        sb.append(this.mProbabilityOfTime);
        sb.append(", probabilityOfTotal=");
        sb.append(this.mProbabilityOfTotal);
        sb.append(", duration=");
        return mu7.a(sb, this.mDuration, '}');
    }
}
