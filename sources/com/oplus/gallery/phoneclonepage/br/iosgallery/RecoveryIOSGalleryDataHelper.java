package com.oplus.gallery.phoneclonepage.br.iosgallery;

import android.content.ContentValues;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mz1;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.qii;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.ut4;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.ydb;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: RecoveryIOSGalleryDataHelper.kt */
@SourceDebugExtension({"SMAP\nRecoveryIOSGalleryDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryIOSGalleryDataHelper.kt\ncom/oplus/gallery/phoneclonepage/br/iosgallery/RecoveryIOSGalleryDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n1#2:287\n1#2:309\n13309#3:288\n13310#3:295\n1360#4:289\n1446#4,5:290\n766#4:296\n857#4,2:297\n1603#4,9:299\n1855#4:308\n1856#4:310\n1612#4:311\n*S KotlinDebug\n*F\n+ 1 RecoveryIOSGalleryDataHelper.kt\ncom/oplus/gallery/phoneclonepage/br/iosgallery/RecoveryIOSGalleryDataHelper\n*L\n224#1:309\n172#1:288\n172#1:295\n175#1:289\n175#1:290,5\n222#1:296\n222#1:297,2\n224#1:299,9\n224#1:308\n224#1:310\n224#1:311\n*E\n"})
/* loaded from: classes9.dex */
public final class RecoveryIOSGalleryDataHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final RecoveryIOSGalleryDataHelper f14308a = new RecoveryIOSGalleryDataHelper();
    public static qii b;

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ File $file;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(0);
            this.$file = file;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getJson, " + que.b.a(this.$file.getAbsolutePath()) + " is not exists or is not a file";
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ File $file;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(File file) {
            super(0);
            this.$file = file;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getJson, " + que.b.a(this.$file.getAbsolutePath()) + " is empty";
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getJson,readText err " + this.$it + ' ';
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getJsonFileCount, config file is not exists";
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    @SourceDebugExtension({"SMAP\nRecoveryIOSGalleryDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryIOSGalleryDataHelper.kt\ncom/oplus/gallery/phoneclonepage/br/iosgallery/RecoveryIOSGalleryDataHelper$handleFavorite$1$1$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,286:1\n37#2,2:287\n*S KotlinDebug\n*F\n+ 1 RecoveryIOSGalleryDataHelper.kt\ncom/oplus/gallery/phoneclonepage/br/iosgallery/RecoveryIOSGalleryDataHelper$handleFavorite$1$1$1\n*L\n248#1:287,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e extends mz1<String> {
        public final /* synthetic */ ContentValues d;
        public final /* synthetic */ Ref.IntRef e;

        /* compiled from: RecoveryIOSGalleryDataHelper.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Integer $count;
            final /* synthetic */ List<String> $items;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, Integer num) {
                super(0);
                this.$items = list;
                this.$count = num;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("handleFavorite, processOneBatch, favorite Count = ");
                nd5.a(this.$items, sb, " to ");
                sb.append(this.$count);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ArrayList arrayList, ContentValues contentValues, Ref.IntRef intRef) {
            super(arrayList, 900);
            this.d = contentValues;
            this.e = intRef;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            Intrinsics.checkNotNullParameter(list, "items");
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new ut4(this.d);
            aVar.g = m65.G(list.size(), "_data");
            aVar.h = (String[]) list.toArray(new String[0]);
            Integer a2 = aVar.a().a();
            kg8.c("RecoveryIOSGalleryDataHelper", 3, new a(list, a2));
            Ref.IntRef intRef = this.e;
            int i = intRef.element;
            Intrinsics.checkNotNull(a2);
            intRef.element = a2.intValue() + i;
            return new ArrayList();
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "handleFavorite, fileList is null or empty";
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "handleFavorite, error = " + this.$it;
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ File[] $files;
        final /* synthetic */ File $rootPathFile;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(File file, File[] fileArr) {
            super(0);
            this.$rootPathFile = file;
            this.$files = fileArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("restoreFromFile, ");
            sb.append(que.b.a(this.$rootPathFile.getAbsolutePath()));
            sb.append(" listFiles.size = ");
            File[] fileArr = this.$files;
            sb.append(fileArr != null ? Integer.valueOf(fileArr.length) : null);
            return sb.toString();
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $deleteDir;
        final /* synthetic */ boolean $isMoreThanOneWeek;
        final /* synthetic */ File $timeDir;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z, boolean z2, File file) {
            super(0);
            this.$deleteDir = z;
            this.$isMoreThanOneWeek = z2;
            this.$timeDir = file;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreFromFile, deleteDir = " + this.$deleteDir + ", isMoreThanOneWeek = " + this.$isMoreThanOneWeek + ", timeDir = " + que.b.a(this.$timeDir.getAbsolutePath());
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("restoreFromFile, cost time: ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: RecoveryIOSGalleryDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreFromFile, err " + this.$it;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r3.contains("2") == true) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList a(java.util.List r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x0064
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x000e:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0040
            java.lang.Object r2 = r5.next()
            r3 = r2
            com.oplus.gallery.phoneclonepage.br.iosgallery.ContentBRData r3 = (com.oplus.gallery.phoneclonepage.br.iosgallery.ContentBRData) r3
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = r3.getType()
            if (r3 == 0) goto L_0x0039
            java.lang.String r4 = ","
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.util.List r3 = kotlin.text.StringsKt.G(r3, r4)
            if (r3 == 0) goto L_0x0039
            java.lang.String r4 = "2"
            boolean r3 = r3.contains(r4)
            r4 = 1
            if (r3 != r4) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r4 = 0
        L_0x003a:
            if (r4 == 0) goto L_0x000e
            r1.add(r2)
            goto L_0x000e
        L_0x0040:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0049:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0063
            java.lang.Object r2 = r1.next()
            com.oplus.gallery.phoneclonepage.br.iosgallery.ContentBRData r2 = (com.oplus.gallery.phoneclonepage.br.iosgallery.ContentBRData) r2
            if (r2 == 0) goto L_0x005c
            java.lang.String r2 = r2.getPath()
            goto L_0x005d
        L_0x005c:
            r2 = r0
        L_0x005d:
            if (r2 == 0) goto L_0x0049
            r5.add(r2)
            goto L_0x0049
        L_0x0063:
            r0 = r5
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper.a(java.util.List):java.util.ArrayList");
    }

    public static Object b(File file, TypeToken typeToken) {
        Object obj;
        boolean z;
        if (!file.exists() || !file.isFile()) {
            kg8.H("RecoveryIOSGalleryDataHelper", 3, new a(file));
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(FilesKt.b(file));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.s("RecoveryIOSGalleryDataHelper", 3, null, new c(r4), 4);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return ydb.b(str, typeToken);
        }
        kg8.H("RecoveryIOSGalleryDataHelper", 3, new b(file));
        return null;
    }

    public static int c(File file) {
        File file2;
        Integer fileCount;
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            int length = listFiles.length;
            for (int i2 = 0; i2 < length; i2++) {
                file2 = listFiles[i2];
                if (Intrinsics.areEqual(file2.getName(), "meta_info")) {
                    break;
                }
            }
        }
        file2 = null;
        if (file2 == null) {
            kg8.H("RecoveryIOSGalleryDataHelper", 3, d.INSTANCE);
            return 0;
        }
        ConfigBRData configBRData = (ConfigBRData) b(file2, new TypeToken<ConfigBRData>() { // from class: com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper$getJsonFileCount$configBRData$1
        });
        if (configBRData == null || (fileCount = configBRData.getFileCount()) == null) {
            return 0;
        }
        return fileCount.intValue();
    }

    public static boolean d(List list) {
        Object obj;
        Unit unit;
        boolean z = false;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList a2 = a(list);
            if (a2 != null) {
                Ref.IntRef intRef = new Ref.IntRef();
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_favorite", (Integer) 1);
                new e(a2, contentValues, intRef).a();
                if (intRef.element == a2.size()) {
                    z = true;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.H("RecoveryIOSGalleryDataHelper", 3, f.INSTANCE);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("RecoveryIOSGalleryDataHelper", 3, null, new g(r9), 4);
        }
        return z;
    }

    public final synchronized void e(File file) {
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            File[] listFiles = file.listFiles();
            kg8.c("RecoveryIOSGalleryDataHelper", 3, new h(file, listFiles));
            if (listFiles != null) {
                Intrinsics.checkNotNull(listFiles);
                for (File file2 : listFiles) {
                    if (file2.exists() && file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        IntRange until = RangesKt.until(0, c(file2));
                        ArrayList arrayList = new ArrayList();
                        Iterator<Integer> it = until.iterator();
                        while (it.hasNext()) {
                            List list = (List) b(new File(file2, "json_" + ((IntIterator) it).nextInt()), new TypeToken<List<? extends ContentBRData>>() { // from class: com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper$restoreFromFile$1$2$allList$1$1
                            });
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            CollectionsKt.a(arrayList, list);
                        }
                        boolean d2 = d(CollectionsKt.toMutableList((Collection) arrayList));
                        if (System.currentTimeMillis() - file2.lastModified() > 604800000) {
                            z = true;
                        } else {
                            z = false;
                        }
                        kg8.c("RecoveryIOSGalleryDataHelper", 3, new i(d2, z, file2));
                        if (d2 || z) {
                            pv7.q(new tt7(file2));
                        }
                    }
                }
            }
            kg8.c("RecoveryIOSGalleryDataHelper", 3, new j(currentTimeMillis));
            Throwable r14 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r14 != null) {
                kg8.s("RecoveryIOSGalleryDataHelper", 3, null, new k(r14), 4);
            }
        }
    }
}
