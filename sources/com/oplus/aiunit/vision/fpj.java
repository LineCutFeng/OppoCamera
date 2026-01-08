package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsARFaceContext;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareJpgPngService.kt */
/* loaded from: classes8.dex */
public final class fpj extends loj {

    /* compiled from: SecurityShareJpgPngService.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isOlivePhoto;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isOlivePhoto = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[buildOplusExifTagList] isOlivePhoto=" + this.$isOlivePhoto;
        }
    }

    /* compiled from: SecurityShareJpgPngService.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lh0.a(System.currentTimeMillis(), this.$time, new StringBuilder("writeCacheFile cost time = "), " ms");
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x006d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x012a  */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // com.oplus.aiunit.vision.hla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d(com.oplus.aiunit.vision.qlc r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 302
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fpj.d(com.oplus.aiunit.vision.qlc, boolean):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.moj, com.oplus.aiunit.vision.hla
    public final boolean e(String str, List list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "cacheFilePath");
        Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
        return l(str, list, z, z2);
    }

    @Override // com.oplus.aiunit.vision.moj
    public final List<Long> g(qlc qlc) {
        List<Long> list;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        boolean r = vlc.r(qlc);
        if (r) {
            list = CollectionsKt.listOf(Long.valueOf((long) NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS));
        } else {
            list = CollectionsKt.emptyList();
        }
        kg8.c("SecurityShareJpgPngService", 3, new a(r));
        return list;
    }
}
