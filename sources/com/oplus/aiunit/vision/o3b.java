package com.oplus.aiunit.vision;

/* compiled from: IntegerArrayAdapter.java */
/* loaded from: classes5.dex */
public final class o3b implements f61<int[]> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.f61
    public final int a(int[] iArr) {
        return iArr.length;
    }

    @Override // com.oplus.aiunit.vision.f61
    public final int b() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.f61
    public final String getTag() {
        return "IntegerArrayPool";
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.f61
    public final int[] newArray(int i) {
        return new int[i];
    }
}
