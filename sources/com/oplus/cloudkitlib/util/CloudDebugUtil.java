package com.oplus.cloudkitlib.util;

import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j31;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudDebugUtil.kt */
@SourceDebugExtension({"SMAP\nCloudDebugUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudDebugUtil.kt\ncom/oplus/cloudkitlib/util/CloudDebugUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,313:1\n1855#2,2:314\n*S KotlinDebug\n*F\n+ 1 CloudDebugUtil.kt\ncom/oplus/cloudkitlib/util/CloudDebugUtil\n*L\n226#1:314,2\n*E\n"})
/* loaded from: classes7.dex */
public final class CloudDebugUtil {

    /* compiled from: CloudDebugUtil.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/cloudkitlib/util/CloudDebugUtil$DebugInterruptStage;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "MEDIA_FILE_RECOVERY", "MEDIA_FILE_BACKUP", "ALBUM_RECOVERY", "ALBUM_BACKUP", "FILE_UPLOAD", "FILE_DOWNLOAD_THUMB", "FILE_DOWNLOAD_COMPRESS", "FILE_DOWNLOAD_ORIGIN", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class DebugInterruptStage extends Enum<DebugInterruptStage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DebugInterruptStage[] $VALUES;
        public static final DebugInterruptStage ALBUM_BACKUP;
        public static final DebugInterruptStage ALBUM_RECOVERY;
        public static final DebugInterruptStage FILE_DOWNLOAD_COMPRESS;
        public static final DebugInterruptStage FILE_DOWNLOAD_ORIGIN;
        public static final DebugInterruptStage FILE_DOWNLOAD_THUMB;
        public static final DebugInterruptStage FILE_UPLOAD;
        public static final DebugInterruptStage MEDIA_FILE_BACKUP;
        public static final DebugInterruptStage MEDIA_FILE_RECOVERY;
        private final int code;

        private static final /* synthetic */ DebugInterruptStage[] $values() {
            return new DebugInterruptStage[]{MEDIA_FILE_RECOVERY, MEDIA_FILE_BACKUP, ALBUM_RECOVERY, ALBUM_BACKUP, FILE_UPLOAD, FILE_DOWNLOAD_THUMB, FILE_DOWNLOAD_COMPRESS, FILE_DOWNLOAD_ORIGIN};
        }

