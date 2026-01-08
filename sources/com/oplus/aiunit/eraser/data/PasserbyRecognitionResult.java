package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class PasserbyRecognitionResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1675a;
    public int[] b;
    public int[] c;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r6v1, types: [T, java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 2 */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.eraser.data.PasserbyRecognitionResult fromJson(int r10, java.lang.String r11) {
            /*
                r9 = this;
                java.lang.String r9 = "PasserbyRecognitionResult"
                java.lang.String r0 = "jsonStr = "
                java.lang.String r1 = "jsonStr"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
                r1 = 0
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x00a8
                r2.<init>(r0)     // Catch: Exception -> 0x00a8
                r2.append(r11)     // Catch: Exception -> 0x00a8
                java.lang.String r0 = r2.toString()     // Catch: Exception -> 0x00a8
                com.oplus.aiunit.core.utils.AILog.d(r9, r0)     // Catch: Exception -> 0x00a8
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: Exception -> 0x00a8
                r0.<init>(r11)     // Catch: Exception -> 0x00a8
                java.lang.String r11 = "passerById"
                org.json.JSONArray r11 = r0.optJSONArray(r11)     // Catch: Exception -> 0x00a8
                java.lang.String r2 = "passerByInfo"
                org.json.JSONArray r0 = r0.optJSONArray(r2)     // Catch: Exception -> 0x00a8
                kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: Exception -> 0x00a8
                r2.<init>()     // Catch: Exception -> 0x00a8
                java.lang.String r3 = "null cannot be cast to non-null type kotlin.Int"
                r4 = 0
                if (r11 == 0) goto L_0x0059
                int r5 = r11.length()     // Catch: Exception -> 0x00a8
                java.util.ArrayList r6 = new java.util.ArrayList     // Catch: Exception -> 0x00a8
                r6.<init>(r5)     // Catch: Exception -> 0x00a8
                r7 = r4
            L_0x003e:
                if (r7 >= r5) goto L_0x0057
                java.lang.Object r8 = r11.get(r7)     // Catch: Exception -> 0x00a8
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r3)     // Catch: Exception -> 0x00a8
                java.lang.Integer r8 = (java.lang.Integer) r8     // Catch: Exception -> 0x00a8
                int r8 = r8.intValue()     // Catch: Exception -> 0x00a8
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: Exception -> 0x00a8
                r6.add(r8)     // Catch: Exception -> 0x00a8
                int r7 = r7 + 1
                goto L_0x003e
            L_0x0057:
                r2.element = r6     // Catch: Exception -> 0x00a8
            L_0x0059:
                kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: Exception -> 0x00a8
                r11.<init>()     // Catch: Exception -> 0x00a8
                if (r0 == 0) goto L_0x0084
                int r5 = r0.length()     // Catch: Exception -> 0x00a8
                java.util.ArrayList r6 = new java.util.ArrayList     // Catch: Exception -> 0x00a8
                r6.<init>(r5)     // Catch: Exception -> 0x00a8
            L_0x0069:
                if (r4 >= r5) goto L_0x0082
                java.lang.Object r7 = r0.get(r4)     // Catch: Exception -> 0x00a8
                kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r3)     // Catch: Exception -> 0x00a8
                java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: Exception -> 0x00a8
                int r7 = r7.intValue()     // Catch: Exception -> 0x00a8
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: Exception -> 0x00a8
                r6.add(r7)     // Catch: Exception -> 0x00a8
                int r4 = r4 + 1
                goto L_0x0069
            L_0x0082:
                r11.element = r6     // Catch: Exception -> 0x00a8
            L_0x0084:
                com.oplus.aiunit.eraser.data.PasserbyRecognitionResult r0 = new com.oplus.aiunit.eraser.data.PasserbyRecognitionResult     // Catch: Exception -> 0x00a8
                r0.<init>()     // Catch: Exception -> 0x00a8
                T r2 = r2.element     // Catch: Exception -> 0x00a8
                java.util.List r2 = (java.util.List) r2     // Catch: Exception -> 0x00a8
                if (r2 == 0) goto L_0x0094
                int[] r2 = kotlin.collections.CollectionsKt.toIntArray(r2)     // Catch: Exception -> 0x00a8
                goto L_0x0095
            L_0x0094:
                r2 = r1
            L_0x0095:
                r0.setPasserById(r2)     // Catch: Exception -> 0x00a8
                T r11 = r11.element     // Catch: Exception -> 0x00a8
                java.util.List r11 = (java.util.List) r11     // Catch: Exception -> 0x00a8
                if (r11 == 0) goto L_0x00a3
                int[] r11 = kotlin.collections.CollectionsKt.toIntArray(r11)     // Catch: Exception -> 0x00a8
                goto L_0x00a4
            L_0x00a3:
                r11 = r1
            L_0x00a4:
                r0.setPasserByInfo(r11)     // Catch: Exception -> 0x00a8
                return r0
            L_0x00a8:
                r11 = move-exception
                java.lang.String r11 = r11.getMessage()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "fromJson err. "
                r0.<init>(r2)
                r0.append(r11)
                java.lang.String r11 = r0.toString()
                com.oplus.aiunit.core.utils.AILog.e(r9, r11)
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r0 = "PasserbyRecognition errCode = "
                r11.<init>(r0)
                r11.append(r10)
                java.lang.String r10 = r11.toString()
                com.oplus.aiunit.core.utils.AILog.d(r9, r10)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.data.PasserbyRecognitionResult.Companion.fromJson(int, java.lang.String):com.oplus.aiunit.eraser.data.PasserbyRecognitionResult");
        }
    }

    @JvmStatic
    public static final PasserbyRecognitionResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.f1675a;
    }

    public final int[] getPasserById() {
        return this.c;
    }

    public final int[] getPasserByInfo() {
        return this.b;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f1675a = bitmap;
    }

    public final void setPasserById(int[] iArr) {
        this.c = iArr;
    }

    public final void setPasserByInfo(int[] iArr) {
        this.b = iArr;
    }

    public String toString() {
        int[] iArr = this.c;
        return "PasserbyRecognitionResult(" + iArr + ")";
    }
}
