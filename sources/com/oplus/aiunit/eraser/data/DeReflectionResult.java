package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.onb;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class DeReflectionResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1668a;
    public Bitmap b;
    public int c = -1;
    public int d = -1;
    public String e;
    public String f;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x007e A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:6:0x003f, B:8:0x0047, B:12:0x0051, B:17:0x005b, B:19:0x006e, B:24:0x0078, B:26:0x007e, B:28:0x0085, B:30:0x0098, B:33:0x00a4, B:36:0x00b0, B:38:0x00b6, B:40:0x00bc), top: B:49:0x003f, outer: #1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0098 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:6:0x003f, B:8:0x0047, B:12:0x0051, B:17:0x005b, B:19:0x006e, B:24:0x0078, B:26:0x007e, B:28:0x0085, B:30:0x0098, B:33:0x00a4, B:36:0x00b0, B:38:0x00b6, B:40:0x00bc), top: B:49:0x003f, outer: #1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00a1  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00a4 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:6:0x003f, B:8:0x0047, B:12:0x0051, B:17:0x005b, B:19:0x006e, B:24:0x0078, B:26:0x007e, B:28:0x0085, B:30:0x0098, B:33:0x00a4, B:36:0x00b0, B:38:0x00b6, B:40:0x00bc), top: B:49:0x003f, outer: #1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00ad  */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.eraser.data.DeReflectionResult fromJson(int r14, java.lang.String r15) {
            /*
            // Method dump skipped, instructions count: 319
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.data.DeReflectionResult.Companion.fromJson(int, java.lang.String):com.oplus.aiunit.eraser.data.DeReflectionResult");
        }
    }

    @JvmStatic
    public static final DeReflectionResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.f1668a;
    }

    public final int getCode() {
        return this.c;
    }

    public final String getJsonStr() {
        return this.f;
    }

    public final Bitmap getMaskBitmap() {
        return this.b;
    }

    public final String getMsg() {
        return this.e;
    }

    public final int getSpecificCode() {
        return this.d;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f1668a = bitmap;
    }

    public final void setCode(int i) {
        this.c = i;
    }

    public final void setJsonStr(String str) {
        this.f = str;
    }

    public final void setMaskBitmap(Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setMsg(String str) {
        this.e = str;
    }

    public final void setSpecificCode(int i) {
        this.d = i;
    }

    public String toString() {
        String str = this.f;
        if (str == null) {
            return onb.a("DeReflectionResult(code = ", this.c, ")");
        }
        return str;
    }
}
