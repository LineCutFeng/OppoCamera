package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReleaseCShotHelper.kt */
@SourceDebugExtension({"SMAP\nReleaseCShotHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ReleaseCShotTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1087:1\n1549#2:1088\n1620#2,3:1089\n1855#2,2:1092\n1855#2,2:1094\n37#3,2:1096\n*S KotlinDebug\n*F\n+ 1 ReleaseCShotHelper.kt\ncom/oplus/gallery/business_lib/cshot/ReleaseCShotTask\n*L\n375#1:1088\n375#1:1089,3\n545#1:1092,2\n579#1:1094,2\n625#1:1096,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class zoi implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final wni f13080a;
    public final List<Integer> b;
    public final List<cq1> c;
    public final boolean d;
    public final String e;
    public final long f;
    public final boolean g;
    public final String h;
    public final String i;

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isMoveFileFailed;
        final /* synthetic */ List<cq1> $notExistsFiles;
        final /* synthetic */ zoi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<cq1> list, boolean z, zoi zoi) {
            super(0);
            this.$notExistsFiles = list;
            this.$isMoveFileFailed = z;
            this.this$0 = zoi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[deleteNotExistFiles]size=");
            nd5.a(this.$notExistsFiles, sb, ",move=");
            sb.append(this.$isMoveFileFailed);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(hma.l(this.this$0.h));
            return sb.toString();
        }
    }

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zoi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zoi zoi) {
            super(0);
            this.this$0 = zoi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[ReleaseCShotTask#run]move fail:");
            nd5.a(this.this$0.c, sb, "==");
            sb.append(this.this$0.b.size());
            sb.append(' ');
            sb.append(hma.l(this.this$0.h));
            return sb.toString();
        }
    }

    /* compiled from: ReleaseCShotHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ zoi $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zoi zoi) {
            super(0);
            this.$this_run = zoi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[ReleaseCShotTask#run] failed to get cshot folder : " + hma.l(this.$this_run.h);
        }
    }

    public zoi(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFiles");
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f13080a = wni;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = z;
        this.e = str;
        this.f = wni.f11788a;
        this.g = wni.g;
        String str3 = ((cq1) arrayList2.get(0)).f;
        Intrinsics.checkNotNullExpressionValue(str3, "mFilePath");
        this.h = str3;
        if (OplusEnvironment.o(str3)) {
            String e = OplusEnvironment.e();
            str2 = e.substring(e.lastIndexOf("/") + 1).toLowerCase();
        } else {
            str2 = "external";
        }
        Intrinsics.checkNotNullExpressionValue(str2, "getVolumeName(...)");
        this.i = str2;
    }

    public static ContentValues c(String str, tt7 tt7, cq1 cq1) {
        ContentValues a2 = xn.a("_data", str);
        a2.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(System.currentTimeMillis() / ((long) 1000)));
        a2.put("bucket_id", com.oplus.gallery.standard_lib.file.utils.a.c(tt7));
        a2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.g(tt7));
        a2.put("relative_path", com.oplus.gallery.standard_lib.file.utils.a.t(str, true));
        a2.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(cq1.d));
        return a2;
    }

    public final void a(ArrayList arrayList) {
        Object obj;
        boolean z = this.g;
        if (arrayList.isEmpty()) {
            kg8.c("ReleaseCShotHelper", 3, soi.INSTANCE);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            if (z) {
                e01.f().o();
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 3;
                aVar.b = 1;
                aVar.e.put("no-notify", "1");
                aVar.d = this.i;
                aVar.f = "_data = ?";
                aVar.g = new String[]{(String) it.next()};
                ld5 ld5 = new ld5(aVar);
                Intrinsics.checkNotNull(ld5);
                arrayList2.add(ld5);
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 3;
            aVar2.b(arrayList2);
            int length = new nz1(aVar2).a().length;
            u7n.b(null, 1, 3);
            kg8.c("ReleaseCShotHelper", 3, new toi(length));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.l("ReleaseCShotHelper", 3, "deleteCShotFileFromMediaStore, error: ", r9);
        }
        if (z) {
            e01.f().g();
        }
    }

    public abstract tt7 b();

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0350  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0355  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x03ff  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0509  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0525  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0609  */
    /* JADX WARNING: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0328  */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
        // Method dump skipped, instructions count: 1681
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zoi.run():void");
    }
}
