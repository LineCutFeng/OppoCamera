package com.oplus.aiunit.vision.result.ocr;

import com.oplus.aiunit.core.protocol.ValueType;
import com.oplus.aiunit.vision.it1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LayoutItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "Lcom/oplus/aiunit/core/protocol/ValueType;", "()V", "bbox", "", "", "getBbox", "()Ljava/util/List;", "setBbox", "(Ljava/util/List;)V", "boxType", "", "getBoxType", "()I", "setBoxType", "(I)V", "conf", "getConf", "()F", "setConf", "(F)V", "fillBbox", "getFillBbox", "setFillBbox", "toJson", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class LayoutItem implements ValueType {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f9415a;
    public float b;
    public List<Float> c = new ArrayList();
    public List<Float> d = new ArrayList();

    /* compiled from: LayoutItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/result/ocr/LayoutItem$Companion;", "", "()V", "TAG", "", "fromJson", "Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "jsonString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LayoutItem fromJson(String str) {
            if (str == null) {
                return null;
            }
            try {
                LayoutItem layoutItem = new LayoutItem();
                JSONObject jSONObject = new JSONObject(str);
                layoutItem.setBoxType(jSONObject.getInt("boxType"));
                layoutItem.setConf(BigDecimal.valueOf(jSONObject.getDouble("conf")).floatValue());
                JSONArray optJSONArray = jSONObject.optJSONArray("bbox");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        layoutItem.getBbox().add(Float.valueOf(BigDecimal.valueOf(optJSONArray.getDouble(i)).floatValue()));
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("fillBbox");
                if (optJSONArray2 != null) {
                    int length2 = optJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        layoutItem.getFillBbox().add(Float.valueOf(BigDecimal.valueOf(optJSONArray2.getDouble(i2)).floatValue()));
                    }
                }
                return layoutItem;
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("fromJson err. ");
                sb.append(str);
                sb.append(' ');
                it1.b(e, sb, "LayoutItem");
                return null;
            }
        }
    }

    public final List<Float> getBbox() {
        return this.c;
    }

    public final int getBoxType() {
        return this.f9415a;
    }

    public final float getConf() {
        return this.b;
    }

    public final List<Float> getFillBbox() {
        return this.d;
    }

    public final void setBbox(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.c = list;
    }

    public final void setBoxType(int i) {
        this.f9415a = i;
    }

    public final void setConf(float f) {
        this.b = f;
    }

    public final void setFillBbox(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.d = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("boxType", this.f9415a);
        jSONObject.put("conf", Float.valueOf(this.b));
        JSONArray jSONArray = new JSONArray();
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(this.c.get(i));
        }
        jSONObject.put("bbox", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        int size2 = this.d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jSONArray2.put(this.d.get(i2));
        }
        jSONObject.put("fillBbox", jSONArray2);
        return jSONObject;
    }

    public String toString() {
        try {
            String jSONObject = toJson().toString(0);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }
}
