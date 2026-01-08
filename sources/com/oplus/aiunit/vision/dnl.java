package com.oplus.aiunit.vision;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SyncLinkTrackProcessor.kt */
@SourceDebugExtension({"SMAP\nSyncLinkTrackProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncLinkTrackProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,715:1\n1#2:716\n1#2:720\n215#3,2:717\n574#3:719\n1864#4,3:721\n1855#4,2:724\n1549#4:726\n1620#4,3:727\n1855#4,2:732\n37#5,2:730\n*S KotlinDebug\n*F\n+ 1 SyncLinkTrackProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackProcessor\n*L\n191#1:720\n180#1:717,2\n191#1:719\n191#1:721,3\n453#1:724,2\n554#1:726\n554#1:727,3\n564#1:732,2\n554#1:730,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dnl {

    /* renamed from: a  reason: collision with root package name */
    public final tml f3346a;
    public final Context b;
    public final Function0<Boolean> c;
    public final HashMap<String, String> d;
    public final HashMap<String, HashMap<Integer, Integer>> f;
    public final ArrayList<String> g;
    public int i;
    public final HashMap<String, String> e = new HashMap<>();
    public final Lazy h = LazyKt.lazy(m.INSTANCE);

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f3347a;
        public final String b;
        public final String c;
        public final String d;

        public a(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "function");
            Intrinsics.checkNotNullParameter(str3, "caseWhenValue");
            Intrinsics.checkNotNullParameter(str4, "thenValue");
            this.f3347a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        public final String a() {
            return this.b + "(case when (" + this.c + ") then " + this.d + " else NULL end) as " + this.f3347a;
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        @SerializedName("sysVersionNullCount")

        /* renamed from: a  reason: collision with root package name */
        private final int f3348a;
        @SerializedName("sysRecordIdNullCount")
        private final int b;

        public b(int i, int i2) {
            this.f3348a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f3348a == bVar.f3348a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f3348a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ExceptionInfo(sysVersionInvalidCount=");
            sb.append(this.f3348a);
            sb.append(", metadataInvalidCount=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class c {
        @SerializedName("ordinaryCount")

        /* renamed from: a  reason: collision with root package name */
        private final int f3349a;
        @SerializedName("recycleCount")
        private final int b;
        @SerializedName("ordinaryPhotoCount")
        private final int c;
        @SerializedName("ordinaryVideoCount")
        private final int d;
        @SerializedName("recyclePhotoCount")
        private final int e;
        @SerializedName("recycleVideoCount")
        private final int f;
        @SerializedName("currentAbandonThumbnailCount")
        private final int g;

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f3349a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f3349a == cVar.f3349a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f3349a) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NormalInfo(notRecycleUploadCount=");
            sb.append(this.f3349a);
            sb.append(", recycleUploadCount=");
            sb.append(this.b);
            sb.append(", notRecycleUploadImageCount=");
            sb.append(this.c);
            sb.append(", notRecycleUploadVideoCount=");
            sb.append(this.d);
            sb.append(", recycleUploadImageCount=");
            sb.append(this.e);
            sb.append(", recycleUploadVideoCount=");
            sb.append(this.f);
            sb.append(", currentAbandonThumbnailCount=");
            return kj1.a(sb, this.g, ')');
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class d {
        @SerializedName("normalInfo")

        /* renamed from: a  reason: collision with root package name */
        private final c f3350a;
        @SerializedName("exceptionInfo")
        private final b b;

        public d(c cVar, b bVar) {
            Intrinsics.checkNotNullParameter(cVar, "normalInfo");
            Intrinsics.checkNotNullParameter(bVar, "exceptionInfo");
            this.f3350a = cVar;
            this.b = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f3350a, dVar.f3350a) && Intrinsics.areEqual(this.b, dVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f3350a.hashCode() * 31);
        }

        public final String toString() {
            return "ReportInfo(normalInfo=" + this.f3350a + ", exceptionInfo=" + this.b + ')';
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCloudConditionAllow;
        final /* synthetic */ boolean $isGalleryForeground;
        final /* synthetic */ int $result;
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, boolean z, boolean z2, dnl dnl) {
            super(0);
            this.$result = i;
            this.$isCloudConditionAllow = z;
            this.$isGalleryForeground = z2;
            this.this$0 = dnl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkCondition, result=");
            sb.append(this.$result);
            sb.append(", cloudAllow=");
            sb.append(this.$isCloudConditionAllow);
            sb.append(", foregroundAllow=");
            sb.append(!this.$isGalleryForeground);
            sb.append(", sceneAllow=");
            sb.append(!((Boolean) this.this$0.h.getValue()).booleanValue());
            return sb.toString();
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(dnl dnl, Context context) {
            super(1);
            this.this$0 = dnl;
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            dnl dnl = this.this$0;
            dnl.getClass();
            kg8.e("SyncLinkTrackProcessor", "fillSyncWaitUploadInfo", null);
            Pattern pattern = m65.f7057a;
            ArrayList arrayListOf = CollectionsKt.arrayListOf(new a("uwic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", "1"), new a("uwvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3  AND  (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", "1"));
            ArrayList arrayListOf2 = CollectionsKt.arrayListOf(new a("uwis", "sum", "media_type  =  1  AND  (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), new a("uwvs", "sum", "media_type  =  3  AND  (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            String F = m65.F("bucket_id", nll.h(false));
            dnl.g(dnl, arrayListOf, F, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf2, F, 0, 0, null, 28);
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(dnl dnl, Context context) {
            super(1);
            this.this$0 = dnl;
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            dnl dnl = this.this$0;
            dnl.getClass();
            kg8.e("SyncLinkTrackProcessor", "fillSyncAlbumOpenCount", null);
            ArrayList arrayListOf = CollectionsKt.arrayListOf(new a("aic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1", "1"), new a("avc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3", "1"));
            ArrayList arrayListOf2 = CollectionsKt.arrayListOf(new a("ais", "sum", "media_type  =  1", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), new a("avs", "sum", "media_type  =  3", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            String F = m65.F("bucket_id", nll.h(false));
            dnl.g(dnl, arrayListOf, F, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf2, F, 0, 0, null, 28);
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(dnl dnl, Context context) {
            super(1);
            this.this$0 = dnl;
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            dnl dnl = this.this$0;
            dnl.getClass();
            kg8.e("SyncLinkTrackProcessor", "fillSyncCloseCount", null);
            boolean z = false;
            ArrayList h = nll.h(false);
            if (h == null || h.isEmpty()) {
                z = true;
            }
            if (z) {
                HashMap<String, String> hashMap = dnl.e;
                hashMap.put("acic", "0");
                hashMap.put("acis", "0");
                hashMap.put("acvc", "0");
                hashMap.put("acvs", "0");
                return;
            }
            ArrayList arrayListOf = CollectionsKt.arrayListOf(new a("acic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1", "1"), new a("acvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3", "1"));
            ArrayList arrayListOf2 = CollectionsKt.arrayListOf(new a("acis", "sum", "media_type  =  1", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), new a("acvs", "sum", "media_type  =  3", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            String E = m65.E("bucket_id", h);
            if3.b("fillSyncAlbumCloseCount, albumSwitchOffSelection=", E, "SyncLinkTrackProcessor", null);
            dnl.g(dnl, arrayListOf, E, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf2, E, 0, 0, null, 28);
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(dnl dnl) {
            super(1);
            this.this$0 = dnl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            dnl dnl = this.this$0;
            dnl.getClass();
            kg8.e("SyncLinkTrackProcessor", "fillSyncAlbumMetadataCount", null);
            dnl.g(dnl, CollectionsKt.arrayListOf(new a("arc", GalleryOpenProvider.COLUMN_COUNT, GalleryOpenProvider.STRING_TRUE, "1"), new a("abc", GalleryOpenProvider.COLUMN_COUNT, "_operation  !=  0  AND  _operation  <  20", "1")), null, 2, 4, null, 16);
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ dnl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(dnl dnl) {
            super(1);
            this.this$0 = dnl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            dnl dnl = this.this$0;
            dnl.getClass();
            kg8.e("SyncLinkTrackProcessor", "fillMediaFileCount", null);
            String str = "  AND  " + m65.w("local_media");
            String str2 = "  AND  " + m65.q("local_media");
            ArrayList arrayListOf = CollectionsKt.arrayListOf(new a("tic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1", "1"), new a("tis", "sum", "media_type  =  1", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), new a("tvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3", "1"), new a("tvs", "sum", "media_type  =  3", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            ArrayList arrayListOf2 = CollectionsKt.arrayListOf(new a("ric", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  1", str), "1"), new a("rvc", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  3", str), "1"), new a("nric", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  1", str2), "1"), new a("nrvc", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  3", str2), "1"));
            ArrayList arrayListOf3 = CollectionsKt.arrayListOf(new a("mdric", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", "1"), new a("mdrvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", "1"), new a("mdbic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  _operation  !=  0", "1"), new a("mdbvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  _operation  !=  0", "1"));
            ArrayList arrayListOf4 = CollectionsKt.arrayListOf(new a("dtic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  2", "1"), new a("dcic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  4", "1"), new a("doic", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  8", "1"), new a("dtvc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  2", "1"), new a("dovc", GalleryOpenProvider.COLUMN_COUNT, "media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  8", "1"), new a(MapBundleKey.MapObjKey.OBJ_DIS, "sum", "media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  8", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), new a("dvs", "sum", "media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)  AND  local_file_status  =  8", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            dnl.g(dnl, arrayListOf, null, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf2, null, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf3, null, 0, 0, null, 28);
            dnl.g(dnl, arrayListOf4, null, 0, 0, null, 28);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SyncLinkTrackProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackProcessor\n*L\n1#1,328:1\n191#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class k<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Number) t).intValue()), Integer.valueOf(((Number) t2).intValue()));
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ HashMap<Integer, Integer> $countMap;
        final /* synthetic */ String $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, HashMap<Integer, Integer> hashMap) {
            super(0);
            this.$key = str;
            this.$countMap = hashMap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("formatResultInfo, code=");
            Lazy lazy = sml.f9996a;
            sb.append(sml.a(this.$key));
            sb.append(", count=");
            sb.append(this.$countMap.size());
            return sb.toString();
        }
    }

    /* compiled from: SyncLinkTrackProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(mfj.a(false));
        }
    }

    public dnl(tml tml, Context context, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(tml, "syncLinkTrackEntity");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3346a = tml;
        this.b = context;
        this.c = function0;
        this.d = new HashMap<>(tml.f10423a);
        this.f = new HashMap<>(tml.b);
        this.g = new ArrayList<>((List) tml.c.getValue());
    }

    public static final String a(dnl dnl) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        dnl.getClass();
        try {
            Result.Companion companion = Result.Companion;
            HashMap h2 = dnl.h();
            String str = (String) h2.get("KEY_NOT_RECYCLE_UPLOAD_IMAGE_COUNT");
            int i8 = 0;
            if (str != null) {
                i2 = Integer.parseInt(str);
            } else {
                i2 = 0;
            }
            String str2 = (String) h2.get("KEY_NOT_RECYCLE_UPLOAD_VIDEO_COUNT");
            if (str2 != null) {
                i3 = Integer.parseInt(str2);
            } else {
                i3 = 0;
            }
            String str3 = (String) h2.get("KEY_RECYCLE_UPLOAD_IMAGE_COUNT");
            if (str3 != null) {
                i4 = Integer.parseInt(str3);
            } else {
                i4 = 0;
            }
            String str4 = (String) h2.get("KEY_RECYCLE_UPLOAD_VIDEO_COUNT");
            if (str4 != null) {
                i5 = Integer.parseInt(str4);
            } else {
                i5 = 0;
            }
            String str5 = dnl.d.get("catc");
            if (str5 != null) {
                Intrinsics.checkNotNull(str5);
                i6 = Integer.parseInt(str5);
            } else {
                i6 = 0;
            }
            c cVar = new c(i2 + i3, i4 + i5, i2, i3, i4, i5, i6);
            String str6 = (String) h2.get("KEY_SYS_VERSION_NULL_COUNT");
            if (str6 != null) {
                i7 = Integer.parseInt(str6);
            } else {
                i7 = 0;
            }
            String str7 = (String) h2.get("KEY_METADATA_ID_NULL_COUNT");
            if (str7 != null) {
                i8 = Integer.parseInt(str7);
            }
            return ydb.h(new d(cVar, new b(i7, i8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.o("SyncLinkTrackProcessor", "fillSdkReportInfo error:", c2);
            }
            return null;
        }
    }

    public static String c(long j2) {
        return gg8.b(new Object[]{Float.valueOf(((float) j2) / 1048576.0f)}, 1, "%.1f", "format(...)");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x002f A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:14:0x001d, B:17:0x0023, B:23:0x002f, B:24:0x0034, B:25:0x0047, B:26:0x0055, B:28:0x005b, B:29:0x0069, B:31:0x007b, B:35:0x008e, B:51:0x00e0, B:54:0x00ef, B:55:0x00f5, B:32:0x007d, B:34:0x0086, B:36:0x0093, B:38:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00ad, B:46:0x00bc, B:47:0x00ca, B:49:0x00d2, B:50:0x00de), top: B:62:0x001d }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0034 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:14:0x001d, B:17:0x0023, B:23:0x002f, B:24:0x0034, B:25:0x0047, B:26:0x0055, B:28:0x005b, B:29:0x0069, B:31:0x007b, B:35:0x008e, B:51:0x00e0, B:54:0x00ef, B:55:0x00f5, B:32:0x007d, B:34:0x0086, B:36:0x0093, B:38:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00ad, B:46:0x00bc, B:47:0x00ca, B:49:0x00d2, B:50:0x00de), top: B:62:0x001d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(com.oplus.aiunit.vision.dnl r8, java.util.ArrayList r9, java.lang.String r10, int r11, int r12, java.util.HashMap r13, int r14) {
        /*
        // Method dump skipped, instructions count: 276
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dnl.g(com.oplus.aiunit.vision.dnl, java.util.ArrayList, java.lang.String, int, int, java.util.HashMap, int):void");
    }

    public static void i(String str, HashMap hashMap) {
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            hashMap.put(str, c(e8k.k(str2)));
        }
    }

    public final void b(Function1<? super Integer, Unit> function1) {
        boolean z;
        if (this.i == 0) {
            int i2 = 0;
            Function0<Boolean> function0 = this.c;
            if (function0 != null) {
                z = function0.invoke().booleanValue();
            } else {
                z = false;
            }
            boolean c2 = nt.c();
            if (!z || ((Boolean) this.h.getValue()).booleanValue()) {
                i2 = -1;
            } else if (c2) {
                i2 = 1;
            }
            this.i = i2;
            if (i2 == 0) {
                function1.invoke(Integer.valueOf(i2));
            } else {
                kg8.c("SyncLinkTrackProcessor", 3, new e(i2, z, c2, this));
            }
        }
    }

    public final void d(Context context) {
        b(new f(this, context));
        b(new g(this, context));
        b(new h(this, context));
        b(new i(this));
        b(new j(this));
    }

    public final String e(String str) {
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, Integer> hashMap = this.f.get(str);
        if (hashMap == null) {
            return null;
        }
        kg8.i("SyncLinkTrackProcessor", new l(str, hashMap), 2);
        int i2 = 0;
        for (Object obj : MapsKt.toSortedMap(hashMap, new k()).entrySet()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            Integer num = (Integer) entry.getKey();
            Integer num2 = (Integer) entry.getValue();
            Intrinsics.checkNotNull(num);
            sb.append(num.intValue());
            sb.append("-");
            Intrinsics.checkNotNull(num2);
            sb.append(num2.intValue());
            if (i2 != hashMap.size() - 1) {
                sb.append(",");
            }
            i2 = i3;
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x022b A[LOOP:0: B:42:0x0225->B:44:0x022b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0302  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x031c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.zml f(int r53) {
        /*
        // Method dump skipped, instructions count: 1690
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dnl.f(int):com.oplus.aiunit.vision.zml");
    }

    public final HashMap h() {
        kg8.e("SyncLinkTrackProcessor", "querySdkReportInfo", null);
        String str = "  AND  " + m65.w(null);
        String str2 = "  AND  " + m65.q(null);
        ArrayList arrayListOf = CollectionsKt.arrayListOf(new a("KEY_NOT_RECYCLE_UPLOAD_IMAGE_COUNT", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", str2), "1"), new a("KEY_NOT_RECYCLE_UPLOAD_VIDEO_COUNT", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", str2), "1"));
        ArrayList arrayListOf2 = CollectionsKt.arrayListOf(new a("KEY_RECYCLE_UPLOAD_IMAGE_COUNT", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  1  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", str), "1"), new a("KEY_RECYCLE_UPLOAD_VIDEO_COUNT", GalleryOpenProvider.COLUMN_COUNT, lda.b("media_type  =  3  AND  (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", str), "1"));
        a aVar = new a("KEY_SYS_VERSION_NULL_COUNT", GalleryOpenProvider.COLUMN_COUNT, "_sys_version is null and (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)", "1");
        Intrinsics.checkNotNullExpressionValue("(_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", "getNoncloudDataWhere(...)");
        ArrayList arrayListOf3 = CollectionsKt.arrayListOf(aVar, new a("KEY_METADATA_ID_NULL_COUNT", GalleryOpenProvider.COLUMN_COUNT, "(_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)", "1"));
        HashMap hashMap = new HashMap();
        g(this, arrayListOf, null, 0, 0, hashMap, 12);
        g(this, arrayListOf2, null, 0, 0, hashMap, 12);
        g(this, arrayListOf3, null, 0, 0, hashMap, 12);
        return hashMap;
    }
}