        static {
            DebugInterruptStage debugInterruptStage = new DebugInterruptStage("MEDIA_FILE_RECOVERY", 0, 1);
            MEDIA_FILE_RECOVERY = debugInterruptStage;
            DebugInterruptStage debugInterruptStage2 = new DebugInterruptStage("MEDIA_FILE_BACKUP", 1, debugInterruptStage.code << 1);
            MEDIA_FILE_BACKUP = debugInterruptStage2;
            DebugInterruptStage debugInterruptStage3 = new DebugInterruptStage("ALBUM_RECOVERY", 2, debugInterruptStage2.code << 1);
            ALBUM_RECOVERY = debugInterruptStage3;
            DebugInterruptStage debugInterruptStage4 = new DebugInterruptStage("ALBUM_BACKUP", 3, debugInterruptStage3.code << 1);
            ALBUM_BACKUP = debugInterruptStage4;
            DebugInterruptStage debugInterruptStage5 = new DebugInterruptStage("FILE_UPLOAD", 4, debugInterruptStage4.code << 1);
            FILE_UPLOAD = debugInterruptStage5;
            DebugInterruptStage debugInterruptStage6 = new DebugInterruptStage("FILE_DOWNLOAD_THUMB", 5, debugInterruptStage5.code << 1);
            FILE_DOWNLOAD_THUMB = debugInterruptStage6;
            DebugInterruptStage debugInterruptStage7 = new DebugInterruptStage("FILE_DOWNLOAD_COMPRESS", 6, debugInterruptStage6.code << 1);
            FILE_DOWNLOAD_COMPRESS = debugInterruptStage7;
            FILE_DOWNLOAD_ORIGIN = new DebugInterruptStage("FILE_DOWNLOAD_ORIGIN", 7, debugInterruptStage7.code << 1);
            DebugInterruptStage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DebugInterruptStage(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<DebugInterruptStage> getEntries() {
            return $ENTRIES;
        }

        public static DebugInterruptStage valueOf(String str) {
            return (DebugInterruptStage) Enum.valueOf(DebugInterruptStage.class, str);
        }

        public static DebugInterruptStage[] values() {
            return (DebugInterruptStage[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* compiled from: CloudDebugUtil.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/cloudkitlib/util/CloudDebugUtil$DebugStage;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "MEDIA_FILE_RECOVERY", "MEDIA_FILE_BACKUP", "ALBUM_RECOVERY", "ALBUM_BACKUP", "FILE_UPLOAD", "FILE_DOWNLOAD_THUMB", "FILE_DOWNLOAD_COMPRESS", "FILE_DOWNLOAD_ORIGIN", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class DebugStage extends Enum<DebugStage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DebugStage[] $VALUES;
        public static final DebugStage ALBUM_BACKUP;
        public static final DebugStage ALBUM_RECOVERY;
        public static final DebugStage FILE_DOWNLOAD_COMPRESS;
        public static final DebugStage FILE_DOWNLOAD_ORIGIN;
        public static final DebugStage FILE_DOWNLOAD_THUMB;
        public static final DebugStage FILE_UPLOAD;
        public static final DebugStage MEDIA_FILE_BACKUP;
        public static final DebugStage MEDIA_FILE_RECOVERY;
        private final int code;

        private static final /* synthetic */ DebugStage[] $values() {
            return new DebugStage[]{MEDIA_FILE_RECOVERY, MEDIA_FILE_BACKUP, ALBUM_RECOVERY, ALBUM_BACKUP, FILE_UPLOAD, FILE_DOWNLOAD_THUMB, FILE_DOWNLOAD_COMPRESS, FILE_DOWNLOAD_ORIGIN};
        }

        static {
            DebugStage debugStage = new DebugStage("MEDIA_FILE_RECOVERY", 0, 1);
            MEDIA_FILE_RECOVERY = debugStage;
            DebugStage debugStage2 = new DebugStage("MEDIA_FILE_BACKUP", 1, debugStage.code << 1);
            MEDIA_FILE_BACKUP = debugStage2;
            DebugStage debugStage3 = new DebugStage("ALBUM_RECOVERY", 2, debugStage2.code << 1);
            ALBUM_RECOVERY = debugStage3;
            DebugStage debugStage4 = new DebugStage("ALBUM_BACKUP", 3, debugStage3.code << 1);
            ALBUM_BACKUP = debugStage4;
            DebugStage debugStage5 = new DebugStage("FILE_UPLOAD", 4, debugStage4.code << 1);
            FILE_UPLOAD = debugStage5;
            DebugStage debugStage6 = new DebugStage("FILE_DOWNLOAD_THUMB", 5, debugStage5.code << 1);
            FILE_DOWNLOAD_THUMB = debugStage6;
            DebugStage debugStage7 = new DebugStage("FILE_DOWNLOAD_COMPRESS", 6, debugStage6.code << 1);
            FILE_DOWNLOAD_COMPRESS = debugStage7;
            FILE_DOWNLOAD_ORIGIN = new DebugStage("FILE_DOWNLOAD_ORIGIN", 7, debugStage7.code << 1);
            DebugStage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DebugStage(String str, int i, int i2) {
            this.code = i2;
        }

        public static EnumEntries<DebugStage> getEntries() {
            return $ENTRIES;
        }

        public static DebugStage valueOf(String str) {
            return (DebugStage) Enum.valueOf(DebugStage.class, str);
        }

        public static DebugStage[] values() {
            return (DebugStage[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.cloudkitlib.util.CloudDebugUtil.DebugStage r5, com.oplus.aiunit.vision.lnl r6) {
        /*
            java.lang.String r0 = "stage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "checkDebugResult, stage="
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ", result="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CloudDebugUtil"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            r3 = 0
            if (r0 != 0) goto L_0x002c
            goto L_0x0058
        L_0x002c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "isDebugCurrentStage, stage="
            r0.<init>(r4)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            if (r0 == 0) goto L_0x004e
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.L
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L_0x004f
        L_0x004e:
            r0 = r3
        L_0x004f:
            int r4 = r5.getCode()
            r0 = r0 & r4
            if (r0 <= 0) goto L_0x0058
            r0 = 1
            goto L_0x0059
        L_0x0058:
            r0 = r3
        L_0x0059:
            if (r0 == 0) goto L_0x0072
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "checkDebugResult, isDebugCurrentStage stage="
            r0.<init>(r4)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r1, r5, r2)
            r6.b = r3
            r5 = 1000(0x3e8, float:1.401E-42)
            r6.c = r5
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.util.CloudDebugUtil.a(com.oplus.cloudkitlib.util.CloudDebugUtil$DebugStage, com.oplus.aiunit.vision.lnl):void");
    }

    @JvmStatic
    public static final void b(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        new Thread(new j31(runnable, 2)).start();
    }

    @JvmStatic
    public static final Integer c(EnvConfig envConfig) {
        Intrinsics.checkNotNullParameter(envConfig, "envConfig");
        if (envConfig != EnvConfig.PROCESS_TEST) {
            return null;
        }
        String e = fo7.e("debug.cloudkit.types");
        if3.b("getDebugType ", e, "CloudDebugUtil", null);
        if (e == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(e));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @JvmStatic
    public static final boolean d(EnvConfig envConfig, int i) {
        Integer c;
        Intrinsics.checkNotNullParameter(envConfig, "envConfig");
        if (envConfig == EnvConfig.PROCESS_TEST && (c = c(envConfig)) != null && c.intValue() == i) {
            return true;
        }
        return false;
    }
}
