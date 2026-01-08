package com.oplus.aiunit.ocr.detector;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.ocr.common.GameType;
import com.oplus.aiunit.ocr.slot.GameTimeOutputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrGameTimeDetector.kt */
@SourceDebugExtension({"SMAP\nOcrGameTimeDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrGameTimeDetector.kt\ncom/oplus/aiunit/ocr/detector/OcrGameTimeDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrGameTimeDetector extends FrameDetector<FrameInputSlot, GameTimeOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OcrGameTimeDetector";
    private final Context context;

    /* compiled from: OcrGameTimeDetector.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrGameTimeDetector(Context context) {
        super(context, "ocr_game_time");
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final FrameInputSlot createInputSlot(GameType gameType) {
        Intrinsics.checkNotNullParameter(gameType, "type");
        FrameInputSlot frameInputSlot = new FrameInputSlot(this);
        frameInputSlot.setCustomParam("gametype", gameType.getAlias());
        return frameInputSlot;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 150;
    }

    public final Context getContext() {
        return this.context;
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
