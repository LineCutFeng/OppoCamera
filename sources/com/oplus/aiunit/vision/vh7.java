package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;

/* compiled from: ReleaseCShotHelper.kt */
@SourceDebugExtension({"SMAP\nReleaseCShotHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ExportCShotTask\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,1087:1\n18#2,4:1088\n50#2,7:1092\n*S KotlinDebug\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ExportCShotTask\n*L\n767#1:1088,4\n767#1:1092,7\n*E\n"})
/* loaded from: classes8.dex */
public abstract class vh7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final wni f11262a;
    public final List<Integer> b;
    public final List<cq1> c;
    public final boolean d;
    public final String e;
    public final HashMap<String, Long> f;
    public final String g;

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ cq1 $imageInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cq1 cq1) {
            super(0);
            this.$imageInfo = cq1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performCopyPic] copy file is error! mediaId = " + this.$imageInfo + ".mMediaId";
        }
    }

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performCopyPic] copySelectFiles, copyAndRename failed!";
        }
    }

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[ExportCShotTask#run] copySelectFiles total cost time=" + ((Object) Duration.m1465toStringimpl(this.$it));
        }
    }

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ vh7 $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vh7 vh7) {
            super(0);
            this.$this_run = vh7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[ExportCShotTask#run] failed to get cshot folder from first selected file: " + this.$this_run.e;
        }
    }

    public vh7(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFileImageInfos");
        this.f11262a = wni;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = z;
        if (arrayList2.isEmpty()) {
            str = "";
        } else {
            str = ((cq1) arrayList2.get(0)).f;
            Intrinsics.checkNotNull(str);
        }
        this.e = str;
        this.f = new HashMap<>();
        this.g = "_djquick";
    }

    public static String d(tt7 tt7) {
        hoi.f5160a.getClass();
        String a2 = hoi.a(tt7);
        String str = "_" + StringsKt.substring(String.valueOf(System.currentTimeMillis()), new IntRange(2, 9));
        int i = StringsKt__StringsKt.lastIndexOf$default(a2, ".", 0, false, 6, (Object) null);
        if (i == -1) {
            return a2;
        }
        return w07.m(i, a2, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004f, code lost:
        if (r4.f2552a == true) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.bw7 e(com.oplus.aiunit.vision.tt7 r4, com.oplus.aiunit.vision.tt7 r5, com.oplus.aiunit.vision.cq1 r6, android.content.ContentValues r7) {
        /*
            boolean r0 = r4.e()
            r1 = 3
            java.lang.String r2 = "ReleaseCShotHelper"
            r3 = 0
            if (r0 == 0) goto L_0x005c
            boolean r0 = r4.p()
            if (r0 == 0) goto L_0x0011
            goto L_0x005c
        L_0x0011:
            java.lang.String r0 = "_data"
            r7.remove(r0)
            com.oplus.aiunit.vision.bv4$a r0 = new com.oplus.aiunit.vision.bv4$a
            r0.<init>()
            r0.f2540a = r4
            r0.c = r5
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0.b = r4
            long r4 = r6.b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.d = r4
            r0.f = r7
            com.oplus.aiunit.vision.bv4 r4 = new com.oplus.aiunit.vision.bv4
            r4.<init>(r0)
            java.lang.String r5 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            com.oplus.aiunit.vision.ut7 r5 = com.oplus.aiunit.vision.ut7.j()
            android.content.Context r6 = com.oplus.aiunit.vision.zt4.f13129a
            if (r6 == 0) goto L_0x0040
            goto L_0x0046
        L_0x0040:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r6 = r3
        L_0x0046:
            com.oplus.aiunit.vision.bw7 r4 = r5.h(r6, r4)
            if (r4 == 0) goto L_0x0052
            boolean r5 = r4.f2552a
            r6 = 1
            if (r5 != r6) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r6 = 0
        L_0x0053:
            if (r6 != 0) goto L_0x005b
            com.oplus.aiunit.vision.vh7$b r5 = com.oplus.aiunit.vision.vh7.b.INSTANCE
            r6 = 4
            com.oplus.aiunit.vision.kg8.s(r2, r1, r3, r5, r6)
        L_0x005b:
            return r4
        L_0x005c:
            com.oplus.aiunit.vision.vh7$a r4 = new com.oplus.aiunit.vision.vh7$a
            r4.<init>(r6)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vh7.e(com.oplus.aiunit.vision.tt7, com.oplus.aiunit.vision.tt7, com.oplus.aiunit.vision.cq1, android.content.ContentValues):com.oplus.aiunit.vision.bw7");
    }

    public static void f(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(j));
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.e.put("no-notify", "1");
        aVar.f = new hh7(0, contentValues);
        q15.c(aVar);
    }

    public final ContentValues a(cq1 cq1) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(System.currentTimeMillis() / ((long) 1000)));
        contentValues.put("datetaken", Long.valueOf(cq1.e));
        contentValues.put("is_favorite", Integer.valueOf(this.d ? 1 : 0));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(cq1.d));
        return contentValues;
    }

    public abstract tt7 b();

    public abstract String c();

    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: java.lang.String[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x030f A[Catch: all -> 0x0313, TryCatch #1 {all -> 0x0313, blocks: (B:88:0x0204, B:90:0x0241, B:95:0x024a, B:98:0x025b, B:101:0x0261, B:102:0x026c, B:104:0x0281, B:106:0x0294, B:112:0x02b9, B:114:0x02cd, B:116:0x02d8, B:119:0x02e6, B:121:0x02ee, B:125:0x02fb, B:127:0x030f, B:131:0x0317, B:132:0x031c), top: B:151:0x0204 }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0317 A[Catch: all -> 0x0313, TryCatch #1 {all -> 0x0313, blocks: (B:88:0x0204, B:90:0x0241, B:95:0x024a, B:98:0x025b, B:101:0x0261, B:102:0x026c, B:104:0x0281, B:106:0x0294, B:112:0x02b9, B:114:0x02cd, B:116:0x02d8, B:119:0x02e6, B:121:0x02ee, B:125:0x02fb, B:127:0x030f, B:131:0x0317, B:132:0x031c), top: B:151:0x0204 }] */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x034c  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0365  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0377  */
    /* JADX WARNING: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        // Method dump skipped, instructions count: 897
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vh7.run():void");
    }
}
