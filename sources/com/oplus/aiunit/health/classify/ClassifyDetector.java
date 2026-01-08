package com.oplus.aiunit.health.classify;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.health.classify.slot.ClassifyInputSlot;
import com.oplus.aiunit.health.classify.slot.ClassifyOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/health/classify/ClassifyDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/health/classify/slot/ClassifyInputSlot;", "Lcom/oplus/aiunit/health/classify/slot/ClassifyOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createInputSlot", "createOutputSlot", "getApiLevel", "", "getConfigMemoryPool", "", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ClassifyDetector extends FrameDetector<ClassifyInputSlot, ClassifyOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClassifyDetector(Context context) {
        super(context, "health_file_classify");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 1002;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{512, 2048};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public ClassifyInputSlot createInputSlot() {
        return new ClassifyInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public ClassifyOutputSlot createOutputSlot() {
        return new ClassifyOutputSlot(this);
    }
}
