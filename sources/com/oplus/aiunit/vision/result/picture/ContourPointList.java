package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.result.picture.ContourPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MattingResult.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "", "contourPointList", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/result/picture/ContourPoint;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getContourPointList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toJsonObject", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ContourPointList {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<ContourPoint> f9420a;

    /* compiled from: MattingResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPointList$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMattingResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingResult.kt\ncom/oplus/aiunit/vision/result/picture/ContourPointList$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ContourPointList fromJsonObject(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObj");
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray optJSONArray = jSONObject.optJSONArray("contourPointList");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        ContourPoint.Companion companion = ContourPoint.Companion;
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                        ContourPoint fromJsonObject = companion.fromJsonObject(jSONObject2);
                        if (fromJsonObject != null) {
                            arrayList.add(fromJsonObject);
                        }
                    }
                }
                return new ContourPointList(arrayList);
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public ContourPointList() {
        this(null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.result.picture.ContourPointList */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContourPointList copy$default(ContourPointList contourPointList, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = contourPointList.f9420a;
        }
        return contourPointList.copy(arrayList);
    }

    @JvmStatic
    public static final ContourPointList fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final ArrayList<ContourPoint> component1() {
        return this.f9420a;
    }

    public final ContourPointList copy(ArrayList<ContourPoint> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "contourPointList");
        return new ContourPointList(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ContourPointList) && Intrinsics.areEqual(this.f9420a, ((ContourPointList) obj).f9420a)) {
            return true;
        }
        return false;
    }

    public final ArrayList<ContourPoint> getContourPointList() {
        return this.f9420a;
    }

    public int hashCode() {
        return this.f9420a.hashCode();
    }

    public final JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int size = this.f9420a.size();
            for (int i = 0; i < size; i++) {
                jSONArray.put(this.f9420a.get(i).toJsonObject());
            }
            jSONObject.put("contourPointList", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return "ContourPointList(contourPointList=" + this.f9420a + ')';
    }

    public ContourPointList(ArrayList<ContourPoint> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "contourPointList");
        this.f9420a = arrayList;
    }

    public /* synthetic */ ContourPointList(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList);
    }
}
