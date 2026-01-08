package com.oplus.aiunit.ocr.data;

import android.graphics.RectF;
import com.oplus.aiunit.core.utils.AILog;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MaskRect.kt */
@SourceDebugExtension({"SMAP\nMaskRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/ocr/data/MaskRectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1855#2,2:42\n*S KotlinDebug\n*F\n+ 1 MaskRect.kt\ncom/oplus/aiunit/ocr/data/MaskRectList\n*L\n24#1:42,2\n*E\n"})
/* loaded from: classes7.dex */
public final class MaskRectList {
    public static final Companion Companion = new Companion(null);
    private static final String MASK_RECTS_KEY = "maskrects";
    private static final String RECT_KEY = "rect";
    private static final String TAG = "MaskRectList";
    private final List<RectF> rectList;

    /* compiled from: MaskRect.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends android.graphics.RectF> */
    /* JADX WARN: Multi-variable type inference failed */
    public MaskRectList(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "rectList");
        this.rectList = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.ocr.data.MaskRectList */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaskRectList copy$default(MaskRectList maskRectList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = maskRectList.rectList;
        }
        return maskRectList.copy(list);
    }

    public final List<RectF> component1() {
        return this.rectList;
    }

    public final MaskRectList copy(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "rectList");
        return new MaskRectList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof MaskRectList) && Intrinsics.areEqual(this.rectList, ((MaskRectList) obj).rectList)) {
            return true;
        }
        return false;
    }

    public final List<RectF> getRectList() {
        return this.rectList;
    }

    public int hashCode() {
        return this.rectList.hashCode();
    }

    public final String toJson() {
        if (this.rectList.isEmpty()) {
            AILog.d(TAG, "toJson rectList is empty");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (RectF rectF : this.rectList) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(Float.valueOf(rectF.left));
                jSONArray2.put(Float.valueOf(rectF.top));
                jSONArray2.put(Float.valueOf(rectF.right));
                jSONArray2.put(Float.valueOf(rectF.bottom));
                jSONObject2.put(RECT_KEY, jSONArray2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put(MASK_RECTS_KEY, jSONArray);
        } catch (Exception e) {
            String message = e.getMessage();
            AILog.e(TAG, "toJson error=" + message);
        }
        return jSONObject.toString(0);
    }

    public String toString() {
        List<RectF> list = this.rectList;
        return "MaskRectList(rectList=" + list + ")";
    }
}
