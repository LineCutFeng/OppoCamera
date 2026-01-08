package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class PreProcessResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1677a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public int[] e;
    public String f = "";

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int[] fromJson(String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            AILog.d("PreProcessResult", "fromJson jsonStr = " + str);
            try {
                JSONArray optJSONArray = new JSONObject(str).optJSONArray("coords");
                if (optJSONArray == null) {
                    return null;
                }
                int length = optJSONArray.length();
                int[] iArr = new int[length];
                for (int i = 0; i < length; i++) {
                    Object obj = optJSONArray.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i] = ((Integer) obj).intValue();
                }
                return iArr;
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("PreProcessResult", "fromJson err. " + message);
                return null;
            }
        }
    }

    public PreProcessResult(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, int[] iArr) {
        Intrinsics.checkNotNullParameter(bitmap, "img512");
        Intrinsics.checkNotNullParameter(bitmap2, "mask512");
        this.f1677a = bitmap;
        this.b = bitmap2;
        this.c = bitmap3;
        this.d = bitmap4;
        this.e = iArr;
    }

    @JvmStatic
    public static final int[] fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int[] getCoords() {
        return this.e;
    }

    public final Bitmap getCrop() {
        return this.c;
    }

    public final Bitmap getImg512() {
        return this.f1677a;
    }

    public final String getJsonStr() {
        return this.f;
    }

    public final Bitmap getMask512() {
        return this.b;
    }

    public final Bitmap getSegMask512() {
        return this.d;
    }

    public final void setCoords(int[] iArr) {
        this.e = iArr;
    }

    public final void setCrop(Bitmap bitmap) {
        this.c = bitmap;
    }

    public final void setImg512(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.f1677a = bitmap;
    }

    public final void setJsonStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final void setMask512(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.b = bitmap;
    }

    public final void setSegMask512(Bitmap bitmap) {
        this.d = bitmap;
    }

    public String toString() {
        return this.f;
    }
}
