package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.detector.IntelligentRepeatMattingDetector;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class IntelligentRepeatMattingClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public IntelligentRepeatMattingClient(Context context) {
        super(context, new IntelligentRepeatMattingDetector(context), "IntelligentRepeatMattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap process(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, String str, List<Integer> list) {
        Intrinsics.checkNotNullParameter(bitmap, "orgImg");
        Intrinsics.checkNotNullParameter(bitmap2, "maskImg");
        Intrinsics.checkNotNullParameter(bitmap3, "circleImg");
        Intrinsics.checkNotNullParameter(str, "segmentData");
        Intrinsics.checkNotNullParameter(list, "markArray");
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, bitmap2, bitmap3, list, str) { // from class: com.oplus.aiunit.eraser.client.IntelligentRepeatMattingClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IntelligentRepeatMattingClient f1655a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ Bitmap c;
            public final /* synthetic */ Bitmap d;
            public final /* synthetic */ List<Integer> e;
            public final /* synthetic */ String f;

            {
                this.f1655a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str2) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                String access$getTAG = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                String simpleString = InpaintClientKt.toSimpleString(this.b);
                AILog.d(access$getTAG, "process orgImg = " + simpleString + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                String access$getTAG2 = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                String simpleString2 = InpaintClientKt.toSimpleString(this.c);
                AILog.d(access$getTAG2, "process maskImg = " + simpleString2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                String access$getTAG3 = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                String simpleString3 = InpaintClientKt.toSimpleString(this.d);
                AILog.d(access$getTAG3, "process circleImg = " + simpleString3 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                FrameInputSlot createInputSlot = IntelligentRepeatMattingClient.access$getDetector(this.f1655a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                Bitmap bitmap4 = this.b;
                Boolean bool = Boolean.TRUE;
                String str2 = null;
                if (createInputSlot.setTargetBitmap(bitmap4, bool) != 0) {
                    return null;
                }
                createInputSlot.setBitmap(this.c, "maskImage", bool);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.d, this.c.getWidth(), this.c.getHeight(), false);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                createInputSlot.setBitmap(createScaledBitmap, "circleImage", bool);
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (Number number : this.e) {
                    jSONArray.put(number.intValue());
                }
                String jSONArray2 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
                String access$getTAG4 = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                AILog.d(access$getTAG4, "process mask_mark = " + jSONArray2);
                jSONObject.put(BuildHeader.SIGN, jSONArray);
                createInputSlot.setCustomParam("mask_mark", jSONObject.toString());
                String access$getTAG5 = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                String str3 = this.f;
                AILog.d(access$getTAG5, "process segmentData = " + str3 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                createInputSlot.setJsonSource(this.f);
                FrameOutputSlot createOutputSlot = IntelligentRepeatMattingClient.access$getDetector(this.f1655a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                IntelligentRepeatMattingClient.access$getDetector(this.f1655a).process(createInputSlot, createOutputSlot);
                Bitmap outputBitmap = createOutputSlot.getOutputBitmap();
                String access$getTAG6 = IntelligentRepeatMattingClient.access$getTAG(this.f1655a);
                if (outputBitmap != null) {
                    str2 = InpaintClientKt.toSimpleString(outputBitmap);
                }
                AILog.d(access$getTAG6, "process result = " + str2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                return outputBitmap;
            }
        });
    }
}
