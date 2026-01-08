package com.meicam.sdk;

import com.oplus.aiunit.vision.kj1;

/* loaded from: classes6.dex */
public class NvsWeightSpan extends NvsCaptionSpan {
    private int weight;

    public NvsWeightSpan(int i, int i2) {
        super("weight", i, i2);
    }

    public int getWeight() {
        return this.weight;
    }

    public void setWeight(int i) {
        this.weight = i;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsWeightSpan{weight=");
        return kj1.a(sb, this.weight, '}');
    }

    public NvsWeightSpan(int i, int i2, int i3) {
        super("weight", i, i2);
        this.weight = i3;
    }
}
