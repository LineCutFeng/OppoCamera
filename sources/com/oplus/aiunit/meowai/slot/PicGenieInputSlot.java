package com.oplus.aiunit.meowai.slot;

import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/meowai/slot/PicGenieInputSlot;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "", "byteArray", "", "samplerate", "", "setPCMData", "([BJ)V", "Lcom/oplus/aiunit/core/base/AIContext;", "aiContext", "<init>", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class PicGenieInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);
    public static final int SIZE_BUFFER = 10;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/slot/PicGenieInputSlot$Companion;", "", "", "KEY_SAMPLERATE", "Ljava/lang/String;", "", "SIZE_BUFFER", "I", "TAG", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PicGenieInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final void setPCMData(byte[] bArr, long j) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        int length = bArr.length;
        FrameUnit frameUnit = getFrameUnit(0);
        if (frameUnit == null && (frameUnit = getAIContext().applyFrameUnit(length * 10)) == null) {
            AILog.e("PicGenieInputSlot", "frame Unit apply failed");
            setError(ErrorCode.kErrorInvalidParam);
        } else {
            frameUnit.setFlag(1);
            frameUnit.setWidth(length);
            frameUnit.setHeight(0);
            frameUnit.setChannel(1);
            if (addFrameUnit(frameUnit) < 0) {
                AILog.e("PicGenieInputSlot", "add frame unit failed.");
                setError(ErrorCode.kErrorInvalidParam);
            } else {
                int width = frameUnit.getWidth();
                int height = frameUnit.getHeight();
                if (width == length) {
                    int i = width * height;
                    if (i + length > frameUnit.getBufferSize()) {
                        AILog.d("PicGenieInputSlot", "data size will overflow, won't set anymore.");
                        setError(ErrorCode.kErrorNoBufferSpace);
                    } else {
                        ByteBuffer openBuffer = frameUnit.openBuffer();
                        if (openBuffer != null) {
                            openBuffer.position(i);
                            openBuffer.put(bArr, 0, length);
                            frameUnit.closeBuffer();
                        }
                        frameUnit.setHeight(height + 1);
                    }
                } else {
                    AILog.d("PicGenieInputSlot", "data len " + length);
                    setError(ErrorCode.kErrorInvalidParam);
                    throw new IllegalArgumentException("data size not match with previous");
                }
            }
        }
        getCustomParam().setParam("samplerate", Long.valueOf(j));
    }
}
