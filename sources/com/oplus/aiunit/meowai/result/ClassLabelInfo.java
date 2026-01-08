package com.oplus.aiunit.meowai.result;

import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.q15;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\u0004\"\u0004\b\b\u0010\tR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ClassLabelInfo;", "", "", "toString", "()Ljava/lang/String;", a.b, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "name", "", "b", "Ljava/lang/Integer;", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "index", "", "c", "Ljava/lang/Float;", "getValue", "()Ljava/lang/Float;", "setValue", "(Ljava/lang/Float;)V", "value", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class ClassLabelInfo {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public String f1718a;
    public Integer b;
    public Float c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ClassLabelInfo$Companion;", "", "", "jsonString", "Lcom/oplus/aiunit/meowai/result/ClassLabelInfo;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/ClassLabelInfo;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nClassLabelInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassLabelInfo.kt\ncom/oplus/aiunit/meowai/result/ClassLabelInfo$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClassLabelInfo fromJson(String str) {
            JSONObject jSONObject;
            String str2;
            Integer num;
            Float f;
            ClassLabelInfo classLabelInfo = new ClassLabelInfo();
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                str2 = jSONObject.getString("name");
            } else {
                str2 = null;
            }
            classLabelInfo.setName(str2);
            if (jSONObject != null) {
                num = Integer.valueOf(jSONObject.getInt("index"));
            } else {
                num = null;
            }
            classLabelInfo.setIndex(num);
            if (jSONObject != null) {
                f = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("value")).floatValue());
            } else {
                f = null;
            }
            classLabelInfo.setValue(f);
            return classLabelInfo;
        }
    }

    public final Integer getIndex() {
        return this.b;
    }

    public final String getName() {
        return this.f1718a;
    }

    public final Float getValue() {
        return this.c;
    }

    public final void setIndex(Integer num) {
        this.b = num;
    }

    public final void setName(String str) {
        this.f1718a = str;
    }

    public final void setValue(Float f) {
        this.c = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClassLabelInfo[id:");
        sb.append(this.b);
        sb.append(", score:");
        sb.append(this.c);
        sb.append(", label:");
        return q15.a(sb, this.f1718a, ']');
    }
}
