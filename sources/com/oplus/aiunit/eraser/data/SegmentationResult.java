package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.onb;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class SegmentationResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1680a;
    public int b = -1;
    public int c = -1;
    public String d;
    public SegmentData e;
    public String f;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Type inference failed for: r13v0, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r14v2, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 3 */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.eraser.data.SegmentationResult fromJson(int r17, java.lang.String r18) {
            /*
            // Method dump skipped, instructions count: 329
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.data.SegmentationResult.Companion.fromJson(int, java.lang.String):com.oplus.aiunit.eraser.data.SegmentationResult");
        }
    }

    @JvmStatic
    public static final SegmentationResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.f1680a;
    }

    public final int getCode() {
        return this.b;
    }

    public final SegmentData getData() {
        return this.e;
    }

    public final String getJsonStr() {
        return this.f;
    }

    public final String getMsg() {
        return this.d;
    }

    public final int getSpecificCode() {
        return this.c;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f1680a = bitmap;
    }

    public final void setCode(int i) {
        this.b = i;
    }

    public final void setData(SegmentData segmentData) {
        this.e = segmentData;
    }

    public final void setJsonStr(String str) {
        this.f = str;
    }

    public final void setMsg(String str) {
        this.d = str;
    }

    public final void setSpecificCode(int i) {
        this.c = i;
    }

    public String toString() {
        String str = this.f;
        if (str == null) {
            return onb.a("SegmentationResult(code = ", this.b, ")");
        }
        return str;
    }
}
