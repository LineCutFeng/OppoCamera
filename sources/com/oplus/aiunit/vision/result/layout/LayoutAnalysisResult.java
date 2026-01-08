package com.oplus.aiunit.vision.result.layout;

import android.graphics.RectF;
import com.oplus.aiunit.core.protocol.ValueType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LayoutAnalysisResult.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult;", "Lcom/oplus/aiunit/core/protocol/ValueType;", "jsonStr", "", "groupRects", "", "Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "(Ljava/lang/String;Ljava/util/List;)V", "getGroupRects", "()Ljava/util/List;", "setGroupRects", "(Ljava/util/List;)V", "getJsonStr", "()Ljava/lang/String;", "toJson", "Lorg/json/JSONObject;", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class LayoutAnalysisResult implements ValueType {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final String f9414a;
    public List<BoxItem> b;

    /* compiled from: LayoutAnalysisResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult$Companion;", "", "()V", "fromJson", "Lcom/oplus/aiunit/vision/result/layout/LayoutAnalysisResult;", "jsonString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LayoutAnalysisResult fromJson(String str) {
            Intrinsics.checkNotNullParameter(str, "jsonString");
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("result");
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    int i3 = jSONObject.getInt("labelId");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("rect");
                    RectF rectF = new RectF((float) jSONArray2.getDouble(i), (float) jSONArray2.getDouble(1), (float) jSONArray2.getDouble(2), (float) jSONArray2.getDouble(3));
                    double d = jSONObject.getDouble("area");
                    boolean z = jSONObject.getBoolean("filterIf");
                    JSONArray jSONArray3 = jSONObject.getJSONArray("subBoxIds");
                    int length2 = jSONArray3.length();
                    ArrayList arrayList2 = new ArrayList(length2);
                    while (i < length2) {
                        arrayList2.add(Integer.valueOf(jSONArray3.getInt(i)));
                        i++;
                    }
                    arrayList.add(new BoxItem(i3, rectF, d, z, arrayList2, jSONObject.getDouble("score"), jSONObject.getDouble("height"), jSONObject.getDouble("width")));
                    i2++;
                    i = 0;
                }
                return new LayoutAnalysisResult(str, arrayList, null);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public /* synthetic */ LayoutAnalysisResult(String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list);
    }

    public final List<BoxItem> getGroupRects() {
        return this.b;
    }

    public final String getJsonStr() {
        return this.f9414a;
    }

    public final void setGroupRects(List<BoxItem> list) {
        this.b = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        return new JSONObject(this.f9414a);
    }

    public String toString() {
        return this.f9414a;
    }

    public LayoutAnalysisResult(String str, List<BoxItem> list) {
        this.f9414a = str;
        this.b = list;
    }
}
