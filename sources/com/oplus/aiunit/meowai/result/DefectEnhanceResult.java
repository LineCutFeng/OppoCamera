package com.oplus.aiunit.meowai.result;

import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/meowai/result/DefectEnhanceResult;", "", "", "toString", "()Ljava/lang/String;", "", a.b, "I", "isHazeFlag", "()I", "setHazeFlag", "(I)V", "b", "isGlareFlag", "setGlareFlag", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class DefectEnhanceResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f1722a = -1;
    public int b = -1;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/result/DefectEnhanceResult$Companion;", "", "", "jsonStr", "Lcom/oplus/aiunit/meowai/result/DefectEnhanceResult;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/DefectEnhanceResult;", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DefectEnhanceResult fromJson(String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("isGlareFlag", -1);
                int optInt2 = jSONObject.optInt("isHazeFlag", -1);
                DefectEnhanceResult defectEnhanceResult = new DefectEnhanceResult();
                defectEnhanceResult.setGlareFlag(optInt);
                defectEnhanceResult.setHazeFlag(optInt2);
                return defectEnhanceResult;
            } catch (Exception e) {
                AILog.e("DefectEnhanceResult", "fromJson err. " + e.getMessage());
                return new DefectEnhanceResult();
            }
        }
    }

    @JvmStatic
    public static final DefectEnhanceResult fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int isGlareFlag() {
        return this.b;
    }

    public final int isHazeFlag() {
        return this.f1722a;
    }

    public final void setGlareFlag(int i) {
        this.b = i;
    }

    public final void setHazeFlag(int i) {
        this.f1722a = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DefectEnhanceResult(HazeFlag = ");
        sb.append(this.f1722a);
        sb.append(", GlareFlag = ");
        return kj1.a(sb, this.b, ')');
    }
}
