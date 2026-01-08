package com.ai.aiboost;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class AiBoostInterface {

    /* renamed from: a  reason: collision with root package name */
    public AiBoostWrapperNew f449a;

    /* loaded from: classes.dex */
    public enum DataType {
        UINT8(0),
        FP32(1),
        INT32(2),
        INT8(3),
        FP16(4),
        UNKOWN(-1);
        
        private int value;

        DataType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes.dex */
    public enum Device {
        CPU(0),
        GPU(1),
        QUALCOMM_DSP(2),
        QUALCOMM_NPU(3),
        MTK_NPU(4),
        QUALCOMM_HTP(5),
        NNAPI(6);
        
        private int value;

        Device(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes.dex */
    public enum PowerSaveLevel {
        PSL0(0),
        PSL1(1),
        PSL2(2),
        PSL3(3),
        PSL4(4),
        PSL5(5),
        PSL6(6),
        PSL7(7),
        PSL8(8);
        
        private int value;

        PowerSaveLevel(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f450a = 1;
        public Device b = Device.CPU;
        public final PowerSaveLevel c = PowerSaveLevel.PSL0;
        public final String d = "";
        public final String e = "";
        public final String f = "";
    }

    public AiBoostInterface(ByteBuffer byteBuffer, Object obj, a aVar) {
        this.f449a = new AiBoostWrapperNew(byteBuffer, obj, aVar);
    }
}
