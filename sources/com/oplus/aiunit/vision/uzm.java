package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelFileExtendOperator.kt */
@SourceDebugExtension({"SMAP\nTravelFileExtendOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelFileExtendOperator.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelFileExtendOperator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,121:1\n1855#2,2:122\n1855#2,2:124\n1639#3,6:126\n1747#3,6:132\n3801#3:138\n4317#3,2:139\n*S KotlinDebug\n*F\n+ 1 TravelFileExtendOperator.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelFileExtendOperator\n*L\n41#1:122,2\n70#1:124,2\n100#1:126,6\n101#1:132,6\n105#1:138\n105#1:139,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uzm {

    /* compiled from: TravelFileExtendOperator.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @SerializedName("travelName")

        /* renamed from: a  reason: collision with root package name */
        private final String f11045a;
        @SerializedName("travelId")
        private final String b;

        public a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "travelName");
            Intrinsics.checkNotNullParameter(str2, "travelId");
            this.f11045a = str;
            this.b = str2;
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.f11045a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11045a, aVar.f11045a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f11045a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TravelInfo(travelName=");
            sb.append(this.f11045a);
            sb.append(", travelId=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [T, com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r18, java.lang.String r19, java.util.List r20) {
        /*
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "travelName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long r4 = java.lang.System.currentTimeMillis()
            r0 = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r6 = r0.iterator()
        L_0x0021:
            boolean r0 = r6.hasNext()
            r7 = 3
            java.lang.String r8 = "TravelFileExtendOperator"
            if (r0 == 0) goto L_0x00c3
            java.lang.Object r0 = r6.next()
            com.oplus.aiunit.vision.zzm r0 = (com.oplus.aiunit.vision.zzm) r0
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            r10 = 0
            kotlin.Result$Companion r11 = kotlin.Result.Companion     // Catch: all -> 0x009e
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r11 = new com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer     // Catch: all -> 0x009e
            r11.<init>()     // Catch: all -> 0x009e
            java.lang.String r12 = r0.f     // Catch: all -> 0x009e
            java.lang.String r13 = "mFilePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)     // Catch: all -> 0x009e
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r13 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ_AND_WRITE     // Catch: all -> 0x009e
            r14 = -1
            boolean r12 = com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt.setDataSource(r11, r1, r12, r14, r13)     // Catch: all -> 0x009e
            r9.element = r11     // Catch: all -> 0x009e
            if (r12 == 0) goto L_0x0097
            com.oplus.aiunit.vision.uzm$a r11 = new com.oplus.aiunit.vision.uzm$a     // Catch: all -> 0x009e
            java.lang.String r0 = r0.r     // Catch: all -> 0x009e
            r11.<init>(r2, r0)     // Catch: all -> 0x009e
            T r0 = r9.element     // Catch: all -> 0x009e
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r0 = (com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer) r0     // Catch: all -> 0x009e
            if (r0 == 0) goto L_0x0061
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer$Editor r0 = r0.editor()     // Catch: all -> 0x009e
            goto L_0x0062
        L_0x0061:
            r0 = r10
        L_0x0062:
            if (r0 == 0) goto L_0x008a
            java.lang.String r13 = "travel.info"
            java.lang.String r11 = com.oplus.aiunit.vision.ydb.h(r11)     // Catch: all -> 0x009e
            java.lang.String r12 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: all -> 0x009e
            java.nio.charset.Charset r12 = kotlin.text.Charsets.UTF_8     // Catch: all -> 0x009e
            byte[] r11 = r11.getBytes(r12)     // Catch: all -> 0x009e
            java.lang.String r12 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: all -> 0x009e
            r12 = 0
            byte[] r14 = kotlin.collections.ArraysKt.plus(r11, r12)     // Catch: all -> 0x009e
            r15 = 0
            r16 = 4
            r17 = 0
            r12 = r0
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer.Editor.addExtensionData$default(r12, r13, r14, r15, r16, r17)     // Catch: all -> 0x009e
        L_0x008a:
            if (r0 == 0) goto L_0x0092
            java.lang.String r11 = "wtmk"
            r0.setTag(r11)     // Catch: all -> 0x009e
        L_0x0092:
            if (r0 == 0) goto L_0x0097
            r0.commit()     // Catch: all -> 0x009e
        L_0x0097:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009e
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x009e
            goto L_0x00a9
        L_0x009e:
            r0 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00a9:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00b8
            com.oplus.aiunit.vision.xzm r11 = new com.oplus.aiunit.vision.xzm
            r11.<init>(r0)
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r8, r7, r10, r11, r0)
        L_0x00b8:
            T r0 = r9.element
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r0 = (com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer) r0
            if (r0 == 0) goto L_0x0021
            r0.close()
            goto L_0x0021
        L_0x00c3:
            com.oplus.aiunit.vision.yzm r0 = new com.oplus.aiunit.vision.yzm
            r0.<init>(r3, r4)
            com.oplus.aiunit.vision.kg8.c(r8, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uzm.a(android.content.Context, java.lang.String, java.util.List):void");
    }
}
