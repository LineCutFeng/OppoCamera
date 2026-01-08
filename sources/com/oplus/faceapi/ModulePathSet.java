package com.oplus.faceapi;

/* loaded from: classes5.dex */
public class ModulePathSet {

    /* loaded from: classes5.dex */
    public enum ModuleType {
        AttributeType(0),
        QualityType(1),
        VerifyType(2),
        ClusterType(3);
        
        final int value;

        ModuleType(int i) {
            this.value = i;
        }

        /* access modifiers changed from: private */
        public int getValue() {
            return this.value;
        }
    }

    public static void setModulePath(ModuleType moduleType, String[] strArr) {
        FaceLibrary.setModulePath(moduleType.getValue(), strArr);
    }
}
