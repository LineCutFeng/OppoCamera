package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.result.picture.ContourPointList;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB=\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\tHÆ\u0003JG\u0010\u0013\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList;", "", "cropCoorList", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "Lkotlin/collections/ArrayList;", "contourPointList", "Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "firstShape", "Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/oplus/aiunit/vision/result/picture/ImageShape;)V", "getContourPointList", "()Ljava/util/ArrayList;", "getCropCoorList", "getFirstShape", "()Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MattingBoxInfoList {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<MattingBoxInfo> f9427a;
    public final ArrayList<ContourPointList> b;
    public final ImageShape c;

    /* compiled from: MattingResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfoList;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMattingResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingResult.kt\ncom/oplus/aiunit/vision/result/picture/MattingBoxInfoList$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MattingBoxInfoList fromJsonObject(JSONObject jSONObject) {
            ImageShape fromJsonObject;
            if (jSONObject == null) {
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                JSONArray optJSONArray = jSONObject.optJSONArray("cropCoorList");
                if (optJSONArray == null) {
                    return null;
                }
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    MattingBoxInfo fromJsonObject2 = MattingBoxInfo.Companion.fromJsonObject(optJSONArray.optJSONObject(i));
                    if (fromJsonObject2 != null) {
                        arrayList.add(fromJsonObject2);
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("contourList");
                if (optJSONArray2 == null) {
                    return null;
                }
                int length2 = optJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    ContourPointList.Companion companion = ContourPointList.Companion;
                    JSONObject optJSONObject = optJSONArray2.optJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(optJSONObject, "optJSONObject(...)");
                    ContourPointList fromJsonObject3 = companion.fromJsonObject(optJSONObject);
                    if (fromJsonObject3 != null) {
                        arrayList2.add(fromJsonObject3);
                    }
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("firstShape");
                if (optJSONObject2 == null || (fromJsonObject = ImageShape.Companion.fromJsonObject(optJSONObject2)) == null) {
                    return null;
                }
                return new MattingBoxInfoList(arrayList, arrayList2, fromJsonObject);
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public MattingBoxInfoList(ArrayList<MattingBoxInfo> arrayList, ArrayList<ContourPointList> arrayList2, ImageShape imageShape) {
        Intrinsics.checkNotNullParameter(arrayList, "cropCoorList");
        Intrinsics.checkNotNullParameter(arrayList2, "contourPointList");
        Intrinsics.checkNotNullParameter(imageShape, "firstShape");
        this.f9427a = arrayList;
        this.b = arrayList2;
        this.c = imageShape;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.result.picture.MattingBoxInfoList */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MattingBoxInfoList copy$default(MattingBoxInfoList mattingBoxInfoList, ArrayList arrayList, ArrayList arrayList2, ImageShape imageShape, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = mattingBoxInfoList.f9427a;
        }
        if ((i & 2) != 0) {
            arrayList2 = mattingBoxInfoList.b;
        }
        if ((i & 4) != 0) {
            imageShape = mattingBoxInfoList.c;
        }
        return mattingBoxInfoList.copy(arrayList, arrayList2, imageShape);
    }

    @JvmStatic
    public static final MattingBoxInfoList fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final ArrayList<MattingBoxInfo> component1() {
        return this.f9427a;
    }

    public final ArrayList<ContourPointList> component2() {
        return this.b;
    }

    public final ImageShape component3() {
        return this.c;
    }

    public final MattingBoxInfoList copy(ArrayList<MattingBoxInfo> arrayList, ArrayList<ContourPointList> arrayList2, ImageShape imageShape) {
        Intrinsics.checkNotNullParameter(arrayList, "cropCoorList");
        Intrinsics.checkNotNullParameter(arrayList2, "contourPointList");
        Intrinsics.checkNotNullParameter(imageShape, "firstShape");
        return new MattingBoxInfoList(arrayList, arrayList2, imageShape);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MattingBoxInfoList)) {
            return false;
        }
        MattingBoxInfoList mattingBoxInfoList = (MattingBoxInfoList) obj;
        if (Intrinsics.areEqual(this.f9427a, mattingBoxInfoList.f9427a) && Intrinsics.areEqual(this.b, mattingBoxInfoList.b) && Intrinsics.areEqual(this.c, mattingBoxInfoList.c)) {
            return true;
        }
        return false;
    }

    public final ArrayList<ContourPointList> getContourPointList() {
        return this.b;
    }

    public final ArrayList<MattingBoxInfo> getCropCoorList() {
        return this.f9427a;
    }

    public final ImageShape getFirstShape() {
        return this.c;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f9427a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "MattingBoxInfoList(cropCoorList=" + this.f9427a + ", contourPointList=" + this.b + ", firstShape=" + this.c + ')';
    }
}
