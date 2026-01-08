package com.oua.classifier.model;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.ai.aiboost.AiBoostInterface;
import com.ai.aiboost.AiBoostWrapperNew;
import com.oplus.aiunit.vision.c25;
import com.oua.classifier.util.Util;
import com.oua.tflite.Config;
import com.oua.util.BufferUtil;
import java.nio.ByteBuffer;
import org.opencv.core.Mat;

/* loaded from: classes4.dex */
public class a extends b {
    public static final String TAG = "oua_a";
    public final AiBoostInterface aiboost;
    public final ByteBuffer inputBuffer;
    public int[][] inputShape = {new int[]{1, 336, 336, 3}};
    public final ByteBuffer outputBuffer;

    /* renamed from: com.oua.classifier.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C1070a {
        public static final /* synthetic */ int[] $SwitchMap$com$oua$tflite$Config$Device;

        static {
            int[] iArr = new int[Config.Device.values().length];
            $SwitchMap$com$oua$tflite$Config$Device = iArr;
            try {
                iArr[Config.Device.GPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public a(@NonNull Context context, String str, String str2, Config.Device device, int i, String str3) {
        super(context, str, str3);
        AiBoostInterface.Device device2;
        this.height = 336;
        this.width = 336;
        try {
            AiBoostInterface.a aVar = new AiBoostInterface.a();
            aVar.f450a = i;
            if (C1070a.$SwitchMap$com$oua$tflite$Config$Device[device.ordinal()] != 1) {
                device2 = AiBoostInterface.Device.CPU;
            } else {
                device2 = AiBoostInterface.Device.GPU;
            }
            aVar.b = device2;
            AiBoostInterface aiBoostInterface = new AiBoostInterface(Util.b(str, str2, context, str3), this.inputShape, aVar);
            this.aiboost = aiBoostInterface;
            AiBoostWrapperNew aiBoostWrapperNew = aiBoostInterface.f449a;
            if (aiBoostWrapperNew == null) {
                throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
            } else if (aiBoostWrapperNew.b > 0) {
                this.inputBuffer = aiBoostWrapperNew.d[0];
                if (aiBoostWrapperNew == null) {
                    throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
                } else if (aiBoostWrapperNew.c > 0) {
                    this.outputBuffer = aiBoostWrapperNew.e[0];
                } else {
                    throw new IllegalArgumentException("Invalid output Tensor index: 0");
                }
            } else {
                throw new IllegalArgumentException("Invalid input Tensor index: 0");
            }
        } catch (Exception e) {
            String str4 = TAG;
            Log.e(str4, "Create " + str4 + " failed!", e);
            throw new RuntimeException(e);
        }
    }

    @Override // com.oua.classifier.model.b
    public float[] a(Mat mat) {
        this.inputBuffer.rewind();
        ByteBuffer byteBuffer = this.inputBuffer;
        int m = mat.m();
        int i = c25.f2623a;
        int i2 = m & 7;
        if (i2 == 0) {
            BufferUtil.addByte(byteBuffer, (byte[]) com.oua.opencv.a.a(mat));
        } else if (i2 == 5) {
            BufferUtil.addFloat(byteBuffer, (float[]) com.oua.opencv.a.a(mat));
        } else {
            throw new UnsupportedOperationException("Unknown Mat data type" + mat.m());
        }
        this.outputBuffer.rewind();
        AiBoostWrapperNew aiBoostWrapperNew = this.aiboost.f449a;
        if (aiBoostWrapperNew != null) {
            aiBoostWrapperNew.c();
            int remaining = this.outputBuffer.remaining();
            ByteBuffer byteBuffer2 = this.outputBuffer;
            int i3 = remaining / 4;
            float[] fArr = new float[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr[i4] = byteBuffer2.getFloat();
            }
            return fArr;
        }
        throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
    }

    @Override // com.oua.classifier.model.b
    public void a() {
        AiBoostInterface aiBoostInterface = this.aiboost;
        AiBoostWrapperNew aiBoostWrapperNew = aiBoostInterface.f449a;
        if (aiBoostWrapperNew != null) {
            aiBoostWrapperNew.a();
            aiBoostInterface.f449a = null;
        }
    }
}
