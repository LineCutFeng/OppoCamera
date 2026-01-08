package com.oplus.aiunit.vision;

import android.graphics.Point;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.client.MaskContOurClient;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContourClient.kt */
@SourceDebugExtension({"SMAP\nContourClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContourClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/ContourClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,96:1\n1#2:97\n17#3,6:98\n*S KotlinDebug\n*F\n+ 1 ContourClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/ContourClient\n*L\n76#1:98,6\n*E\n"})
/* loaded from: classes10.dex */
public final class bu4 {

    /* renamed from: a  reason: collision with root package name */
    public MaskContOurClient f2523a;

    /* compiled from: ContourClient.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("maskContourPointList")

        /* renamed from: a  reason: collision with root package name */
        private final List<List<Point>> f2524a;

        public final List<List<Point>> a() {
            return this.f2524a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f2524a, ((a) obj).f2524a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            List<List<Point>> list = this.f2524a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return irl.a(new StringBuilder("ContourPoints(maskContourPointList="), this.f2524a, ')');
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006d, code lost:
        if (r10 == null) goto L_0x006f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List a(com.oplus.aiunit.vision.bu4 r9, android.graphics.Bitmap r10, int r11, int r12) {
        /*
            r9.getClass()
            java.lang.String r0 = "[detectContour] parse jsonResult error, jsonResult:"
            java.lang.String r1 = "[detectContour] cost time:"
            java.lang.String r2 = "detectBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            com.oplus.aiunit.vision.client.MaskContOurClient r9 = r9.f2523a
            r2 = 0
            java.lang.String r3 = "ContourClient"
            if (r9 != 0) goto L_0x001e
            java.lang.String r9 = "[detectContour] contourDetector is null, check whether init() is called"
            com.oplus.aiunit.vision.kg8.o(r3, r9, r2)
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x00a0
        L_0x001e:
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x007d
            long r4 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x007d
            android.graphics.Bitmap$Config r6 = r10.getConfig()     // Catch: all -> 0x007d
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ALPHA_8     // Catch: all -> 0x007d
            r8 = 0
            if (r6 != r7) goto L_0x002e
            goto L_0x0032
        L_0x002e:
            android.graphics.Bitmap r10 = r10.copy(r7, r8)     // Catch: all -> 0x007d
        L_0x0032:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: all -> 0x007d
            java.lang.String r9 = r9.process(r10, r11, r12, r8)     // Catch: all -> 0x007d
            if (r9 == 0) goto L_0x006f
            java.util.List r10 = b(r9)     // Catch: all -> 0x007d
            if (r10 == 0) goto L_0x0062
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: all -> 0x007d
            r9.<init>(r1)     // Catch: all -> 0x007d
            long r11 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x007d
            long r11 = r11 - r4
            r9.append(r11)     // Catch: all -> 0x007d
            java.lang.String r11 = "ms, size:"
            r9.append(r11)     // Catch: all -> 0x007d
            int r11 = r10.size()     // Catch: all -> 0x007d
            r9.append(r11)     // Catch: all -> 0x007d
            java.lang.String r9 = r9.toString()     // Catch: all -> 0x007d
            com.oplus.aiunit.vision.kg8.e(r3, r9, r2)     // Catch: all -> 0x007d
            goto L_0x006d
        L_0x0062:
            java.lang.String r9 = r0.concat(r9)     // Catch: all -> 0x007d
            com.oplus.aiunit.vision.kg8.o(r3, r9, r2)     // Catch: all -> 0x007d
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x007d
        L_0x006d:
            if (r10 != 0) goto L_0x0078
        L_0x006f:
            java.lang.String r9 = "[detectContour] detector error, result is null"
            com.oplus.aiunit.vision.kg8.o(r3, r9, r2)     // Catch: all -> 0x007d
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x007d
        L_0x0078:
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x007d
            goto L_0x0088
        L_0x007d:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x0088:
            java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r10 == 0) goto L_0x0093
            java.lang.String r11 = "[detectContour] error"
            com.oplus.aiunit.vision.kg8.o(r3, r11, r10)
        L_0x0093:
            java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r10 != 0) goto L_0x009a
            goto L_0x009e
        L_0x009a:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L_0x009e:
            java.util.List r9 = (java.util.List) r9
        L_0x00a0:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bu4.a(com.oplus.aiunit.vision.bu4, android.graphics.Bitmap, int, int):java.util.List");
    }

    public static List b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        List<List<Point>> a2 = ((a) ydb.f12510a.fromJson((Reader) new StringReader(str), (Class<Object>) a.class)).a();
        kg8.e("ContourClient", lp6.a("[parseContourJson] cost time ", System.currentTimeMillis() - currentTimeMillis, " ms"), null);
        return a2;
    }
}
