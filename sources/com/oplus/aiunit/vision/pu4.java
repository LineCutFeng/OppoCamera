package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.pu4;
import com.oplus.aiunit.vision.s8d;
import com.oplus.aiunit.vision.uu4;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CopyFileHelper.kt */
@SourceDebugExtension({"SMAP\nCopyFileHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyFileHelper.kt\ncom/oplus/gallery/business_lib/fileoperation/CopyFileHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,503:1\n1855#2,2:504\n1855#2,2:506\n1855#2,2:508\n*S KotlinDebug\n*F\n+ 1 CopyFileHelper.kt\ncom/oplus/gallery/business_lib/fileoperation/CopyFileHelper\n*L\n134#1:504,2\n139#1:506,2\n204#1:508,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pu4 {
    public static boolean j;

    /* renamed from: a  reason: collision with root package name */
    public final b f8688a;
    public int b;
    public long c;
    public int d;
    public long e;
    public long f = 1;
    public int g;
    public long h;
    public boolean i;

    /* compiled from: CopyFileHelper.kt */
    @SourceDebugExtension({"SMAP\nCopyFileHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyFileHelper.kt\ncom/oplus/gallery/business_lib/fileoperation/CopyFileHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,503:1\n1855#2,2:504\n*S KotlinDebug\n*F\n+ 1 CopyFileHelper.kt\ncom/oplus/gallery/business_lib/fileoperation/CopyFileHelper$Companion\n*L\n461#1:504,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {

        /* compiled from: CopyFileHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.pu4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0401a extends Lambda implements Function0<String> {
            final /* synthetic */ Cursor $cursor;
            final /* synthetic */ Ref.IntRef $errorCount;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0401a(Ref.IntRef intRef, Cursor cursor) {
                super(0);
                this.$errorCount = intRef;
                this.$cursor = cursor;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "buildBackupEntrys, errorCount: " + this.$errorCount.element + ", cursor count: " + this.$cursor.getCount();
            }
        }

        /* compiled from: CopyFileHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.IntRef $errorCount;
            final /* synthetic */ List<qlc> $mediaItemList;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.IntRef intRef, List<? extends qlc> list) {
                super(0);
                this.$errorCount = intRef;
                this.$mediaItemList = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("buildBackupEntrys, errorCount: ");
                sb.append(this.$errorCount.element);
                sb.append(", cursor count: ");
                return dic.a(this.$mediaItemList, sb);
            }
        }

        public static int a(zj1 zj1, ArrayList arrayList, HashMap hashMap) {
            if (TextUtils.isEmpty(zj1.d) || TextUtils.isEmpty(zj1.n)) {
                return 1;
            }
            arrayList.add(zj1);
            if (m65.I(zj1.l)) {
                if (!hashMap.containsKey(Long.valueOf(zj1.l))) {
                    hashMap.put(Long.valueOf(zj1.l), zj1);
                } else {
                    x63.b(new StringBuilder("addOutPutEntry, repeat cshot? "), zj1.l, "CopyFileHelper", null);
                }
            }
            return 0;
        }

        @SuppressLint({HttpHeaders.RANGE})
        public static ArrayList b(Cursor cursor, String str, fue fue, String str2) {
            String str3;
            boolean z;
            ArrayList<zj1> arrayList = new ArrayList<>();
            if (cursor != null && cursor.getCount() > 0) {
                HashMap<Long, zj1> hashMap = new HashMap<>();
                HashMap<Long, Long> hashMap2 = new HashMap<>();
                int i = 0;
                if (fue != null) {
                    z = Intrinsics.areEqual(t1l.T0, fue);
                    if (z) {
                        str3 = oj5.i.e();
                    } else {
                        str3 = zj1.d(fue);
                    }
                } else {
                    str3 = null;
                    z = false;
                }
                Ref.IntRef intRef = new Ref.IntRef();
                while (cursor.moveToNext()) {
                    if (pu4.j) {
                        return arrayList;
                    }
                    long j = cursor.getLong(cursor.getColumnIndex("cshot_id"));
                    if (m65.I(j) && !hashMap2.containsKey(Long.valueOf(j))) {
                        i++;
                        hashMap2.put(Long.valueOf(j), Long.valueOf(System.currentTimeMillis() + ((long) i)));
                    }
                    s8d.a aVar = new s8d.a();
                    aVar.d = str;
                    aVar.e = str3;
                    aVar.f = z;
                    aVar.g = str2;
                    aVar.h = hashMap2;
                    zj1 c = zj1.c(cursor, new s8d(aVar));
                    int i2 = intRef.element;
                    Intrinsics.checkNotNull(c);
                    intRef.element = a(c, arrayList, hashMap) + i2;
                }
                kg8.c("CopyFileHelper", 3, new C0401a(intRef, cursor));
                if (!hashMap.isEmpty()) {
                    s8d.a aVar2 = new s8d.a();
                    aVar2.b = hashMap;
                    aVar2.c = arrayList;
                    aVar2.d = str;
                    aVar2.e = str3;
                    aVar2.f = z;
                    aVar2.g = str2;
                    aVar2.h = hashMap2;
                    s8d s8d = new s8d(aVar2);
                    if (zt4.f13129a == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    z8d.e(s8d);
                }
            }
            return arrayList;
        }

        @SuppressLint({HttpHeaders.RANGE})
        public static ArrayList c(List list, String str, fue fue, String str2) {
            boolean z;
            boolean z2;
            String str3;
            ArrayList arrayList = new ArrayList();
            List list2 = list;
            int i = 0;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                HashMap hashMap = new HashMap();
                HashMap<Long, Long> hashMap2 = new HashMap<>();
                if (fue != null) {
                    z2 = Intrinsics.areEqual(t1l.T0, fue);
                    if (z2) {
                        str3 = oj5.i.e();
                    } else {
                        str3 = zj1.d(fue);
                    }
                } else {
                    str3 = null;
                    z2 = false;
                }
                Ref.IntRef intRef = new Ref.IntRef();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qlc qlc = (qlc) it.next();
                    if (pu4.j) {
                        return arrayList;
                    }
                    if (m65.I(qlc.n()) && !hashMap2.containsKey(Long.valueOf(qlc.n()))) {
                        i++;
                        hashMap2.put(Long.valueOf(qlc.n()), Long.valueOf(System.currentTimeMillis() + ((long) i)));
                    }
                    s8d.a aVar = new s8d.a();
                    aVar.d = str;
                    aVar.e = str3;
                    aVar.f = z2;
                    aVar.g = str2;
                    aVar.h = hashMap2;
                    zj1 h = zj1.h(qlc, new s8d(aVar));
                    int i2 = intRef.element;
                    Intrinsics.checkNotNull(h);
                    intRef.element = a(h, arrayList, hashMap) + i2;
                }
                kg8.c("CopyFileHelper", 3, new b(intRef, list));
            }
            return arrayList;
        }

        public static Cursor d(ArrayList arrayList) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = zj1.y;
            aVar.g = m65.E("_id", arrayList) + " AND media_type IN (1 , 3)";
            aVar.m = new e93();
            return (Cursor) loi.a(aVar, "exec(...)");
        }
    }

    /* compiled from: CopyFileHelper.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(int i);

        void b(StorageLimitHelper.State state, int i, long j);

        void c(int i);
    }

    public pu4(uu4.i iVar) {
        this.f8688a = iVar;
        if (zt4.f13129a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
    }

    public final void a(zj1 zj1, tt7 tt7, ArrayList<zj1> arrayList, boolean z, boolean z2, boolean z3) {
        boolean z4;
        String str;
        Object obj;
        Object obj2;
        int i;
        String str2 = zj1.n;
        String o = com.oplus.gallery.standard_lib.file.utils.a.o(str2);
        Object obj3 = null;
        if (TextUtils.isEmpty(o)) {
            kg8.o("CopyFileHelper", "copyFile fileName null", null);
            return;
        }
        Intrinsics.checkNotNull(str2);
        String str3 = tt7.c;
        Intrinsics.checkNotNullExpressionValue(str3, "separator");
        boolean z5 = false;
        String substring = str2.substring(0, StringsKt__StringsKt.lastIndexOf$default(str2, str3, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        if (!pv7.s(substring)) {
            kg8.K("CopyFileHelper", "copyFile, ensureMakeDirectory failed", null);
            return;
        }
        Intrinsics.checkNotNull(o);
        String p = com.oplus.gallery.standard_lib.file.utils.a.p(o);
        if (o.length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4 || (i = StringsKt__StringsKt.lastIndexOf$default(o, ".", 0, false, 6, (Object) null)) <= 0 || i >= o.length()) {
            str = o;
        } else {
            str = o.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        StringBuffer stringBuffer2 = new StringBuffer(substring);
        stringBuffer2.append(str3);
        stringBuffer2.append(o);
        String stringBuffer3 = stringBuffer2.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
        while (pv7.w(stringBuffer3)) {
            stringBuffer.append("_1");
            StringBuffer stringBuffer4 = new StringBuffer(substring);
            stringBuffer4.append(tt7.c);
            stringBuffer4.append(stringBuffer);
            stringBuffer4.append(".");
            stringBuffer4.append(p);
            stringBuffer3 = stringBuffer4.toString();
            Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
        }
        tt7 tt72 = new tt7(stringBuffer3);
        try {
            Result.Companion companion = Result.Companion;
            bv4.a aVar = new bv4.a();
            aVar.f2540a = tt7;
            aVar.c = tt72;
            if (zj1.k == 1) {
                z5 = true;
            }
            aVar.b = Boolean.valueOf(z5);
            aVar.j = Boolean.valueOf(z).booleanValue();
            aVar.k = Boolean.valueOf(z2).booleanValue();
            aVar.i = true;
            aVar.h = new bv4.b(z3) { // from class: com.oplus.aiunit.vision.nu4
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.bv4.b
                public final void b(Long l) {
                    boolean z6;
                    pu4 pu4 = pu4.this;
                    Intrinsics.checkNotNullParameter(pu4, "this$0");
                    Intrinsics.checkNotNull(l);
                    long longValue = l.longValue();
                    long j2 = pu4.h + longValue;
                    pu4.h = j2;
                    boolean z7 = true;
                    if (j2 > 1048576 || !this.b) {
                        pu4.h = 0;
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    long j3 = pu4.c + longValue;
                    pu4.c = j3;
                    long j4 = pu4.f;
                    if (j3 != j4) {
                        z7 = z6;
                    }
                    if (j4 > 0 && z7) {
                        int ceil = (int) Math.ceil((((double) j3) / ((double) j4)) * ((double) 90));
                        kg8.e("CopyFileHelper", "updateProgress totalFileSize=" + pu4.f + " showProgress=" + ceil, null);
                        pu4.b bVar = pu4.f8688a;
                        if (bVar != null) {
                            bVar.a(ceil);
                        }
                    }
                }
            };
            bv4 bv4 = new bv4(aVar);
            ut7 j2 = ut7.j();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            bw7 h = j2.h(context, bv4);
            if (h != null) {
                String str4 = h.b;
                if (h.f2552a) {
                    this.g++;
                    zj1.n = stringBuffer3;
                    obj2 = Boolean.valueOf(arrayList.add(zj1));
                } else {
                    kg8.K("CopyFileHelper", "copyFile failed error=" + str4, null);
                    this.b = this.b + 1;
                    this.i = Intrinsics.areEqual("Exception", str4);
                    obj2 = Unit.INSTANCE;
                }
                obj3 = obj2;
            }
            obj = Result.m99constructorimpl(obj3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("CopyFileHelper", "copyFile fail ", r0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0057 A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:11:0x003a, B:13:0x0049, B:20:0x0057, B:21:0x005c, B:23:0x0078, B:25:0x0089, B:26:0x008d, B:28:0x0093, B:31:0x009f, B:33:0x00ac, B:34:0x00ba, B:36:0x00be), top: B:67:0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0078 A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:11:0x003a, B:13:0x0049, B:20:0x0057, B:21:0x005c, B:23:0x0078, B:25:0x0089, B:26:0x008d, B:28:0x0093, B:31:0x009f, B:33:0x00ac, B:34:0x00ba, B:36:0x00be), top: B:67:0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0089 A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:11:0x003a, B:13:0x0049, B:20:0x0057, B:21:0x005c, B:23:0x0078, B:25:0x0089, B:26:0x008d, B:28:0x0093, B:31:0x009f, B:33:0x00ac, B:34:0x00ba, B:36:0x00be), top: B:67:0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0132  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Integer, java.util.List<com.oplus.aiunit.vision.zj1>> b(java.util.ArrayList<com.oplus.aiunit.vision.zj1> r17, boolean r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 351
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pu4.b(java.util.ArrayList, boolean, boolean):kotlin.Pair");
    }

    public final void c(boolean z, ArrayList arrayList) {
        Context context = null;
        if (arrayList.isEmpty()) {
            kg8.K("CopyFileHelper", "executeFilePathSync, entries.isEmpty", null);
        } else if (!z) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((zj1) it.next()).n);
            }
            MediaStoreScannerHelper.b(arrayList2);
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((zj1) it2.next()).n);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            MediaStoreScannerHelper.e(context, arrayList3, true, new ou4(intRef, arrayList3, this));
        }
    }
}
