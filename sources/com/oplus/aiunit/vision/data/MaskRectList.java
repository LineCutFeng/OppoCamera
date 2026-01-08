package com.oplus.aiunit.vision.data;

import android.graphics.RectF;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.it1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MaskRect.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/data/MaskRectList;", "", "rectList", "", "Landroid/graphics/RectF;", "(Ljava/util/List;)V", "getRectList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toJson", "", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaskRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/vision/data/MaskRectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1855#2,2:42\n*S KotlinDebug\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/vision/data/MaskRectList\n*L\n24#1:42,2\n*E\n"})
/* loaded from: classes7.dex */
public final class MaskRectList {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final List<RectF> f3178a;

    /* compiled from: MaskRect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/data/MaskRectList$Companion;", "", "()V", "MASK_RECTS_KEY", "", "RECT_KEY", "TAG", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends android.graphics.RectF> */
    /* JADX WARN: Multi-variable type inference failed */
    public MaskRectList(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "rectList");
        this.f3178a = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.data.MaskRectList */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaskRectList copy$default(MaskRectList maskRectList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = maskRectList.f3178a;
        }
        return maskRectList.copy(list);
    }

    public final List<RectF> component1() {
        return this.f3178a;
    }

    public final MaskRectList copy(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "rectList");
        return new MaskRectList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof MaskRectList) && Intrinsics.areEqual(this.f3178a, ((MaskRectList) obj).f3178a)) {
            return true;
        }
        return false;
    }

    public final List<RectF> getRectList() {
        return this.f3178a;
    }

    public int hashCode() {
        return this.f3178a.hashCode();
    }

    public final String toJson() {
        if (this.f3178a.isEmpty()) {
            AILog.d("MaskRectList", "toJson rectList is empty");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (RectF rectF : this.f3178a) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(Float.valueOf(rectF.left));
                jSONArray2.put(Float.valueOf(rectF.top));
                jSONArray2.put(Float.valueOf(rectF.right));
                jSONArray2.put(Float.valueOf(rectF.bottom));
                jSONObject2.put("rect", jSONArray2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("maskrects", jSONArray);
        } catch (Exception e) {
            it1.b(e, new StringBuilder("toJson error="), "MaskRectList");
        }
        return jSONObject.toString(0);
    }

    public String toString() {
        return irl.a(new StringBuilder("MaskRectList(rectList="), this.f3178a, ')');
    }
}
