package com.oplus.aiunit.ocr.client;

import android.content.Context;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.detector.SRWDetector;
import com.oplus.aiunit.toolkits.AISettings;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SemRecWifiClient.kt */
/* loaded from: classes7.dex */
public final class SemRecWifiClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final long OCR_TIMEOUT = 2;
    private static final String TAG = "SemRecWifiClient";

    /* compiled from: SemRecWifiClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SemRecWifiClient(Context context, SRWDetector sRWDetector) {
        super(context, sRWDetector, TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sRWDetector, "detector");
    }

    public static /* synthetic */ String process$default(SemRecWifiClient semRecWifiClient, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return semRecWifiClient.process(str, str2, str3);
    }

    @JvmOverloads
    public final String process() {
        return process$default(this, null, null, null, 7, null);
    }

    @JvmOverloads
    public final String process(String str) {
        return process$default(this, str, null, null, 6, null);
    }

    @JvmOverloads
    public final String process(String str, String str2) {
        return process$default(this, str, str2, null, 4, null);
    }

    @JvmOverloads
    public final String process(String str, String str2, String str3) {
        String tag = getTAG();
        String name = getDetector().getName();
        AILog.d(tag, "SRW SemRecWifiClient detector.name: " + name);
        Context context = getContext();
        String name2 = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        if (AISettings.getDetectData(context, name2, getExtras()).isAvailable()) {
            return (String) runAction(new AIConnector.Action<String>(this, str, str2, str3) { // from class: com.oplus.aiunit.ocr.client.SemRecWifiClient$process$1
                public final /* synthetic */ String $language;
                public final /* synthetic */ String $ocrResultJsonStr;
                public final /* synthetic */ String $ssidListStr;
                public final /* synthetic */ SemRecWifiClient this$0;

                {
                    this.this$0 = r1;
                    this.$ocrResultJsonStr = r2;
                    this.$ssidListStr = r3;
                    this.$language = r4;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public String failure(ErrorCode errorCode, String str4) {
                    return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str4);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public String run() {
                    FrameInputSlot createInputSlot = this.this$0.getDetector().createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    String str4 = this.$ocrResultJsonStr;
                    if (str4 != null) {
                        createInputSlot.setCustomParam("ocrResultJsonStr", str4);
                    }
                    String str5 = this.$ssidListStr;
                    if (str5 != null) {
                        createInputSlot.setCustomParam("ssidListStr", str5);
                    }
                    String str6 = this.$language;
                    if (str6 != null) {
                        createInputSlot.setCustomParam("language", str6);
                    }
                    createInputSlot.setCustomParam("functype", "wifiScanConnect");
                    FrameOutputSlot createOutputSlot = this.this$0.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    AILog.d(this.this$0.getTAG(), "SRW SemRecWifiClient process");
                    this.this$0.getDetector().process(createInputSlot, createOutputSlot);
                    return createOutputSlot.getJsonResult();
                }
            });
        }
        return null;
    }
}
