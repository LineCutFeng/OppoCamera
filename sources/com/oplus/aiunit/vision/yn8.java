package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.xn7;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
@SourceDebugExtension({"SMAP\nGalleryScanPersonPetProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanPersonPetProviderHelper.kt\ncom/oplus/gallery/framework/abilities/scan/model/GalleryScanPersonPetProviderHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3344:1\n1#2:3345\n1#2:3381\n215#3:3346\n216#3:3349\n215#3:3357\n216#3:3360\n215#3,2:3369\n215#3:3384\n216#3:3387\n215#3:3391\n216#3:3394\n1855#4,2:3347\n2661#4,7:3350\n1855#4,2:3358\n1855#4:3361\n1855#4,2:3362\n1856#4:3364\n1855#4:3365\n1855#4,2:3366\n1856#4:3368\n1603#4,9:3371\n1855#4:3380\n1856#4:3382\n1612#4:3383\n1855#4,2:3385\n766#4:3388\n857#4,2:3389\n1855#4,2:3392\n1855#4:3395\n1864#4,2:3396\n1855#4,2:3398\n1866#4:3400\n1856#4:3401\n1855#4,2:3402\n*S KotlinDebug\n*F\n+ 1 GalleryScanPersonPetProviderHelper.kt\ncom/oplus/gallery/framework/abilities/scan/model/GalleryScanPersonPetProviderHelper\n*L\n2464#1:3381\n1678#1:3346\n1678#1:3349\n2010#1:3357\n2010#1:3360\n2138#1:3369,2\n2467#1:3384\n2467#1:3387\n2757#1:3391\n2757#1:3394\n1680#1:3347,2\n1696#1:3350,7\n2012#1:3358,2\n2063#1:3361\n2065#1:3362,2\n2063#1:3364\n2074#1:3365\n2076#1:3366,2\n2074#1:3368\n2464#1:3371,9\n2464#1:3380\n2464#1:3382\n2464#1:3383\n2468#1:3385,2\n2747#1:3388\n2747#1:3389,2\n2759#1:3392,2\n2809#1:3395\n2823#1:3396,2\n2824#1:3398,2\n2823#1:3400\n2809#1:3401\n2857#1:3402,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yn8 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f12624a = {"_id", "group_id", "best_score", "score", "yaw", "pitch", "roll", "eye_dist", "is_chosen", "is_default_cover", "face_cover_score"};
    public static final String[] b = {"_id", "group_id", "final_score", "is_chosen"};
    public static final String[] c = {"_id", "merge_group_id", "score", "is_chosen"};
    public static final String[] d = {"_id", "group_id", "age", "feature", "best_score", "thumb_width", "thumb_height", "rect_left", "rect_right", "rect_bottom", "rect_top", "is_single_face", "_data", "media_type", "face_cover_score"};
    public static final String[] e = {"_id", "thumb_width", "thumb_height", "rect_left", "rect_top", "rect_right", "rect_bottom"};
    public static final String[] f = {"group_id", "group_name", "group_visible", "num_all_faces", "has_big_face", "is_manual", "manual_date"};
    public static final String[] g = {"group_id", "group_name", "num_all_faces", "is_manual", "manual_date"};
    public static final String[] h = {"group_id", "group_name", "group_visible", "is_manual", "manual_date", "relation_type", "custom_relation", "is_hide"};

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<Long> f12625a;
        public final List<Long> b;
        public final List<Long> c;

        public a() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f12625a, aVar.f12625a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + ra3.a(this.b, this.f12625a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BasePersonPetDataInfo(groupIdList=");
            sb.append(this.f12625a);
            sb.append(", personGroupIdList=");
            sb.append(this.b);
            sb.append(", petGroupIdList=");
            return irl.a(sb, this.c, ')');
        }

        public a(Object obj) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Intrinsics.checkNotNullParameter(arrayList, "groupIdList");
            Intrinsics.checkNotNullParameter(arrayList2, "personGroupIdList");
            Intrinsics.checkNotNullParameter(arrayList3, "petGroupIdList");
            this.f12625a = arrayList;
            this.b = arrayList2;
            this.c = arrayList3;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f12626a;
        public final long b;
        public final int c;

        public b() {
            this(7);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f12626a == (bVar = (b) obj).f12626a && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + u8b.a(this.b, Boolean.hashCode(this.f12626a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("EmptyGroupResult(isExistEmptyGroup=");
            sb.append(this.f12626a);
            sb.append(", mergeGroupId=");
            sb.append(this.b);
            sb.append(", isDisband=");
            return kj1.a(sb, this.c, ')');
        }

        public /* synthetic */ b(int i) {
            this(0, (i & 2) != 0 ? -1 : 0, false);
        }

        public b(int i, long j, boolean z) {
            this.f12626a = z;
            this.b = j;
            this.c = i;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public String f12627a;
        public long b;
        public String c;
        public Float d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public List<Long> o;
        public List<Long> p;

        public c() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f12627a, cVar.f12627a) && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual((Object) this.d, (Object) cVar.d) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && Intrinsics.areEqual(this.o, cVar.o) && Intrinsics.areEqual(this.p, cVar.p)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            String str = this.f12627a;
            int i2 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int b = nl.b(this.c, u8b.a(this.b, i * 31, 31), 31);
            Float f = this.d;
            if (f != null) {
                i2 = f.hashCode();
            }
            return this.p.hashCode() + ra3.a(this.o, l65.a(this.n, l65.a(this.m, l65.a(this.l, l65.a(this.k, l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, (b + i2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FinalGroupDataInfo(filePath=");
            sb.append(this.f12627a);
            sb.append(", mergeGroupId=");
            sb.append(this.b);
            sb.append(", mergeGroupName=");
            sb.append(this.c);
            sb.append(", score=");
            sb.append(this.d);
            sb.append(", mediaType=");
            sb.append(this.e);
            sb.append(", invalid=");
            sb.append(this.f);
            sb.append(", isRecycled=");
            sb.append(this.g);
            sb.append(", isDisband=");
            sb.append(this.h);
            sb.append(", thumbWidth=");
            sb.append(this.i);
            sb.append(", thumbHeight=");
            sb.append(this.j);
            sb.append(", rectLeft=");
            sb.append(this.k);
            sb.append(", rectTop=");
            sb.append(this.l);
            sb.append(", rectRight=");
            sb.append(this.m);
            sb.append(", rectBottom=");
            sb.append(this.n);
            sb.append(", personGroupIdList=");
            sb.append(this.o);
            sb.append(", petGroupIdList=");
            return irl.a(sb, this.p, ')');
        }

        public c(Object obj) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Intrinsics.checkNotNullParameter("", "mergeGroupName");
            Intrinsics.checkNotNullParameter(arrayList, "personGroupIdList");
            Intrinsics.checkNotNullParameter(arrayList2, "petGroupIdList");
            this.f12627a = null;
            this.b = 0;
            this.c = "";
            this.d = null;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = Integer.MAX_VALUE;
            this.l = Integer.MAX_VALUE;
            this.m = 0;
            this.n = 0;
            this.o = arrayList;
            this.p = arrayList2;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final long f12628a;
        public final List<Long> b;
        public final long c;

        public d(long j, long j2, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "groupIdList");
            this.f12628a = j;
            this.b = arrayList;
            this.c = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f12628a == dVar.f12628a && Intrinsics.areEqual(this.b, dVar.b) && this.c == dVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.c) + ra3.a(this.b, Long.hashCode(this.f12628a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("IdDataInfo(majorGroupId=");
            sb.append(this.f12628a);
            sb.append(", groupIdList=");
            sb.append(this.b);
            sb.append(", updateGroupId=");
            return mu7.a(sb, this.c, ')');
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public c f12629a;
        public c b;

        public e() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f12629a, eVar.f12629a) && Intrinsics.areEqual(this.b, eVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            c cVar = this.f12629a;
            int i2 = 0;
            if (cVar == null) {
                i = 0;
            } else {
                i = cVar.hashCode();
            }
            int i3 = i * 31;
            c cVar2 = this.b;
            if (cVar2 != null) {
                i2 = cVar2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "NeedUpdateDefaultGroupCoverDataInfo(existPersonPetGroupDataInfo=" + this.f12629a + ", currentPersonPetGroupDataInfo=" + this.b + ')';
        }

        public e(int i) {
            this.f12629a = null;
            this.b = null;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    @SourceDebugExtension({"SMAP\nGalleryScanPersonPetProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanPersonPetProviderHelper.kt\ncom/oplus/gallery/framework/abilities/scan/model/GalleryScanPersonPetProviderHelper$PersonPetGroupDataInfoScoreComparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3344:1\n1#2:3345\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f implements Comparator<c> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            Integer num;
            c cVar3 = cVar;
            c cVar4 = cVar2;
            Intrinsics.checkNotNullParameter(cVar3, "o1");
            Intrinsics.checkNotNullParameter(cVar4, "o2");
            Float f = cVar4.d;
            if (f != null) {
                float floatValue = f.floatValue();
                Float f2 = cVar3.d;
                if (f2 != null) {
                    num = Integer.valueOf(Float.compare(f2.floatValue(), floatValue));
                } else {
                    num = null;
                }
                if (num != null) {
                    return num.intValue();
                }
            }
            return -1;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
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
            return "deleteAllInvisibleFace, e:" + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteImage, imageList is empty!";
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteImage, e:" + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getAllManualPersonId, e:" + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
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
            return "getMaxGroupIdLessThanBaseId, e: " + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getScanFaceInfo, e:" + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hadNoGroupFace, e:" + this.$it;
        }
    }

    /* compiled from: GalleryScanPersonPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setCoverBestState, e:" + this.$it;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair A(long r8, android.content.ContextWrapper r10, com.oplus.aiunit.vision.yn8.e r11, boolean r12) {
        /*
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x00d3
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x00d3
            r1.<init>()     // Catch: all -> 0x00d3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x00d3
            r2.<init>()     // Catch: all -> 0x00d3
            r3 = 2
            java.lang.String r4 = com.oplus.aiunit.vision.m99.c(r3)     // Catch: all -> 0x00d3
            r2.append(r4)     // Catch: all -> 0x00d3
            java.lang.String r4 = " = "
            r2.append(r4)     // Catch: all -> 0x00d3
            r2.append(r8)     // Catch: all -> 0x00d3
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch: all -> 0x00d3
            r8.<init>()     // Catch: all -> 0x00d3
            java.lang.String r9 = "is_disband"
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: all -> 0x00d3
            r8.put(r9, r4)     // Catch: all -> 0x00d3
            if (r12 == 0) goto L_0x0038
            java.lang.String r9 = "merge_group_create_date"
            long r4 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00d3
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: all -> 0x00d3
            r8.put(r9, r4)     // Catch: all -> 0x00d3
        L_0x0038:
            com.oplus.aiunit.vision.h6n$a r9 = new com.oplus.aiunit.vision.h6n$a     // Catch: all -> 0x00d3
            r9.<init>()     // Catch: all -> 0x00d3
            r4 = 0
            r9.f6623a = r4     // Catch: all -> 0x00d3
            int r5 = com.oplus.aiunit.vision.m99.i(r3)     // Catch: all -> 0x00d3
            r9.b = r5     // Catch: all -> 0x00d3
            java.lang.String r5 = "no-notify"
            java.lang.String r6 = "1"
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r7 = r9.e     // Catch: all -> 0x00d3
            r7.put(r5, r6)     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.hh7 r5 = new com.oplus.aiunit.vision.hh7     // Catch: all -> 0x00d3
            r5.<init>(r3, r8)     // Catch: all -> 0x00d3
            r9.f = r5     // Catch: all -> 0x00d3
            java.lang.String r8 = r2.toString()     // Catch: all -> 0x00d3
            r9.g = r8     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.h6n r8 = new com.oplus.aiunit.vision.h6n     // Catch: all -> 0x00d3
            r8.<init>(r9)     // Catch: all -> 0x00d3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: all -> 0x00d3
            r1.add(r8)     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.yn8$c r8 = r11.f12629a     // Catch: all -> 0x00d3
            if (r8 == 0) goto L_0x0075
            com.oplus.aiunit.vision.yn8$c r8 = r11.b     // Catch: all -> 0x00d3
            if (r8 == 0) goto L_0x0075
            z(r11, r1)     // Catch: all -> 0x00d3
            y(r11, r1)     // Catch: all -> 0x00d3
        L_0x0075:
            com.oplus.aiunit.vision.nz1$a r8 = new com.oplus.aiunit.vision.nz1$a     // Catch: all -> 0x00d3
            r8.<init>()     // Catch: all -> 0x00d3
            r8.f6623a = r4     // Catch: all -> 0x00d3
            r8.b(r1)     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.nz1 r9 = new com.oplus.aiunit.vision.nz1     // Catch: all -> 0x00d3
            r9.<init>(r8)     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.oz1[] r8 = r9.a()     // Catch: all -> 0x00d3
            int r9 = com.oplus.aiunit.vision.m99.i(r3)     // Catch: all -> 0x00d3
            com.oplus.aiunit.vision.u7n.b(r0, r9, r4)     // Catch: all -> 0x00d3
            long r1 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00d3
            int r9 = com.oplus.aiunit.vision.at8.f2072a     // Catch: all -> 0x00d3
            java.lang.String r9 = "pref_last_manual_group_time_key"
            com.oplus.aiunit.vision.r8j.k(r10, r0, r9, r1)     // Catch: all -> 0x00d3
            int r8 = r8.length     // Catch: all -> 0x00d3
            if (r8 <= 0) goto L_0x00bc
            if (r12 == 0) goto L_0x00ae
            android.util.Pair r9 = new android.util.Pair     // Catch: all -> 0x00d3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x00d3
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)     // Catch: all -> 0x00d3
            r9.<init>(r8, r10)     // Catch: all -> 0x00d3
            goto L_0x00ca
        L_0x00ae:
            android.util.Pair r9 = new android.util.Pair     // Catch: all -> 0x00d3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x00d3
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x00d3
            r9.<init>(r8, r10)     // Catch: all -> 0x00d3
            goto L_0x00ca
        L_0x00bc:
            android.util.Pair r9 = new android.util.Pair     // Catch: all -> 0x00d3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x00d3
            r10 = -1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x00d3
            r9.<init>(r8, r10)     // Catch: all -> 0x00d3
        L_0x00ca:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00d1
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x00d1
            goto L_0x00df
        L_0x00d1:
            r8 = move-exception
            goto L_0x00d5
        L_0x00d3:
            r8 = move-exception
            r9 = r0
        L_0x00d5:
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x00df:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00f1
            com.oplus.aiunit.vision.kq8 r10 = new com.oplus.aiunit.vision.kq8
            r10.<init>(r8)
            r8 = 4
            java.lang.String r11 = "GalleryScanPersonPetProviderHelper"
            r12 = 3
            com.oplus.aiunit.vision.kg8.s(r11, r12, r0, r10, r8)
        L_0x00f1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn8.A(long, android.content.ContextWrapper, com.oplus.aiunit.vision.yn8$e, boolean):android.util.Pair");
    }

    @JvmStatic
    public static final void B(int i2, long j2, ArrayList arrayList) {
        Object obj;
        List list;
        List list2;
        Object obj2;
        Unit unit;
        Intrinsics.checkNotNullParameter(arrayList, "groupList");
        int i3 = 3;
        if (arrayList.isEmpty()) {
            kg8.c("GalleryScanPersonPetProviderHelper", 3, zq8.INSTANCE);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).longValue() == j2) {
                z = false;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String d2 = m99.d(i2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            long longValue = ((Number) it2.next()).longValue();
            Intrinsics.checkNotNull(d2);
            String valueOf = String.valueOf(longValue);
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            sb.append(d2);
            sb.append(" = '");
            sb.append(valueOf);
            sb.append("' OR ");
            ydo.a(sb, d2, " LIKE '%,", valueOf, ",%' OR ");
            ydo.a(sb, d2, " LIKE '", valueOf, ",%' OR ");
            ydo.a(sb, d2, " LIKE '%,", valueOf, "')");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 47;
                aVar.f = new String[]{"_id", d2};
                aVar.g = sb.toString();
                aVar.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    int columnIndex = cursor3.getColumnIndex("_id");
                    int columnIndex2 = cursor3.getColumnIndex(d2);
                    while (cursor3.moveToNext()) {
                        int i4 = cursor3.getInt(columnIndex);
                        if (!arrayList4.contains(Integer.valueOf(i4))) {
                            s1f s1f = new s1f();
                            s1f.f9721a = Integer.valueOf(i4);
                            if (i2 == 0) {
                                s1f.h = cursor3.getString(columnIndex2);
                            } else if (i2 == 1) {
                                s1f.i = cursor3.getString(columnIndex2);
                            }
                            arrayList3.add(s1f);
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new wp8(r0), 4);
                i3 = 3;
            } else {
                i3 = 3;
            }
        }
        if (arrayList3.isEmpty()) {
            kg8.c("GalleryScanPersonPetProviderHelper", i3, ar8.INSTANCE);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            s1f s1f2 = (s1f) it3.next();
            ArrayList arrayList5 = new ArrayList();
            if (i2 == 0) {
                String str = s1f2.h;
                if (!(str == null || (list2 = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
                    arrayList5.addAll(list2);
                }
            } else {
                String str2 = s1f2.i;
                if (!(str2 == null || (list = StringsKt__StringsKt.split$default(str2, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
                    arrayList5.addAll(list);
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it4 = arrayList5.iterator();
                int i5 = 0;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = (String) next2;
                    Iterator it5 = arrayList2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (Long.parseLong(str3) == ((Number) it5.next()).longValue()) {
                                arrayList5.set(i5, String.valueOf(j2));
                                break;
                            }
                        }
                    }
                    i5 = i6;
                }
                String str4 = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.sorted(CollectionsKt.distinct(arrayList5)), ",", null, null, 0, null, null, 62, null);
                if (!linkedHashMap.containsKey(str4)) {
                    linkedHashMap.put(str4, new ArrayList());
                }
                Integer num = s1f2.f9721a;
                if (num != null) {
                    int intValue = num.intValue();
                    List list3 = (List) linkedHashMap.get(str4);
                    if (list3 != null) {
                        list3.add(Integer.valueOf(intValue));
                    }
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str5 = (String) entry.getKey();
            for (List list4 : CollectionsKt.chunked((List) entry.getValue(), 100)) {
                h6n.a aVar2 = new h6n.a();
                aVar2.f6623a = 0;
                aVar2.b = 47;
                aVar2.e.put("no-notify", "1");
                aVar2.g = vdo.a(new StringBuilder("_id IN ("), CollectionsKt___CollectionsKt.joinToString$default(list4, ",", null, null, 0, null, null, 62, null), ")");
                aVar2.f = new s7a(i2, str5) { // from class: com.oplus.aiunit.vision.vn8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f11342a;
                    public final /* synthetic */ String b;

                    {
                        this.f11342a = r1;
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj3) {
                        Void r3 = (Void) obj3;
                        String str6 = this.b;
                        Intrinsics.checkNotNullParameter(str6, "$groupId");
                        ContentValues contentValues = new ContentValues();
                        int i7 = this.f11342a;
                        if (i7 == 0) {
                            contentValues.put("person_group_ids", str6);
                        } else if (i7 == 1) {
                            contentValues.put("pet_group_ids", str6);
                        }
                        return contentValues;
                    }
                };
                h6n h6n = new h6n(aVar2);
                Intrinsics.checkNotNull(h6n);
                arrayList6.add(h6n);
            }
        }
        if (arrayList6.isEmpty()) {
            kg8.c("GalleryScanPersonPetProviderHelper", 3, br8.INSTANCE);
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            nz1.a aVar3 = new nz1.a();
            aVar3.f6623a = 0;
            aVar3.b(arrayList6);
            new nz1(aVar3).a();
            u7n.b(null, 47, 0);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r02 = Result.m102exceptionOrNullimpl(obj);
        if (r02 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new cr8(r02), 4);
        }
    }

    public static void a(Cursor cursor, int i2, ArrayList arrayList, c cVar, a aVar) {
        String str;
        Cursor cursor2 = cursor;
        int columnIndex = cursor2.getColumnIndex("_data");
        int columnIndex2 = cursor2.getColumnIndex(m99.c(i2));
        int columnIndex3 = cursor2.getColumnIndex("media_type");
        String str2 = "face_cover_expression";
        if (i2 != 0 && i2 == 1) {
            str2 = "pet_cover_score";
        }
        int columnIndex4 = cursor2.getColumnIndex(str2);
        int columnIndex5 = cursor2.getColumnIndex("thumb_width");
        int columnIndex6 = cursor2.getColumnIndex("thumb_height");
        int columnIndex7 = cursor2.getColumnIndex("rect_left");
        int columnIndex8 = cursor2.getColumnIndex("rect_top");
        int columnIndex9 = cursor2.getColumnIndex("rect_right");
        int columnIndex10 = cursor2.getColumnIndex("rect_bottom");
        int columnIndex11 = cursor2.getColumnIndex("invalid");
        int columnIndex12 = cursor2.getColumnIndex("is_recycled");
        while (cursor.moveToNext()) {
            String string = cursor2.getString(columnIndex);
            long j2 = cursor2.getLong(columnIndex2);
            int i3 = cursor2.getInt(columnIndex3);
            float f2 = cursor2.getFloat(columnIndex4);
            int i4 = cursor2.getInt(columnIndex5);
            int i5 = cursor2.getInt(columnIndex6);
            int i6 = cursor2.getInt(columnIndex7);
            int i7 = cursor2.getInt(columnIndex8);
            int i8 = cursor2.getInt(columnIndex9);
            int i9 = cursor2.getInt(columnIndex10);
            int i10 = cursor2.getInt(columnIndex11);
            int i11 = cursor2.getInt(columnIndex12);
            p2f p2f = new p2f(0);
            p2f.f8322a = string;
            p2f.b = Integer.valueOf((int) j2);
            p2f.c = Integer.valueOf(i3);
            if (i2 != 0 && i2 == 1) {
                str = "pet";
            } else {
                str = "person";
            }
            p2f.d = str;
            p2f.i = Float.valueOf(f2);
            p2f.j = Integer.valueOf(i4);
            p2f.k = Integer.valueOf(i5);
            p2f.e = Integer.valueOf(i6);
            p2f.f = Integer.valueOf(i7);
            p2f.g = Integer.valueOf(i8);
            p2f.h = Integer.valueOf(i9);
            arrayList.add(p2f);
            cVar.i = i4;
            cVar.j = i5;
            cVar.k = Math.min(cVar.k, i6);
            cVar.l = Math.min(cVar.l, i7);
            cVar.m = Math.max(cVar.m, i8);
            cVar.n = Math.max(cVar.n, i9);
            cVar.e = i3;
            cVar.f = i10;
            cVar.g = i11;
            aVar.f12625a.add(Long.valueOf(j2));
            if (i2 == 0) {
                aVar.b.add(Long.valueOf(j2));
            } else if (i2 == 1) {
                aVar.c.add(Long.valueOf(j2));
            }
            columnIndex = columnIndex;
            columnIndex2 = columnIndex2;
            columnIndex3 = columnIndex3;
            columnIndex4 = columnIndex4;
            columnIndex5 = columnIndex5;
            columnIndex6 = columnIndex6;
            columnIndex7 = columnIndex7;
            columnIndex8 = columnIndex8;
            columnIndex9 = columnIndex9;
            columnIndex12 = columnIndex12;
            cursor2 = cursor;
        }
    }

    public static n99 b(Cursor cursor, int i2) {
        boolean z;
        if (i2 == 0) {
            return n99.a(cursor).get(0);
        }
        if (i2 != 1) {
            return n99.a(cursor).get(0);
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("group_id");
        int columnIndex2 = cursor.getColumnIndex("group_name");
        int columnIndex3 = cursor.getColumnIndex("num_all_faces");
        int columnIndex4 = cursor.getColumnIndex("is_manual");
        int columnIndex5 = cursor.getColumnIndex("manual_date");
        while (cursor.moveToNext()) {
            n99 n99 = new n99();
            n99.b = cursor.getLong(columnIndex);
            n99.f7496a = cursor.getString(columnIndex2);
            n99.f = cursor.getInt(columnIndex3);
            if (cursor.getInt(columnIndex4) == 1) {
                z = true;
            } else {
                z = false;
            }
            n99.d = z;
            n99.e = cursor.getLong(columnIndex5);
            arrayList.add(n99);
        }
        return (n99) arrayList.get(0);
    }

    public static StringBuilder c(List list) {
        StringBuilder sb = new StringBuilder();
        CollectionsKt.sort(list);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            long longValue = ((Number) it.next()).longValue();
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append(longValue);
            i2 = i3;
        }
        return sb;
    }

    public static ContentValues d(c cVar, boolean z, long j2, String str) {
        ContentValues contentValues = new ContentValues();
        StringBuilder c2 = c(cVar.o);
        StringBuilder c3 = c(cVar.p);
        contentValues.put("merge_group_id", Long.valueOf(j2));
        contentValues.put("_data", cVar.f12627a);
        contentValues.put("media_type", Integer.valueOf(cVar.e));
        contentValues.put("invalid", Integer.valueOf(cVar.f));
        contentValues.put("is_recycled", Integer.valueOf(cVar.g));
        contentValues.put("merge_group_create_date", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("merge_group_create_type", (Integer) 0);
        contentValues.put("merge_group_name", str);
        contentValues.put("person_group_ids", c2.toString());
        contentValues.put("pet_group_ids", c3.toString());
        contentValues.put("score", cVar.d);
        contentValues.put("is_default_cover", Boolean.valueOf(z));
        Boolean bool = Boolean.FALSE;
        contentValues.put("is_chosen", bool);
        contentValues.put("is_disband", bool);
        contentValues.put("thumb_width", Integer.valueOf(cVar.i));
        contentValues.put("thumb_height", Integer.valueOf(cVar.j));
        contentValues.put("rect_left", Integer.valueOf(cVar.k));
        contentValues.put("rect_top", Integer.valueOf(cVar.l));
        contentValues.put("rect_right", Integer.valueOf(cVar.m));
        contentValues.put("rect_bottom", Integer.valueOf(cVar.n));
        return contentValues;
    }

    @JvmStatic
    public static final void e() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = "face_visible != 1 ";
            obj = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new g(r0), 4);
        }
    }

    public static void f(ArrayList arrayList, ArrayList arrayList2) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder c2 = c(arrayList);
            StringBuilder c3 = c(arrayList2);
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 47;
            aVar.f = "person_group_ids = ?  AND pet_group_ids = ?  AND (_data IS '' OR _data IS NULL)";
            aVar.g = new String[]{c2.toString(), c3.toString()};
            obj = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new fo8(r3), 4);
        }
    }

    @JvmStatic
    public static final void g(ArrayList<cq1> arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "imageList");
        if (arrayList.isEmpty()) {
            kg8.H("GalleryScanPersonPetProviderHelper", 3, h.INSTANCE);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder sb = new StringBuilder();
            sb.append("_data IN (");
            Iterator<cq1> it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append("\"");
                sb.append(it.next().f);
                sb.append("\"");
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.e.put("no-notify", "1");
            aVar.f = sb.toString();
            obj = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new i(r6), 4);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(20:6|(6:124|7|(3:9|(1:13)|14)|15|108|16)|(23:21|(2:23|24)(1:25)|114|26|27|112|28|47|(1:49)|50|(5:52|(1:54)(1:55)|56|(1:58)|59)|(12:61|118|62|63|(2:(2:69|67)|126)|70|71|72|75|(1:77)|78|(4:81|(2:83|(4:85|(1:87)|88|128)(2:89|129))(2:90|127)|91|79))|122|92|93|116|94|(1:96)(1:97)|98|103|(1:105)|106|107)|32|33|34|50|(0)|(0)|122|92|93|116|94|(0)(0)|98|103|(0)|106|107) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02db, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02dc, code lost:
        r1 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02de, code lost:
        r2 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02d9, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02ba A[Catch: all -> 0x02d9, TryCatch #6 {all -> 0x02d9, blocks: (B:94:0x02b3, B:97:0x02ba, B:98:0x02c0), top: B:116:0x02b3 }] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int h(int r20, long r21, java.util.ArrayList r23) {
        /*
        // Method dump skipped, instructions count: 764
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn8.h(int, long, java.util.ArrayList):int");
    }

    @JvmStatic
    public static final ArrayList<Long> i() {
        Object obj;
        ArrayList<Long> arrayList = new ArrayList<>();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = new String[]{"_id"};
            aVar.g = "is_manual = 1 OR group_name IS NOT NULL AND group_name != ''";
            aVar.m = new e93();
            Closeable closeable = (Closeable) j35.b.c(new ebi(aVar));
            Cursor cursor = (Cursor) closeable;
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    arrayList.add(Long.valueOf(cursor.getLong(0)));
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new j(r2), 4);
        }
        return arrayList;
    }

    @JvmStatic
    public static final HashMap j() {
        Object obj;
        Closeable closeable;
        Cursor cursor;
        boolean z;
        HashMap hashMap = new HashMap();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = new String[]{"_data", "no_face"};
            aVar.m = new e93();
            closeable = (Closeable) j35.b.c(new ebi(aVar));
            cursor = (Cursor) closeable;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!(cursor == null || cursor.getCount() == 0)) {
            int columnIndex = cursor.getColumnIndex("_data");
            int columnIndex2 = cursor.getColumnIndex("no_face");
            while (cursor.moveToNext()) {
                String string = cursor.getString(columnIndex);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (cursor.getInt(columnIndex2) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                hashMap.put(string, Boolean.valueOf(z));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new ap8(r0), 4);
            }
            return hashMap;
        }
        CloseableKt.closeFinally(closeable, null);
        return hashMap;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 4, insn: 0x00ca: MOVE  (r9 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:32:0x00ca
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @kotlin.jvm.JvmStatic
    public static final java.util.ArrayList<com.oplus.aiunit.vision.qlc> k(
/*
[207] Method generation error in method: com.oplus.aiunit.vision.yn8.k(android.content.Context):java.util.ArrayList<com.oplus.aiunit.vision.qlc>, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    @JvmStatic
    public static final long l(int i2) {
        Object obj;
        long j2 = 0;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = m99.i(i2);
            aVar.f = new String[]{m99.c(i2)};
            aVar.g = m99.f(i2).concat(" < 1073741823");
            aVar.k = m99.c(i2).concat(" DESC ");
            aVar.l = "0,1";
            aVar.m = new e93();
            Closeable closeable = (Closeable) j35.b.c(new ebi(aVar));
            Cursor cursor = (Cursor) closeable;
            if (cursor != null && cursor.moveToFirst()) {
                j2 = (long) (cursor.getInt(0) + 1);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new k(r0), 4);
        }
        if (bq4.e("feature_is_support_pet_classify", false, 6)) {
            if (i2 == 2) {
                if (j2 < 1) {
                    return 1;
                }
                return j2;
            } else if (j2 >= 3) {
                return j2;
            }
        } else if (j2 >= 3) {
            return j2;
        }
        return 3;
    }

    public static ArrayList m(String str) {
        Object obj;
        Closeable closeable;
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT local_media._id, media_id, local_media._data, date_modified, datetaken, local_media.invalid, is_recycled, model_version, scan_face.media_type FROM local_media INNER JOIN scan_face ON local_media._data=scan_face._data WHERE ");
        sb.append(m65.q("local_media"));
        sb.append(" AND media_id > 0 ");
        if (str != null) {
            sb.append(" AND ");
            sb.append(str);
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb.toString();
        aVar.g = null;
        gfi gfi = new gfi(aVar);
        try {
            Result.Companion companion = Result.Companion;
            closeable = (Closeable) j35.b.d(gfi);
            cursor = (Cursor) closeable;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!(cursor == null || cursor.getCount() == 0)) {
            Boolean valueOf = Boolean.valueOf(arrayList.addAll(xn7.a.a(cursor)));
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(valueOf);
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new l(r5), 4);
            }
            return arrayList;
        }
        CloseableKt.closeFinally(closeable, null);
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<xn7> n() {
        ArrayList<xn7> arrayList = new ArrayList<>();
        arrayList.addAll(m("is_recycled != 1 "));
        return arrayList;
    }

    public static h6n o(ContentValues contentValues, String str, String[] strArr, int i2) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = m99.i(i2);
        aVar.e.put("no-notify", "1");
        aVar.f = new rse(1, contentValues);
        aVar.g = str;
        aVar.h = strArr;
        return new h6n(aVar);
    }

    @JvmStatic
    public static final boolean p() {
        Object obj;
        Closeable closeable;
        Cursor cursor;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = new String[]{"_id"};
            aVar.g = "_data IS NOT NULL AND invalid != 1  AND is_recycled != 1  AND no_face != 1  AND face_removable != 1  AND (face_visible = 1  OR group_id != 0 )";
            aVar.m = new e93();
            closeable = (Closeable) j35.b.c(new ebi(aVar));
            cursor = (Cursor) closeable;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor == null || cursor.getCount() <= 0) {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new m(r2), 4);
            }
            return false;
        }
        CloseableKt.closeFinally(closeable, null);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0080  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair q(java.util.ArrayList r15, com.oplus.aiunit.vision.yn8.c r16, long r17, android.content.ContextWrapper r19, java.lang.String r20) {
        /*
            java.lang.String r1 = "GalleryScanPersonPetProviderHelper"
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 3
            r5 = 0
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x006e
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x006e
            r0.<init>()     // Catch: all -> 0x006e
            java.util.Iterator r6 = r15.iterator()     // Catch: all -> 0x006e
        L_0x0013:
            boolean r7 = r6.hasNext()     // Catch: all -> 0x006e
            if (r7 == 0) goto L_0x0057
            java.lang.Object r7 = r6.next()     // Catch: all -> 0x006e
            com.oplus.aiunit.vision.yn8$c r7 = (com.oplus.aiunit.vision.yn8.c) r7     // Catch: all -> 0x006e
            r8 = r16
            java.lang.String r9 = r8.f12627a     // Catch: all -> 0x006e
            java.lang.String r10 = r7.f12627a     // Catch: all -> 0x006e
            r11 = 1
            r12 = 0
            r13 = r17
            if (r9 != r10) goto L_0x002f
            r10 = r20
            r9 = r11
            goto L_0x0032
        L_0x002f:
            r10 = r20
            r9 = r12
        L_0x0032:
            android.content.ContentValues r7 = d(r7, r9, r13, r10)     // Catch: all -> 0x006e
            com.oplus.aiunit.vision.x2b$a r9 = new com.oplus.aiunit.vision.x2b$a     // Catch: all -> 0x006e
            r9.<init>()     // Catch: all -> 0x006e
            r9.f6623a = r12     // Catch: all -> 0x006e
            r12 = 2
            int r12 = com.oplus.aiunit.vision.m99.i(r12)     // Catch: all -> 0x006e
            r9.b = r12     // Catch: all -> 0x006e
            com.oplus.aiunit.vision.rvb r12 = new com.oplus.aiunit.vision.rvb     // Catch: all -> 0x006e
            r12.<init>(r11, r7)     // Catch: all -> 0x006e
            r9.f = r12     // Catch: all -> 0x006e
            com.oplus.aiunit.vision.x2b r7 = new com.oplus.aiunit.vision.x2b     // Catch: all -> 0x006e
            r7.<init>(r9)     // Catch: all -> 0x006e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: all -> 0x006e
            r0.add(r7)     // Catch: all -> 0x006e
            goto L_0x0013
        L_0x0057:
            r6 = r19
            android.util.Pair r6 = s(r6, r0)     // Catch: all -> 0x006e
            com.oplus.aiunit.vision.np8 r0 = new com.oplus.aiunit.vision.np8     // Catch: all -> 0x006c
            r0.<init>(r2)     // Catch: all -> 0x006c
            com.oplus.aiunit.vision.kg8.c(r1, r4, r0)     // Catch: all -> 0x006c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x006c
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x006c
            goto L_0x007a
        L_0x006c:
            r0 = move-exception
            goto L_0x0070
        L_0x006e:
            r0 = move-exception
            r6 = r5
        L_0x0070:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x007a:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0089
            com.oplus.aiunit.vision.op8 r2 = new com.oplus.aiunit.vision.op8
            r2.<init>(r0)
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r1, r4, r5, r2, r0)
        L_0x0089:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn8.q(java.util.ArrayList, com.oplus.aiunit.vision.yn8$c, long, android.content.ContextWrapper, java.lang.String):android.util.Pair");
    }

    public static boolean r(int i2, String str) {
        Object obj;
        Closeable closeable;
        Cursor cursor;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = m99.i(i2);
            aVar.f = new String[]{"_id"};
            aVar.g = "_data = ?  AND feature IS NOT NULL";
            aVar.h = new String[]{str};
            aVar.m = new e93();
            closeable = (Closeable) new ebi(aVar).a();
            cursor = (Cursor) closeable;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor == null || cursor.getCount() <= 0) {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new pp8(r5), 4);
            }
            return false;
        }
        CloseableKt.closeFinally(closeable, null);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair s(android.content.ContextWrapper r5, java.util.ArrayList r6) {
        /*
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0053
            com.oplus.aiunit.vision.nz1$a r1 = new com.oplus.aiunit.vision.nz1$a     // Catch: all -> 0x0053
            r1.<init>()     // Catch: all -> 0x0053
            r2 = 0
            r1.f6623a = r2     // Catch: all -> 0x0053
            r1.b(r6)     // Catch: all -> 0x0053
            com.oplus.aiunit.vision.nz1 r6 = new com.oplus.aiunit.vision.nz1     // Catch: all -> 0x0053
            r6.<init>(r1)     // Catch: all -> 0x0053
            com.oplus.aiunit.vision.oz1[] r6 = r6.a()     // Catch: all -> 0x0053
            r1 = 2
            int r1 = com.oplus.aiunit.vision.m99.i(r1)     // Catch: all -> 0x0053
            com.oplus.aiunit.vision.u7n.b(r0, r1, r2)     // Catch: all -> 0x0053
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0053
            int r1 = com.oplus.aiunit.vision.at8.f2072a     // Catch: all -> 0x0053
            java.lang.String r1 = "pref_last_manual_group_time_key"
            com.oplus.aiunit.vision.r8j.k(r5, r0, r1, r3)     // Catch: all -> 0x0053
            int r5 = r6.length     // Catch: all -> 0x0053
            if (r5 <= 0) goto L_0x003c
            android.util.Pair r6 = new android.util.Pair     // Catch: all -> 0x0053
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: all -> 0x0053
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x0053
            r6.<init>(r5, r1)     // Catch: all -> 0x0053
            goto L_0x004a
        L_0x003c:
            android.util.Pair r6 = new android.util.Pair     // Catch: all -> 0x0053
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: all -> 0x0053
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: all -> 0x0053
            r6.<init>(r5, r1)     // Catch: all -> 0x0053
        L_0x004a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0051
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0051
            goto L_0x005f
        L_0x0051:
            r5 = move-exception
            goto L_0x0055
        L_0x0053:
            r5 = move-exception
            r6 = r0
        L_0x0055:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x005f:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x0071
            com.oplus.aiunit.vision.sp8 r1 = new com.oplus.aiunit.vision.sp8
            r1.<init>(r5)
            r5 = 4
            java.lang.String r2 = "GalleryScanPersonPetProviderHelper"
            r3 = 3
            com.oplus.aiunit.vision.kg8.s(r2, r3, r0, r1, r5)
        L_0x0071:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn8.s(android.content.ContextWrapper, java.util.ArrayList):android.util.Pair");
    }

    @JvmStatic
    public static final void t(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        boolean z;
        boolean z2;
        Object obj;
        StringBuilder c2 = c(arrayList);
        StringBuilder c3 = c(arrayList2);
        StringBuilder sb = new StringBuilder();
        if (c2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append("(person_group_ids IS '' OR person_group_ids IS NULL)");
        } else {
            sb.append("person_group_ids = '" + ((Object) c2) + '\'');
        }
        StringBuilder sb2 = new StringBuilder();
        if (c3.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            sb2.append("(pet_group_ids IS '' OR pet_group_ids IS NULL)");
        } else {
            sb2.append("pet_group_ids = '" + ((Object) c3) + '\'');
        }
        StringBuilder sb3 = new StringBuilder();
        Pattern pattern = m65.f7057a;
        sb3.append(sb.toString() + " AND " + ((Object) sb2) + " AND _data IS NOT '' AND _data IS NOT NULL AND (invalid IN (0,4)) AND is_recycled = 0 ");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = m99.i(2);
            aVar.f = new String[]{m99.c(2), "_data", "merge_group_name", "score", "is_disband"};
            aVar.g = sb3.toString();
            aVar.m = new e93();
            Closeable closeable = (Closeable) new ebi(aVar).a();
            Cursor cursor = (Cursor) closeable;
            if (cursor == null || cursor.getCount() <= 0) {
                kg8.H("GalleryScanPersonPetProviderHelper", 3, tp8.INSTANCE);
            } else {
                int columnIndex = cursor.getColumnIndex("merge_group_id");
                int columnIndex2 = cursor.getColumnIndex("_data");
                int columnIndex3 = cursor.getColumnIndex("merge_group_name");
                int columnIndex4 = cursor.getColumnIndex("score");
                int columnIndex5 = cursor.getColumnIndex("is_disband");
                while (cursor.moveToNext()) {
                    long j2 = cursor.getLong(columnIndex);
                    String string = cursor.getString(columnIndex2);
                    String string2 = cursor.getString(columnIndex3);
                    float f2 = cursor.getFloat(columnIndex4);
                    int i2 = cursor.getInt(columnIndex5);
                    c cVar = new c(null);
                    cVar.b = j2;
                    cVar.f12627a = string;
                    Intrinsics.checkNotNull(string2);
                    Intrinsics.checkNotNullParameter(string2, "<set-?>");
                    cVar.c = string2;
                    cVar.d = Float.valueOf(f2);
                    cVar.h = i2;
                    arrayList3.add(cVar);
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new up8(r0), 4);
        }
    }

    @JvmStatic
    public static final boolean u(int i2, long j2, boolean z) {
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = m99.i(i2);
            aVar.e.put("no-notify", "1");
            aVar.g = "_id = " + j2;
            aVar.f = new s7a(z) { // from class: com.oplus.aiunit.vision.rn8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f9545a;

                {
                    this.f9545a = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r2 = (Void) obj;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_chosen", Integer.valueOf(this.f9545a ? 1 : 0));
                    return contentValues;
                }
            };
            new h6n(aVar).a();
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new n(c2), 4);
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean v(long j2, boolean z) {
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.e.put("no-notify", "1");
            aVar.g = "_id = " + j2;
            aVar.f = new s7a(z) { // from class: com.oplus.aiunit.vision.xn8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f12197a;

                {
                    this.f12197a = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r2 = (Void) obj;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_default_cover", Boolean.valueOf(this.f12197a));
                    return contentValues;
                }
            };
            new h6n(aVar).a();
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new yp8(c2), 4);
            }
            return false;
        }
    }

    @JvmStatic
    public static final void w(int i2, ArrayList arrayList, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        ArrayList arrayList2;
        Closeable closeable;
        Cursor cursor;
        long j2;
        boolean z3;
        Intrinsics.checkNotNullParameter(arrayList, "groupIdList");
        if (arrayList.isEmpty()) {
            kg8.H("GalleryScanPersonPetProviderHelper", 3, zp8.INSTANCE);
            return;
        }
        kg8.c("GalleryScanPersonPetProviderHelper", 3, new aq8(arrayList.size()));
        int i3 = m99.i(i2);
        if (z2) {
            long currentTimeMillis = System.currentTimeMillis();
            long l2 = l(i2);
            ArrayList arrayList3 = new ArrayList();
            String f2 = m99.f(i2);
            int i4 = 1;
            try {
                Result.Companion companion = Result.Companion;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    long longValue = ((Number) it.next()).longValue();
                    ContentValues contentValues = new ContentValues();
                    if (longValue > LockFreeTaskQueueCore.HEAD_MASK) {
                        j2 = l2 + 1;
                    } else {
                        j2 = l2;
                        l2 = longValue;
                    }
                    contentValues.put("group_id", Long.valueOf(l2));
                    contentValues.put("is_manual", (Integer) 1);
                    contentValues.put("manual_date", Long.valueOf(currentTimeMillis));
                    if (!z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    contentValues.put("is_hide", Boolean.valueOf(z3));
                    if (!bq4.e("feature_is_support_pet_classify", false, 6)) {
                        if (z) {
                            contentValues.put("group_visible", (Integer) 1);
                        } else {
                            contentValues.put("group_visible", (Integer) 2);
                        }
                    }
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = i3;
                    aVar.e.put("no-notify", "1");
                    aVar.f = new pci(2, contentValues);
                    aVar.g = f2 + " = ? ";
                    aVar.h = new String[]{String.valueOf(longValue)};
                    h6n h6n = new h6n(aVar);
                    Intrinsics.checkNotNull(h6n);
                    arrayList3.add(h6n);
                    l2 = j2;
                }
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(arrayList3);
                oz1[] a2 = new nz1(aVar2).a();
                u7n.b(null, i3, 0);
                int length = a2.length;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                int i5 = at8.f2072a;
                r8j.k(context, null, "pref_last_manual_group_time_key", currentTimeMillis);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new lq8(r0), 4);
            }
            try {
                String[] strArr = {"merge_group_id", m99.d(i2)};
                arrayList2 = new ArrayList();
                ebi.a aVar3 = new ebi.a();
                aVar3.f6623a = 0;
                aVar3.b = 46;
                aVar3.f = strArr;
                aVar3.g = m99.d(i2) + " IS NOT '' AND " + m99.d(i2) + " IS NOT NULL";
                aVar3.m = new e93();
                closeable = (Closeable) j35.b.c(new ebi(aVar3));
                cursor = (Cursor) closeable;
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            if (!(cursor == null || cursor.getCount() == 0)) {
                int columnIndex = cursor.getColumnIndex("merge_group_id");
                int columnIndex2 = cursor.getColumnIndex(m99.d(i2));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (cursor.moveToNext()) {
                    ArrayList arrayList4 = new ArrayList();
                    long j3 = cursor.getLong(columnIndex);
                    String string = cursor.getString(columnIndex2);
                    Intrinsics.checkNotNull(string);
                    String[] strArr2 = new String[i4];
                    strArr2[0] = ",";
                    ArrayList arrayList5 = new ArrayList();
                    for (String str : StringsKt__StringsKt.split$default(string, strArr2, false, 0, 6, (Object) null)) {
                        Long longOrNull = StringsKt.toLongOrNull(str);
                        if (longOrNull != null) {
                            arrayList5.add(longOrNull);
                        }
                    }
                    arrayList4.addAll(CollectionsKt.toMutableList((Collection) arrayList5));
                    linkedHashMap.put(Long.valueOf(j3), arrayList4);
                    i4 = 1;
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    long longValue2 = ((Number) entry.getKey()).longValue();
                    for (Number number : (List) entry.getValue()) {
                        if (arrayList.contains(Long.valueOf(number.longValue()))) {
                            arrayList2.add(Long.valueOf(longValue2));
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                Pattern pattern = m65.f7057a;
                sb2.append("(invalid IN (0,4))");
                sb2.append(" AND is_recycled = 0  AND ");
                sb.append(sb2.toString());
                sb.append(m65.E("merge_group_id", arrayList2));
                kg8.c("GalleryScanPersonPetProviderHelper", 3, new jo8(arrayList, sb));
                ld5.a aVar4 = new ld5.a();
                aVar4.f6623a = 0;
                aVar4.b = 47;
                aVar4.e.put("no-notify", "0");
                aVar4.f = sb.toString();
                obj2 = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar4))));
                Throwable r02 = Result.m102exceptionOrNullimpl(obj2);
                if (r02 != null) {
                    kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new ko8(r02), 4);
                    return;
                }
                return;
            }
            CloseableKt.closeFinally(closeable, null);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(27:100|25|(30:30|102|31|32|98|33|52|(1:54)(1:55)|56|57|(4:60|(1:112)(2:62|111)|63|58)|110|64|90|65|66|94|67|68|69|108|70|106|71|(1:73)(1:74)|75|76|86|(1:88)|89)|37|38|39|57|(1:58)|110|64|90|65|66|94|67|68|69|108|70|106|71|(0)(0)|75|76|86|(0)|89) */
    /* JADX WARNING: Can't wrap try/catch for region: R(36:6|(1:8)(1:9)|10|96|11|(3:13|(1:17)|18)|19|(1:23)|24|100|25|(30:30|102|31|32|98|33|52|(1:54)(1:55)|56|57|(4:60|(1:112)(2:62|111)|63|58)|110|64|90|65|66|94|67|68|69|108|70|106|71|(1:73)(1:74)|75|76|86|(1:88)|89)|37|38|39|57|(1:58)|110|64|90|65|66|94|67|68|69|108|70|106|71|(0)(0)|75|76|86|(0)|89) */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x022c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x022d, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x022f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0231, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0232, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0234, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0235, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0236, code lost:
        r13 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0237, code lost:
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
        r4 = r13;
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0215 A[Catch: all -> 0x022c, TryCatch #8 {all -> 0x022c, blocks: (B:71:0x0210, B:74:0x0215, B:75:0x021b), top: B:106:0x0210 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0248  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean x(java.util.ArrayList r20, int r21, long r22, boolean r24) {
        /*
        // Method dump skipped, instructions count: 596
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn8.x(java.util.ArrayList, int, long, boolean):boolean");
    }

    public static void y(e eVar, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("_data = '");
        c cVar = eVar.b;
        if (cVar != null) {
            str = cVar.f12627a;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("'");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = m99.i(2);
        aVar.e.put("no-notify", "1");
        aVar.f = new on8();
        aVar.g = sb.toString();
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNull(h6n);
        arrayList.add(h6n);
    }

    public static void z(e eVar, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("_data = '");
        c cVar = eVar.f12629a;
        if (cVar != null) {
            str = cVar.f12627a;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("'");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = m99.i(2);
        aVar.e.put("no-notify", "1");
        aVar.f = new nn8();
        aVar.g = sb.toString();
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNull(h6n);
        arrayList.add(h6n);
    }
}
