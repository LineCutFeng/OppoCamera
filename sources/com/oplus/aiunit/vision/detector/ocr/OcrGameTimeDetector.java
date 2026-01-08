package com.oplus.aiunit.vision.detector.ocr;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.vision.common.GameType;
import com.oplus.aiunit.vision.slot.ocr.GameTimeOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrGameTimeDetector.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OcrGameTimeDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/vision/slot/ocr/GameTimeOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "createInputSlot", "type", "Lcom/oplus/aiunit/vision/common/GameType;", "createOutputSlot", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrGameTimeDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrGameTimeDetector.kt\ncom/oplus/aiunit/vision/detector/ocr/OcrGameTimeDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrGameTimeDetector extends FrameDetector<FrameInputSlot, GameTimeOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Context f3236a;

    /* compiled from: OcrGameTimeDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OcrGameTimeDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrGameTimeDetector(Context context) {
        super(context, "ocr_game_time");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3236a = context;
    }

    public final FrameInputSlot createInputSlot(GameType gameType) {
        Intrinsics.checkNotNullParameter(gameType, "type");
        FrameInputSlot frameInputSlot = new FrameInputSlot(this);
        frameInputSlot.setCustomParam("gametype", gameType.getAlias());
        return frameInputSlot;
    }

    public final Context getContext() {
        return this.f3236a;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FrameInputSlot createInputSlot() {
        FrameInputSlot frameInputSlot = new FrameInputSlot(this);
        frameInputSlot.setCustomParam("gametype", GameType.WZ.getAlias());
        return frameInputSlot;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public GameTimeOutputSlot createOutputSlot() {
        return new GameTimeOutputSlot(this);
    }
}
