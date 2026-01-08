package com.oplus.aiunit.vision;

import java.io.FileDescriptor;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OriginalExtractMetadataParser.kt */
@SourceDebugExtension({"SMAP\nOriginalExtractMetadataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OriginalExtractMetadataParser.kt\ncom/oplus/gallery/business_lib/model/data/metadata/OriginalExtractMetadataParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1855#2,2:98\n*S KotlinDebug\n*F\n+ 1 OriginalExtractMetadataParser.kt\ncom/oplus/gallery/business_lib/model/data/metadata/OriginalExtractMetadataParser\n*L\n50#1:98,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rke extends mzc {

    /* renamed from: a  reason: collision with root package name */
    public final FileDescriptor f9521a;
    public final Pair<Long, Long> b;

    /* compiled from: OriginalExtractMetadataParser.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMetadata, failed! e=";
        }
    }

    public rke(FileDescriptor fileDescriptor, Pair<Long, Long> pair) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        this.f9521a = fileDescriptor;
        this.b = pair;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
        r0 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0036, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual("video/hevc", r5) == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0038, code lost:
        r1 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Pair c(android.media.MediaExtractor r7) {
        /*
            r0 = 0
            r1 = -1
            int r2 = r7.getTrackCount()     // Catch: Exception -> 0x0041
            r3 = 0
        L_0x0007:
            if (r3 >= r2) goto L_0x004b
            android.media.MediaFormat r4 = r7.getTrackFormat(r3)     // Catch: Exception -> 0x0041
            java.lang.String r5 = "getTrackFormat(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: Exception -> 0x0041
            java.lang.String r5 = "mime"
            java.lang.String r6 = ""
            java.lang.String r5 = r4.getString(r5, r6)     // Catch: Exception -> 0x0041
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: Exception -> 0x0041
            java.lang.String r6 = "profile"
            int r4 = r4.getInteger(r6, r1)     // Catch: Exception -> 0x0041
            java.lang.String r6 = "video/"
            boolean r6 = kotlin.text.StringsKt.K(r5, r6)     // Catch: Exception -> 0x0041
            if (r6 == 0) goto L_0x003e
            java.lang.String r7 = "video/hevc"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)     // Catch: Exception -> 0x003b
            if (r7 == 0) goto L_0x0039
            r1 = r4
        L_0x0039:
            r0 = r5
            goto L_0x004b
        L_0x003b:
            r7 = move-exception
            r0 = r5
            goto L_0x0042
        L_0x003e:
            int r3 = r3 + 1
            goto L_0x0007
        L_0x0041:
            r7 = move-exception
        L_0x0042:
            java.lang.String r2 = "parse, failed!"
            java.lang.String r3 = "OriginalExtractMetadataParser"
            r4 = 3
            com.oplus.aiunit.vision.kg8.l(r3, r4, r2, r7)
        L_0x004b:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7.<init>(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rke.c(android.media.MediaExtractor):kotlin.Pair");
    }

    @Override // com.oplus.aiunit.vision.mzc
    public final List<Integer> a() {
        return CollectionsKt.listOf((Object[]) new Integer[]{7, 3});
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0087 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r11v3. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.mzc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.Integer, java.lang.Object> b(java.util.List<java.lang.Integer> r11) {
        /*
            r10 = this;
            java.lang.String r0 = "metadataKeyList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L_0x0010
            java.util.Map r10 = kotlin.collections.MapsKt.emptyMap()
            return r10
        L_0x0010:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1 = 3
            r2 = 0
            android.media.MediaExtractor r9 = new android.media.MediaExtractor     // Catch: Exception -> 0x0087, all -> 0x0085
            r9.<init>()     // Catch: Exception -> 0x0087, all -> 0x0085
            kotlin.Pair<java.lang.Long, java.lang.Long> r2 = r10.b
            if (r2 != 0) goto L_0x0026
            java.io.FileDescriptor r10 = r10.f9521a     // Catch: Exception -> 0x0082, all -> 0x0080
            r9.setDataSource(r10)     // Catch: Exception -> 0x0082, all -> 0x0080
            goto L_0x0040
        L_0x0026:
            java.io.FileDescriptor r4 = r10.f9521a     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Object r10 = r2.getFirst()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: Exception -> 0x0082, all -> 0x0080
            long r5 = r10.longValue()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Object r10 = r2.getSecond()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: Exception -> 0x0082, all -> 0x0080
            long r7 = r10.longValue()     // Catch: Exception -> 0x0082, all -> 0x0080
            r3 = r9
            r3.setDataSource(r4, r5, r7)     // Catch: Exception -> 0x0082, all -> 0x0080
        L_0x0040:
            kotlin.Pair r10 = c(r9)     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Object r2 = r10.component1()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.String r2 = (java.lang.String) r2     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Object r10 = r10.component2()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: Exception -> 0x0082, all -> 0x0080
            java.util.Iterator r11 = r11.iterator()     // Catch: Exception -> 0x0082, all -> 0x0080
        L_0x0056:
            boolean r3 = r11.hasNext()     // Catch: Exception -> 0x0082, all -> 0x0080
            if (r3 == 0) goto L_0x007c
            java.lang.Object r3 = r11.next()     // Catch: Exception -> 0x0082, all -> 0x0080
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: Exception -> 0x0082, all -> 0x0080
            int r3 = r3.intValue()     // Catch: Exception -> 0x0082, all -> 0x0080
            if (r3 == r1) goto L_0x0074
            r4 = 7
            if (r3 == r4) goto L_0x006c
            goto L_0x0056
        L_0x006c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch: Exception -> 0x0082, all -> 0x0080
            r0.put(r3, r2)     // Catch: Exception -> 0x0082, all -> 0x0080
            goto L_0x0056
        L_0x0074:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x0082, all -> 0x0080
            r0.put(r3, r10)     // Catch: Exception -> 0x0082, all -> 0x0080
            goto L_0x0056
        L_0x007c:
            r9.release()
            goto L_0x0094
        L_0x0080:
            r10 = move-exception
            goto L_0x0096
        L_0x0082:
            r10 = move-exception
            r2 = r9
            goto L_0x0088
        L_0x0085:
            r10 = move-exception
            goto L_0x0095
        L_0x0087:
            r10 = move-exception
        L_0x0088:
            java.lang.String r11 = "OriginalExtractMetadataParser"
            com.oplus.aiunit.vision.rke$a r3 = com.oplus.aiunit.vision.rke.a.INSTANCE     // Catch: all -> 0x0085
            com.oplus.aiunit.vision.kg8.m(r11, r1, r10, r3)     // Catch: all -> 0x0085
            if (r2 == 0) goto L_0x0094
            r2.release()
        L_0x0094:
            return r0
        L_0x0095:
            r9 = r2
        L_0x0096:
            if (r9 == 0) goto L_0x009b
            r9.release()
        L_0x009b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rke.b(java.util.List):java.util.Map");
    }
}
