package com.oplus.gallery.framework.abilities.ocloudsync.statistics;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.core.provider.FontsContractCompat;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ln0;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.ru3;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.ut1;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.xkc;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.ykc;
import com.oplus.aiunit.vision.yla;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.ImageFileMetaData;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncTrackHelper.kt */
@SourceDebugExtension({"SMAP\nCloudSyncTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1527:1\n1855#2,2:1528\n1855#2,2:1531\n1549#2:1535\n1620#2,3:1536\n1549#2:1539\n1620#2,3:1540\n766#2:1543\n857#2,2:1544\n1549#2:1546\n1620#2,3:1547\n766#2:1550\n857#2,2:1551\n1549#2:1553\n1620#2,3:1554\n1549#2:1557\n1620#2,3:1558\n1603#2,9:1561\n1855#2:1570\n1856#2:1572\n1612#2:1573\n81#3:1530\n81#3:1533\n81#3:1534\n81#3:1574\n1#4:1571\n*S KotlinDebug\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper\n*L\n548#1:1528,2\n638#1:1531,2\n718#1:1535\n718#1:1536,3\n731#1:1539\n731#1:1540,3\n743#1:1543\n743#1:1544,2\n771#1:1546\n771#1:1547,3\n1108#1:1550\n1108#1:1551,2\n1162#1:1553\n1162#1:1554,3\n1266#1:1557\n1266#1:1558,3\n1297#1:1561,9\n1297#1:1570\n1297#1:1572\n1297#1:1573\n550#1:1530\n640#1:1533\n683#1:1534\n1399#1:1574\n1297#1:1571\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncTrackHelper extends do1 {

    /* renamed from: a  reason: collision with root package name */
    public static final SimpleDateFormat f14198a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    public static final String b = OplusEnvironment.g();
    public static final String[] c = {"min(date_added)", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME};
    public static final String[] d = {"max(date_added)", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME};
    public static final String e = oj5.i.f8082a;
    public static final HashMap<Integer, c> f = new HashMap<>();
    public static final HashMap<Integer, c> g = new HashMap<>();

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("sysRecordId")

        /* renamed from: a  reason: collision with root package name */
        private final String f14199a;
        @SerializedName("actualPictureCount")
        private final Integer b;
        @SerializedName("videoCount")
        private final Integer c;

        public a(Integer num, Integer num2, String str) {
            this.f14199a = str;
            this.b = num;
            this.c = num2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14199a, aVar.f14199a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            String str = this.f14199a;
            int i3 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = i * 31;
            Integer num = this.b;
            if (num == null) {
                i2 = 0;
            } else {
                i2 = num.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            Integer num2 = this.c;
            if (num2 != null) {
                i3 = num2.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlbumLocalEntry(sysRecordId=");
            sb.append(this.f14199a);
            sb.append(", actualPictureCount=");
            sb.append(this.b);
            sb.append(", videoCount=");
            return wr3.b(sb, this.c, ')');
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        @SerializedName("failReason")

        /* renamed from: a  reason: collision with root package name */
        private final int f14200a;
        @SerializedName("sysRecordId")
        private final MediaLocalEntry b;

        public b(int i, MediaLocalEntry mediaLocalEntry) {
            Intrinsics.checkNotNullParameter(mediaLocalEntry, "mediaLocalEntry");
            this.f14200a = i;
            this.b = mediaLocalEntry;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f14200a == bVar.f14200a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f14200a) * 31);
        }

        public final String toString() {
            return "BackupFailMediaFileMetaData(failReason=" + this.f14200a + ", mediaLocalEntry=" + this.b + ')';
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f14201a;
        public final int b;
        public final Integer c;
        public final String d;

        public c(String str, Integer num, int i, int i2) {
            this.f14201a = i;
            this.b = i2;
            this.c = num;
            this.d = str;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14201a == (cVar = (c) obj).f14201a && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.b, Integer.hashCode(this.f14201a) * 31, 31);
            int i2 = 0;
            Integer num = this.c;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            int i3 = (a2 + i) * 31;
            String str = this.d;
            if (str != null) {
                i2 = str.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ErrorSceneEntry(type=");
            sb.append(this.f14201a);
            sb.append(", subtype=");
            sb.append(this.b);
            sb.append(", reason=");
            sb.append(this.c);
            sb.append(", msg=");
            return q15.a(sb, this.d, ')');
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d {
        @SerializedName("media")

        /* renamed from: a  reason: collision with root package name */
        private final List<MediaLocalEntry> f14202a;
        @SerializedName(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM)
        private final List<a> b;

        public d(List<MediaLocalEntry> list, List<a> list2) {
            this.f14202a = list;
            this.b = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f14202a, dVar.f14202a) && Intrinsics.areEqual(this.b, dVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            List<MediaLocalEntry> list = this.f14202a;
            int i2 = 0;
            if (list == null) {
                i = 0;
            } else {
                i = list.hashCode();
            }
            int i3 = i * 31;
            List<a> list2 = this.b;
            if (list2 != null) {
                i2 = list2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LocalDetailsEntry(mediaLocalEntryList=");
            sb.append(this.f14202a);
            sb.append(", albumLocalEntryList=");
            return irl.a(sb, this.b, ')');
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final String f14203a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public e(int i, int i2, long j, int i3, String str) {
            Intrinsics.checkNotNullParameter(str, "dirName");
            this.f14203a = str;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f14203a, eVar.f14203a) && this.b == eVar.b && this.c == eVar.c && this.d == eVar.d && this.e == eVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + u8b.a(this.d, l65.a(this.c, l65.a(this.b, this.f14203a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("[name=");
            xr4.c(que.b, this.f14203a, sb, ",dataSize=");
            sb.append(this.b);
            sb.append(",switchState=");
            sb.append(this.c);
            sb.append(",modifyTime=");
            sb.append(this.d);
            sb.append(",dirSize=");
            return kj1.a(sb, this.e, ']');
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $behavior;
        final /* synthetic */ int $dialogType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2) {
            super(1);
            this.$dialogType = i;
            this.$behavior = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            singleTrack.putProperty("dialog_type", Integer.valueOf(this.$dialogType));
            ln0.a(this.$behavior, singleTrack, "dialog_behavior");
        }
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ c $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(c cVar) {
            super(1);
            this.$entry = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            singleTrack.putProperty("type", Integer.valueOf(this.$entry.f14201a));
            singleTrack.putProperty("subtype", Integer.valueOf(this.$entry.b));
            singleTrack.putProperty("reason", this.$entry.c);
            singleTrack.putProperty(NotificationCompat.CATEGORY_MESSAGE, this.$entry.d);
            singleTrack.save();
        }
    }

    static {
        oj5 oj5 = oj5.e;
    }

    public static void c(JsonObject jsonObject, String str, int i, String str2, List list) {
        String b2 = AccountManager.f14172a.c().b();
        if (i != 0) {
            jsonObject.addProperty(str, Integer.valueOf(i));
            List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar : list2) {
                arrayList.add(e(b2, aVar));
            }
            jsonObject.addProperty(str2, ydb.h(arrayList));
        }
    }

    public static MediaLocalEntry d(ykc ykc) {
        ImageFileMetaData imageFileMetaData;
        Long l;
        String str = null;
        if (TextUtils.isEmpty(ykc.getFields())) {
            kg8.l("CloudSyncTrackHelper", 3, "putBackupFailMediaFileMetaData fields == null", null);
            return null;
        }
        xkc xkc = (xkc) ydb.c(ykc.getFields(), xkc.class);
        if (xkc == null) {
            kg8.l("CloudSyncTrackHelper", 3, "putBackupFailMediaFileMetaData mediaFileFields == null", null);
            return null;
        }
        if (!TextUtils.isEmpty(xkc.e())) {
            imageFileMetaData = (ImageFileMetaData) ydb.c(xkc.e(), ImageFileMetaData.class);
        } else {
            imageFileMetaData = null;
        }
        String sysRecordId = ykc.getSysRecordId();
        if (imageFileMetaData != null) {
            l = Long.valueOf(imageFileMetaData.getMSize());
        } else {
            l = null;
        }
        Integer valueOf = Integer.valueOf(ykc.getSysStatus());
        String b2 = xkc.b();
        String c2 = xkc.c();
        String a2 = que.b.a(xkc.d());
        Long a3 = xkc.a();
        if (imageFileMetaData != null) {
            str = imageFileMetaData.toMaskSensitiveInfoJson();
        }
        MediaLocalEntry mediaLocalEntry = new MediaLocalEntry(sysRecordId, l, valueOf, b2, c2, a2, a3, str, xkc.f(), AccountManager.f14172a.c().b(), Long.valueOf(ykc.getSysVersion()), null, 2048, null);
        mediaLocalEntry.setItemId(ykc.b);
        return mediaLocalEntry;
    }

    public static MediaLocalEntry e(String str, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        boolean z;
        MediaLocalEntry mediaLocalEntry = new MediaLocalEntry(aVar.l, Long.valueOf(aVar.i()), Integer.valueOf(aVar.Y), aVar.k, aVar.h(), que.b.a(aVar.F), Long.valueOf(aVar.h), aVar.n(), Long.valueOf(aVar.R), str, Long.valueOf(aVar.P), Integer.valueOf(aVar.T));
        mediaLocalEntry.setItemId(Integer.valueOf(aVar.D));
        mediaLocalEntry.setRecycle(Integer.valueOf(aVar.w));
        String str2 = aVar.F;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            mediaLocalEntry.setFileExist(Boolean.valueOf(new tt7(aVar.F).e()));
        }
        return mediaLocalEntry;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (ykc ykc : CollectionsKt.take(arrayList, 20)) {
            MediaLocalEntry d2 = d(ykc);
            if (d2 != null) {
                arrayList2.add(d2);
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final String g(long j) {
        String format = f14198a.format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static ArrayList h(List list) {
        List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> take = CollectionsKt.take(list, 1000);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(take, 10));
        for (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar : take) {
            arrayList.add(aVar.l);
        }
        return arrayList;
    }

    public static int i(int i, String str) {
        Cursor e2;
        Cursor cursor;
        if3.b("[getMediaItemCount] selection ", str, "CloudSyncTrackHelper", null);
        try {
            e2 = ut1.e(3, i, (String[]) m65.n.clone(), str, null, null);
            cursor = e2;
        } catch (Exception e3) {
            kg8.o("CloudSyncTrackHelper", "[getMediaItemCount] exception ", e3);
        }
        if (cursor == null || !cursor.moveToFirst()) {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(e2, null);
            return 0;
        }
        int i2 = cursor.getInt(0);
        kg8.e("CloudSyncTrackHelper", "[getMediaItemCount] item count = " + i2, null);
        CloseableKt.closeFinally(e2, null);
        return i2;
    }

    public static List j(List list) {
        String b2 = AccountManager.f14172a.c().b();
        List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar : list2) {
            arrayList.add(e(b2, aVar));
        }
        return CollectionsKt.take(arrayList, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static boolean k(Context context, String str, long j) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Throwable th = null;
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (!(galleryApplication == 0 || (h7a = (h7a) galleryApplication.a(h7a.class)) == null)) {
            try {
                Long n7 = h7a.n7(0, str);
                if (n7 != null) {
                    if (System.currentTimeMillis() - n7.longValue() > j) {
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th2);
                }
            }
        }
        return false;
    }

    public static String l(String str, String[] strArr) {
        Cursor c2;
        Cursor cursor;
        String e2 = new oj5(str).e();
        try {
            c2 = ixb.f5668a.c(strArr, bic.a("date_added > 0 AND bucket_id = ", com.oplus.gallery.standard_lib.file.utils.a.e(e2)), null, null);
            cursor = c2;
        } catch (Exception e3) {
            kg8.o("CloudSyncTrackHelper", "[obtainDateAddedTime] exception ", e3);
        }
        if (cursor == null || !cursor.moveToFirst()) {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(c2, null);
            return null;
        }
        long j = cursor.getLong(0);
        String string = cursor.getString(1);
        String str2 = "{ Dir : " + que.b.a(e2) + " Date Added : " + g(j * ((long) 1000)) + ",  Display Name : " + gm5.f4648a.a(string) + "}";
        CloseableKt.closeFinally(c2, null);
        return str2;
    }

    @JvmStatic
    public static final void m(String str, int i, ykc ykc, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(str, "operatorType");
        Intrinsics.checkNotNullParameter(ykc, "mediaFileMetaData");
        Intrinsics.checkNotNullParameter(hashMap, "trackFailMediaFileMetaDataMap");
        MediaLocalEntry d2 = d(ykc);
        if (d2 != null) {
            List list = (List) hashMap.get(str);
            if (list == null) {
                list = new ArrayList();
            }
            if (list.isEmpty()) {
                hashMap.put(str, list);
            }
            if (list.size() <= 20) {
                list.add(new b(i, d2));
            }
        }
    }

    @JvmStatic
    public static final void n(int i, Integer num, String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            g.put(Integer.valueOf(i), new c(String.valueOf(num), Integer.valueOf(i), 202, 0));
        }
    }

    @JvmStatic
    public static final void o(int i, Long l, String str) {
        if (l != null && l.longValue() == 0) {
            c cVar = new c(str, Integer.valueOf(i), 201, 0);
            f.put(Integer.valueOf(i), cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v6. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r1v12. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v11 */
    public static void p(Context context) {
        GalleryApplication galleryApplication;
        yla yla;
        GalleryApplication galleryApplication2;
        yla yla2;
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<Integer, c> hashMap = f;
        Throwable th = null;
        if (!hashMap.isEmpty() && k(context, "last_time_track_sys_version_invalid", TextUtil.ONE_DAY)) {
            Collection<c> values = hashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            for (c cVar : values) {
                t(cVar);
            }
            hashMap.clear();
            if (context instanceof GalleryApplication) {
                galleryApplication2 = (GalleryApplication) context;
            } else {
                galleryApplication2 = th;
            }
            if (!(galleryApplication2 == 0 || (yla2 = (yla) galleryApplication2.a(yla.class)) == null)) {
                try {
                    yla2.U1(System.currentTimeMillis());
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        HashMap<Integer, c> hashMap2 = g;
        if (!hashMap2.isEmpty() && k(context, "last_time_track_sys_record_id_invalid", TextUtil.ONE_DAY)) {
            Collection<c> values2 = hashMap2.values();
            Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
            for (c cVar2 : values2) {
                t(cVar2);
            }
            hashMap2.clear();
            if (context instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) context;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0 && (yla = (yla) galleryApplication.a(yla.class)) != null) {
                try {
                    yla.Z1(System.currentTimeMillis());
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }

    public static void q(int i, ArrayList arrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "imageFileList");
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a) obj).T != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj);
                }
            }
            List j = j(arrayList2);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(FontsContractCompat.Columns.RESULT_CODE, Integer.valueOf(i));
            jsonObject.addProperty("error_metadata_list", ydb.h(j));
            String jsonElement = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
            u(2, "backup_batch_update_db_fail", "backup_metadata", jsonElement);
        }
    }

    @JvmStatic
    public static final void r(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "trackFailMediaFileMetaDataMap");
        if (!hashMap.isEmpty()) {
            String h = ydb.h(hashMap);
            if (h == null) {
                h = "";
            }
            u(0, "backup_local_operate_metadata_error", "backup_metadata", h);
        }
    }

    public static void s(int i, int i2) {
        do1.b("2006014035", new f(i, i2));
    }

    public static void t(c cVar) {
        kg8.e("CloudSyncTrackHelper", "trackErrorScene, entry=" + cVar, null);
        do1.b("2006014030", new g(cVar));
    }

    public static void u(int i, String str, String str2, String str3) {
        do1.b("2006014038", new ru3(str, i, str2, str3));
    }

    public static void v(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "imageFileList");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("global_id_list", ydb.h(h(arrayList)));
        String jsonElement = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
        u(0, "recovery_abandon_size_error", "recovery_metadata", jsonElement);
    }

    public static void w(String str, List list, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        Intrinsics.checkNotNullParameter(str, "errorType");
        Intrinsics.checkNotNullParameter(list, "imageDbFileList");
        Intrinsics.checkNotNullParameter(aVar, "imageNetFile");
        String b2 = AccountManager.f14172a.c().b();
        List j = j(list);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("recovery_conflict_local_file_list", ydb.h(j));
        jsonObject.addProperty("recovery_conflict_server_file", ydb.h(e(b2, aVar)));
        String jsonElement = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
        u(0, str, "recovery_metadata", jsonElement);
    }

    public static void x(List list, String str, String str2, Integer num, int i) {
        int i2;
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(list, "imageFileList");
        Intrinsics.checkNotNullParameter(str, "errorType");
        if (Intrinsics.areEqual(str, "recovery_local_delete_error")) {
            i2 = 2;
        } else if (Intrinsics.areEqual(str, "recovery_local_insert_error")) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar : list2) {
            arrayList.add(aVar.l);
        }
        List j = j(list);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("error_total_count", Integer.valueOf(list.size()));
        jsonObject.addProperty("error_metadata_list", ydb.h(j));
        if (!arrayList.isEmpty()) {
            jsonObject.addProperty("global_id_list", ydb.h(arrayList));
        }
        if (str2 != null) {
            jsonObject.addProperty("recovery_bulk_insert_error", str2);
        }
        if (num != null) {
            jsonObject.addProperty("recovery_batch_update_count", Integer.valueOf(num.intValue()));
        }
        String jsonElement = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
        u(i2, str, "recovery_metadata", jsonElement);
    }

    /* compiled from: CloudSyncTrackHelper.kt */
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b$\b\b\u0018\u00002\u00020\u0001B\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u001d2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010$R\"\u0010%\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b)\u0010\u0013R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0016R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b+\u0010\u0013R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b,\u0010\u001aR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b-\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0016¨\u0006A"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$MediaLocalEntry;", "", "sysRecordId", "", "sysSize", "", "sysStatus", "", "fileId", "fileMd5", "filePath", IndexProtocol.INFO_CREATE_TIME, "metaData", "operationTime", "userId", "sysVersion", "invalidState", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)V", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFileId", "()Ljava/lang/String;", "getFileMd5", "getFilePath", "getInvalidState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "isFileExist", "", "()Ljava/lang/Boolean;", "setFileExist", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isRecycle", "setRecycle", "(Ljava/lang/Integer;)V", "itemId", "getItemId", "setItemId", "getMetaData", "getOperationTime", "getSysRecordId", "getSysSize", "getSysStatus", "getSysVersion", "getUserId", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$MediaLocalEntry;", "equals", "other", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class MediaLocalEntry {
        @SerializedName(IndexProtocol.INFO_CREATE_TIME)
        private final Long createTime;
        @SerializedName("fileId")
        private final String fileId;
        @SerializedName("fileMd5")
        private final String fileMd5;
        @SerializedName("filePath")
        private final String filePath;
        @SerializedName("invalidState")
        private final Integer invalidState;
        @SerializedName("isFileExist")
        private Boolean isFileExist;
        @SerializedName("isRecycle")
        private Integer isRecycle;
        @SerializedName("itemId")
        private Integer itemId;
        @SerializedName("metaData")
        private final String metaData;
        @SerializedName("operationTime")
        private final Long operationTime;
        @SerializedName("sysRecordId")
        private final String sysRecordId;
        @SerializedName("sysSize")
        private final Long sysSize;
        @SerializedName("sysStatus")
        private final Integer sysStatus;
        @SerializedName("sysVersion")
        private final Long sysVersion;
        @SerializedName("userId")
        private final String userId;

        public MediaLocalEntry(String str, Long l, Integer num, String str2, String str3, String str4, Long l2, String str5, Long l3, String str6, Long l4, Integer num2) {
            this.sysRecordId = str;
            this.sysSize = l;
            this.sysStatus = num;
            this.fileId = str2;
            this.fileMd5 = str3;
            this.filePath = str4;
            this.createTime = l2;
            this.metaData = str5;
            this.operationTime = l3;
            this.userId = str6;
            this.sysVersion = l4;
            this.invalidState = num2;
        }

        public final String component1() {
            return this.sysRecordId;
        }

        public final String component10() {
            return this.userId;
        }

        public final Long component11() {
            return this.sysVersion;
        }

        public final Integer component12() {
            return this.invalidState;
        }

        public final Long component2() {
            return this.sysSize;
        }

        public final Integer component3() {
            return this.sysStatus;
        }

        public final String component4() {
            return this.fileId;
        }

        public final String component5() {
            return this.fileMd5;
        }

        public final String component6() {
            return this.filePath;
        }

        public final Long component7() {
            return this.createTime;
        }

        public final String component8() {
            return this.metaData;
        }

        public final Long component9() {
            return this.operationTime;
        }

        public final MediaLocalEntry copy(String str, Long l, Integer num, String str2, String str3, String str4, Long l2, String str5, Long l3, String str6, Long l4, Integer num2) {
            return new MediaLocalEntry(str, l, num, str2, str3, str4, l2, str5, l3, str6, l4, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaLocalEntry)) {
                return false;
            }
            MediaLocalEntry mediaLocalEntry = (MediaLocalEntry) obj;
            if (Intrinsics.areEqual(this.sysRecordId, mediaLocalEntry.sysRecordId) && Intrinsics.areEqual(this.sysSize, mediaLocalEntry.sysSize) && Intrinsics.areEqual(this.sysStatus, mediaLocalEntry.sysStatus) && Intrinsics.areEqual(this.fileId, mediaLocalEntry.fileId) && Intrinsics.areEqual(this.fileMd5, mediaLocalEntry.fileMd5) && Intrinsics.areEqual(this.filePath, mediaLocalEntry.filePath) && Intrinsics.areEqual(this.createTime, mediaLocalEntry.createTime) && Intrinsics.areEqual(this.metaData, mediaLocalEntry.metaData) && Intrinsics.areEqual(this.operationTime, mediaLocalEntry.operationTime) && Intrinsics.areEqual(this.userId, mediaLocalEntry.userId) && Intrinsics.areEqual(this.sysVersion, mediaLocalEntry.sysVersion) && Intrinsics.areEqual(this.invalidState, mediaLocalEntry.invalidState)) {
                return true;
            }
            return false;
        }

        public final Long getCreateTime() {
            return this.createTime;
        }

        public final String getFileId() {
            return this.fileId;
        }

        public final String getFileMd5() {
            return this.fileMd5;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final Integer getInvalidState() {
            return this.invalidState;
        }

        public final Integer getItemId() {
            return this.itemId;
        }

        public final String getMetaData() {
            return this.metaData;
        }

        public final Long getOperationTime() {
            return this.operationTime;
        }

        public final String getSysRecordId() {
            return this.sysRecordId;
        }

        public final Long getSysSize() {
            return this.sysSize;
        }

        public final Integer getSysStatus() {
            return this.sysStatus;
        }

        public final Long getSysVersion() {
            return this.sysVersion;
        }

        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            String str = this.sysRecordId;
            int i12 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i13 = i * 31;
            Long l = this.sysSize;
            if (l == null) {
                i2 = 0;
            } else {
                i2 = l.hashCode();
            }
            int i14 = (i13 + i2) * 31;
            Integer num = this.sysStatus;
            if (num == null) {
                i3 = 0;
            } else {
                i3 = num.hashCode();
            }
            int i15 = (i14 + i3) * 31;
            String str2 = this.fileId;
            if (str2 == null) {
                i4 = 0;
            } else {
                i4 = str2.hashCode();
            }
            int i16 = (i15 + i4) * 31;
            String str3 = this.fileMd5;
            if (str3 == null) {
                i5 = 0;
            } else {
                i5 = str3.hashCode();
            }
            int i17 = (i16 + i5) * 31;
            String str4 = this.filePath;
            if (str4 == null) {
                i6 = 0;
            } else {
                i6 = str4.hashCode();
            }
            int i18 = (i17 + i6) * 31;
            Long l2 = this.createTime;
            if (l2 == null) {
                i7 = 0;
            } else {
                i7 = l2.hashCode();
            }
            int i19 = (i18 + i7) * 31;
            String str5 = this.metaData;
            if (str5 == null) {
                i8 = 0;
            } else {
                i8 = str5.hashCode();
            }
            int i20 = (i19 + i8) * 31;
            Long l3 = this.operationTime;
            if (l3 == null) {
                i9 = 0;
            } else {
                i9 = l3.hashCode();
            }
            int i21 = (i20 + i9) * 31;
            String str6 = this.userId;
            if (str6 == null) {
                i10 = 0;
            } else {
                i10 = str6.hashCode();
            }
            int i22 = (i21 + i10) * 31;
            Long l4 = this.sysVersion;
            if (l4 == null) {
                i11 = 0;
            } else {
                i11 = l4.hashCode();
            }
            int i23 = (i22 + i11) * 31;
            Integer num2 = this.invalidState;
            if (num2 != null) {
                i12 = num2.hashCode();
            }
            return i23 + i12;
        }

        public final Boolean isFileExist() {
            return this.isFileExist;
        }

        public final Integer isRecycle() {
            return this.isRecycle;
        }

        public final void setFileExist(Boolean bool) {
            this.isFileExist = bool;
        }

        public final void setItemId(Integer num) {
            this.itemId = num;
        }

        public final void setRecycle(Integer num) {
            this.isRecycle = num;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MediaLocalEntry(sysRecordId=");
            sb.append(this.sysRecordId);
            sb.append(", sysSize=");
            sb.append(this.sysSize);
            sb.append(", sysStatus=");
            sb.append(this.sysStatus);
            sb.append(", fileId=");
            sb.append(this.fileId);
            sb.append(", fileMd5=");
            sb.append(this.fileMd5);
            sb.append(", filePath=");
            sb.append(this.filePath);
            sb.append(", createTime=");
            sb.append(this.createTime);
            sb.append(", metaData=");
            sb.append(this.metaData);
            sb.append(", operationTime=");
            sb.append(this.operationTime);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", sysVersion=");
            sb.append(this.sysVersion);
            sb.append(", invalidState=");
            return wr3.b(sb, this.invalidState, ')');
        }

        public /* synthetic */ MediaLocalEntry(String str, Long l, Integer num, String str2, String str3, String str4, Long l2, String str5, Long l3, String str6, Long l4, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, l, num, str2, str3, str4, l2, str5, l3, str6, l4, (i & 2048) != 0 ? null : num2);
        }
    }
}
