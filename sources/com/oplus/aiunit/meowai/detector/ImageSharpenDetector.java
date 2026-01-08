package com.oplus.aiunit.meowai.detector;

import android.content.Context;
import android.util.Log;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/meowai/detector/ImageSharpenDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "iSlot", "oSlot", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "", "preProcess", "(Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;Lcom/oplus/aiunit/core/FramePackage;)V", "createInputSlot", "()Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "createOutputSlot", "()Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "Landroid/content/Context;", a.b, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class ImageSharpenDetector extends FrameDetector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Context f1713a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/detector/ImageSharpenDetector$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSharpenDetector(Context context) {
        super(context, DetectName.VISION_IMAGE_SHARPEN);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1713a = context;
        setConfigMemoryPool(new int[]{4096, 4096, 4096, 4096});
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FrameOutputSlot createOutputSlot() {
        return new FrameOutputSlot(this);
    }

    public final Context getContext() {
        return this.f1713a;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        if (frameInputSlot == null || frameOutputSlot == null || framePackage == null) {
            Log.e("ImageSharpen", "slot or frame package is null");
            return;
        }
        FrameUnit frameUnit = frameInputSlot.getFrameUnit(0);
        if (frameUnit != null && frameUnit.isAutoClean()) {
            FrameUnit applyFrameUnit = applyFrameUnit(frameUnit.getFrameSize());
            applyFrameUnit.setFlag(1);
            frameOutputSlot.addFrameUnit(applyFrameUnit);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public BitmapInputSlot createInputSlot() {
        return new BitmapInputSlot(this);
    }
}
