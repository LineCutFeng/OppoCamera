package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.RequiresExtension;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.openabilitypage.photopicker.a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GalleryProviderSource.kt */
@RequiresExtension(extension = 30, version = 8)
@SourceDebugExtension({"SMAP\nGalleryProviderSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryProviderSource.kt\ncom/oplus/gallery/openabilitypage/photopicker/datasource/GalleryProviderSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1329:1\n1#2:1330\n3792#3:1331\n4307#3,2:1332\n3792#3:1338\n4307#3,2:1339\n12474#3,2:1343\n12474#3,2:1345\n12474#3,2:1347\n37#4,2:1334\n37#4,2:1336\n37#4,2:1341\n37#4,2:1349\n29#5:1351\n*S KotlinDebug\n*F\n+ 1 GalleryProviderSource.kt\ncom/oplus/gallery/openabilitypage/photopicker/datasource/GalleryProviderSource\n*L\n645#1:1331\n645#1:1332,2\n888#1:1338\n888#1:1339,2\n968#1:1343,2\n969#1:1345,2\n970#1:1347,2\n712#1:1334,2\n728#1:1336,2\n919#1:1341,2\n1236#1:1349,2\n1297#1:1351\n*E\n"})
/* loaded from: classes9.dex */
public final class lm8 implements aq3 {
    public static final Uri b = Uri.parse("content://com.open.gallery.smart.provider/photopickersearch");
    public static final String[] c = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "generation_modified", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "mime_type", "tagflags", "duration", "is_favorite", "width", "height", "orientation", "media_type"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f6835a;

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Cursor $cursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Cursor cursor) {
            super(0);
            this.$cursor = cursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertAlbumCursor] cursor count: " + this.$cursor.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<String> $whereArgs;
        final /* synthetic */ StringBuilder $whereBuilder;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(StringBuilder sb, ArrayList<String> arrayList) {
            super(0);
            this.$whereBuilder = sb;
            this.$whereArgs = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDeletedMediaItems] whereBuilder:" + ((Object) this.$whereBuilder) + ", whereArgs:" + this.$whereArgs;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Cursor $cursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Cursor cursor) {
            super(0);
            this.$cursor = cursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertAlbumCursor] Error processing row " + this.$cursor.getPosition();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function3<Long, Long, Integer, Unit> {
        final /* synthetic */ Cursor $cursor;

        /* compiled from: GalleryProviderSource.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Cursor $cursor;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Cursor cursor) {
                super(0);
                this.$cursor = cursor;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getDeletedMediaItems] success count:" + this.$cursor.getCount();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(Cursor cursor) {
            super(3);
            this.$cursor = cursor;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num) {
            invoke(l.longValue(), l2.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j, long j2, int i) {
            kg8.c("PhotoPicker.GalleryProviderSource", 3, new a(this.$cursor));
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertAlbumCursor] Failed to process cursor";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDeletedMediaItems] onFailure";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Cursor $cursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Cursor cursor) {
            super(0);
            this.$cursor = cursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertMediaCursorToCloudMediaCursor] count:" + this.$cursor.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<MatrixCursor> $resultMatrixCursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(Ref.ObjectRef<MatrixCursor> objectRef) {
            super(0);
            this.$resultMatrixCursor = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDeletedMediaItems] success. count:" + this.$resultMatrixCursor.element.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $cursorCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$cursorCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertMediaCursorToCloudMediaCursor] cursor.isLast=true, cursorCount:" + this.$cursorCount;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $orderClause;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(String str) {
            super(0);
            this.$orderClause = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getOrderClause: orderClause: " + this.$orderClause;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertMediaCursorToCloudMediaCursor] failed.";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $pageToken;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(String str) {
            super(0);
            this.$pageToken = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseLastPageToken] pageToken is invalid. pageToken:" + this.$pageToken;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ MatrixCursor $resultMatrixCursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MatrixCursor matrixCursor) {
            super(0);
            this.$resultMatrixCursor = matrixCursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertMediaCursorToCloudMediaCursor] resultMatrixCursor:" + this.$resultMatrixCursor.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[queryFirstMediaId]: error:" + this.$it;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Cursor $cursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Cursor cursor) {
            super(0);
            this.$cursor = cursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertShortcutAlbumCursor] cursor count: " + this.$cursor.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Cursor $cursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Cursor cursor) {
            super(0);
            this.$cursor = cursor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertShortcutAlbumCursor] Error processing row " + this.$cursor.getPosition();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertShortcutAlbumCursor] Failed to process cursor";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllAlbums] onFailure";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<MatrixCursor> $resultMatrixCursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Ref.ObjectRef<MatrixCursor> objectRef) {
            super(0);
            this.$resultMatrixCursor = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllAlbums] success. count:" + this.$resultMatrixCursor.element.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isVirtualAlbum;
        final /* synthetic */ com.oplus.gallery.openabilitypage.photopicker.a $queryExtra;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
            super(0);
            this.$isVirtualAlbum = z;
            this.$queryExtra = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems]: isPositiveOrder: " + hh2.c() + " and isVirtualAlbum: " + this.$isVirtualAlbum + " and queryExtra: " + this.$queryExtra;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $lastQueryMedia;
        final /* synthetic */ String $pageToken;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, List<String> list) {
            super(0);
            this.$pageToken = str;
            this.$lastQueryMedia = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] pageToken: " + this.$pageToken + ", lastQueryMedia:" + this.$lastQueryMedia;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ String $whereDateTakenBefore;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(0);
            this.$whereDateTakenBefore = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] whereDateTakenBefore:" + this.$whereDateTakenBefore;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function1<String, CharSequence> {
        final /* synthetic */ ArrayList<String> $whereArgs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(ArrayList<String> arrayList) {
            super(1);
            this.$whereArgs = arrayList;
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "mimeType");
            this.$whereArgs.add(str);
            return "mime_type  LIKE  ?";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ String $sql;
        final /* synthetic */ ArrayList<String> $whereArgs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, ArrayList<String> arrayList) {
            super(0);
            this.$sql = str;
            this.$whereArgs = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] sql:" + this.$sql + " and whereArgs:" + this.$whereArgs;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function3<Long, Long, Integer, Unit> {
        final /* synthetic */ Ref.ObjectRef<String> $nextPageToken;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ lm8 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Ref.ObjectRef<String> objectRef, lm8 lm8, int i) {
            super(3);
            this.$nextPageToken = objectRef;
            this.$this_runCatching = lm8;
            this.$pageSize = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num) {
            invoke(l.longValue(), l2.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
        public final void invoke(long j, long j2, int i) {
            this.$nextPageToken.element = lm8.f(this.$this_runCatching, this.$pageSize, j, j2, i);
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<String> $whereArgs;
        final /* synthetic */ StringBuilder $whereBuilder;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(StringBuilder sb, ArrayList<String> arrayList) {
            super(0);
            this.$whereBuilder = sb;
            this.$whereArgs = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] whereBuilder:" + ((Object) this.$whereBuilder) + ", whereArgs:" + this.$whereArgs;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function3<Long, Long, Integer, Unit> {
        final /* synthetic */ Ref.ObjectRef<String> $nextPageToken;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ lm8 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Ref.ObjectRef<String> objectRef, lm8 lm8, int i) {
            super(3);
            this.$nextPageToken = objectRef;
            this.$this_runCatching = lm8;
            this.$pageSize = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num) {
            invoke(l.longValue(), l2.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
        public final void invoke(long j, long j2, int i) {
            this.$nextPageToken.element = lm8.f(this.$this_runCatching, this.$pageSize, j, j2, i);
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] onFailure";
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<MatrixCursor> $resultMatrixCursor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(Ref.ObjectRef<MatrixCursor> objectRef) {
            super(0);
            this.$resultMatrixCursor = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAllMediaItems] success. count:" + this.$resultMatrixCursor.element.getCount();
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ String $albumId;
        final /* synthetic */ List<String> $bucketIds;
        final /* synthetic */ String $bucketIdsStr;
        final /* synthetic */ Ref.ObjectRef<String> $bucketPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(String str, String str2, List<String> list, Ref.ObjectRef<String> objectRef) {
            super(0);
            this.$bucketIdsStr = str;
            this.$albumId = str2;
            this.$bucketIds = list;
            this.$bucketPath = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBucketIdsByAlbumId] bucketIds:" + this.$bucketIdsStr + " for albumId:" + this.$albumId + " and result:" + this.$bucketIds + ", bucketPath:" + this.$bucketPath.element;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ String $collectionId;
        final /* synthetic */ long $syncGeneration;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(String str, long j) {
            super(0);
            this.$collectionId = str;
            this.$syncGeneration = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCollectionInfo], collectionId: " + this.$collectionId + ", syncGeneration: " + this.$syncGeneration;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.openabilitypage.photopicker.a $queryExtra;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(com.oplus.gallery.openabilitypage.photopicker.a aVar) {
            super(0);
            this.$queryExtra = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDeletedMediaItems]. queryExtra:" + this.$queryExtra;
        }
    }

    /* compiled from: GalleryProviderSource.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function1<String, CharSequence> {
        final /* synthetic */ ArrayList<String> $whereArgs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(ArrayList<String> arrayList) {
            super(1);
            this.$whereArgs = arrayList;
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "mimeType");
            this.$whereArgs.add(str);
            return "mime_type  LIKE  ?";
        }
    }

    public lm8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6835a = context;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r4v0 long), ('|' char), (r6v0 long)] */
    public static final String f(lm8 lm8, int i2, long j2, long j3, int i3) {
        lm8.getClass();
        if (i2 == -1 || i3 < i2 || i3 == 0) {
            kg8.c("PhotoPicker.GalleryProviderSource", 3, jm8.INSTANCE);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append('|');
        sb.append(j3);
        String sb2 = sb.toString();
        kg8.c("PhotoPicker.GalleryProviderSource", 3, new km8(sb2));
        return sb2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:119:0x02a3  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02aa  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0177 A[Catch: all -> 0x0282, TryCatch #1 {all -> 0x0282, blocks: (B:7:0x006f, B:8:0x0075, B:10:0x007b, B:12:0x00bd, B:16:0x00f4, B:17:0x00fb, B:18:0x0101, B:20:0x0127, B:24:0x0135, B:28:0x0144, B:36:0x0158, B:46:0x0177, B:49:0x0180, B:53:0x018d, B:63:0x01aa, B:73:0x01c7, B:83:0x01e4, B:93:0x0201, B:95:0x0207, B:103:0x0216, B:107:0x0224), top: B:125:0x006f }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01c1  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.database.MatrixCursor h(android.database.Cursor r52, kotlin.jvm.functions.Function3 r53) {
        /*
        // Method dump skipped, instructions count: 692
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.h(android.database.Cursor, kotlin.jvm.functions.Function3):android.database.MatrixCursor");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0031, code lost:
        if (r0 != false) goto L_0x0061;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int l(java.lang.String[] r7) {
        /*
            if (r7 != 0) goto L_0x0004
            goto L_0x0061
        L_0x0004:
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L_0x0007:
            r3 = 1
            java.lang.String r4 = "image/"
            if (r2 >= r0) goto L_0x0019
            r5 = r7[r2]
            boolean r5 = kotlin.text.StringsKt.K(r5, r4)
            if (r5 == 0) goto L_0x0016
            r0 = r3
            goto L_0x001a
        L_0x0016:
            int r2 = r2 + 1
            goto L_0x0007
        L_0x0019:
            r0 = r1
        L_0x001a:
            java.lang.String r2 = "video/"
            if (r0 == 0) goto L_0x0034
            int r0 = r7.length
            r5 = r1
        L_0x0021:
            if (r5 >= r0) goto L_0x0030
            r6 = r7[r5]
            boolean r6 = kotlin.text.StringsKt.K(r6, r2)
            if (r6 == 0) goto L_0x002d
            r0 = r3
            goto L_0x0031
        L_0x002d:
            int r5 = r5 + 1
            goto L_0x0021
        L_0x0030:
            r0 = r1
        L_0x0031:
            if (r0 == 0) goto L_0x0034
            goto L_0x0061
        L_0x0034:
            int r0 = r7.length
            r5 = r1
        L_0x0036:
            if (r5 >= r0) goto L_0x0045
            r6 = r7[r5]
            boolean r6 = kotlin.text.StringsKt.K(r6, r4)
            if (r6 == 0) goto L_0x0042
            r0 = r3
            goto L_0x0046
        L_0x0042:
            int r5 = r5 + 1
            goto L_0x0036
        L_0x0045:
            r0 = r1
        L_0x0046:
            if (r0 == 0) goto L_0x004b
            r7 = 9
            goto L_0x0062
        L_0x004b:
            int r0 = r7.length
            r4 = r1
        L_0x004d:
            if (r4 >= r0) goto L_0x005c
            r5 = r7[r4]
            boolean r5 = kotlin.text.StringsKt.K(r5, r2)
            if (r5 == 0) goto L_0x0059
            r1 = r3
            goto L_0x005c
        L_0x0059:
            int r4 = r4 + 1
            goto L_0x004d
        L_0x005c:
            if (r1 == 0) goto L_0x0061
            r7 = 8
            goto L_0x0062
        L_0x0061:
            r7 = 2
        L_0x0062:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.l(java.lang.String[]):int");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static Pair m(String str) {
        boolean z2;
        Unit unit;
        ArrayList arrayList = new ArrayList();
        if (str == null || str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return new Pair(arrayList, null);
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            aVar.f = new String[]{"bucket_ids", "bucket_paths"};
            aVar.g = "album_id = ? ";
            aVar.h = new String[]{str};
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToFirst()) {
                    String string = cursor3.getString(cursor3.getColumnIndexOrThrow("bucket_ids"));
                    Intrinsics.checkNotNull(string);
                    List list = StringsKt__StringsKt.split$default(StringsKt__StringsKt.removeSuffix(StringsKt.removePrefix(string, (CharSequence) "["), (CharSequence) "]"), new String[]{","}, false, 0, 6, (Object) null);
                    String string2 = cursor3.getString(cursor3.getColumnIndexOrThrow("bucket_paths"));
                    Intrinsics.checkNotNull(string2);
                    objectRef.element = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.removeSuffix(StringsKt.removePrefix(string2, (CharSequence) "["), (CharSequence) "]"), "\"", "", false, 4, (Object) null);
                    kg8.c("PhotoPicker.GalleryProviderSource", 3, new w(string, str, list, objectRef));
                    Pair pair = new Pair(list, objectRef.element);
                    CloseableKt.closeFinally(cursor2, null);
                    return pair;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Binder.restoreCallingIdentity(clearCallingIdentity);
        return new Pair(arrayList, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static String o(Context context) {
        String uuid;
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("photopicker_collection_id", "key");
        if (bq4.a("photopicker_collection_id")) {
            uuid = bq4.i("photopicker_collection_id", "");
            if (uuid == null) {
                return "";
            }
        } else {
            uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.S(uuid);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
        return uuid;
    }

    public static int r(int i2) {
        if (i2 == pr4.a()) {
            return 1;
        }
        if (i2 == pr4.k()) {
            return 2;
        }
        if (i2 == pr4.b()) {
            return 3;
        }
        if (i2 == pr4.i()) {
            return 4;
        }
        if (i2 == pr4.h()) {
            return 5;
        }
        if (i2 == pr4.o()) {
            return 6;
        }
        if (i2 == pr4.l()) {
            return 7;
        }
        if (i2 == pr4.q()) {
            return 8;
        }
        if (i2 == pr4.r()) {
            return 9;
        }
        if (i2 == pr4.g()) {
            return 10;
        }
        if (i2 == pr4.p()) {
            return 11;
        }
        if (i2 == pr4.j()) {
            return 12;
        }
        if (i2 == pr4.x()) {
            return 13;
        }
        if (i2 == pr4.m()) {
            return 15;
        }
        return 0;
    }

    public static String t() {
        String str;
        boolean c2 = hh2.c();
        if (c2) {
            str = "datetaken ASC ,media_id ASC ";
        } else if (!c2) {
            str = "datetaken DESC ,media_id DESC ";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        kg8.c("PhotoPicker.GalleryProviderSource", 3, new e0(str));
        return str;
    }

    public static List v(String str) {
        List list = StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (list.size() == 2) {
            return list;
        }
        kg8.s("PhotoPicker.GalleryProviderSource", 3, null, new f0(str), 4);
        return null;
    }

    public static String[] x(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            strArr2[i2] = StringsKt__StringsJVMKt.replace$default(strArr2[i2], '*', '%', false, 4, (Object) null);
        }
        return strArr2;
    }

    @Override // com.oplus.aiunit.vision.aq3
    /* renamed from: a  reason: collision with other method in class */
    public final MatrixCursor mo53a(String str, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        Intrinsics.checkNotNullParameter(str, "suggestedMediaSetId");
        Intrinsics.checkNotNullParameter(aVar, "extra");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        MatrixCursor matrixCursor = new MatrixCursor(f3b.b);
        Binder.restoreCallingIdentity(clearCallingIdentity);
        return matrixCursor;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [T, android.database.MatrixCursor] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, android.database.MatrixCursor] */
    @Override // com.oplus.aiunit.vision.aq3
    public final Cursor b(com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(aVar, "queryExtra");
        kg8.c("PhotoPicker.GalleryProviderSource", 3, new y(aVar));
        long clearCallingIdentity = Binder.clearCallingIdentity();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new MatrixCursor(f3b.f3946a);
        String[] x2 = x(aVar.b);
        long j2 = aVar.c;
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder sb = new StringBuilder();
            sb.append("is_trashed");
            sb.append(" = 1 ");
            sb.append(" AND ");
            sb.append("generation_modified");
            sb.append(" > ");
            sb.append(j2);
            sb.append(" AND ");
            Pattern pattern = m65.f7057a;
            sb.append("media_id > 0 ");
            sb.append(" AND ");
            sb.append("(invalid IN (0,4))");
            ArrayList arrayList = new ArrayList();
            if (x2 != null) {
                ArrayList arrayList2 = new ArrayList();
                int length = x2.length;
                int i2 = 0;
                while (true) {
                    z2 = true;
                    if (i2 >= length) {
                        break;
                    }
                    String str = x2[i2];
                    if (str.length() <= 0) {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList2.add(str);
                    }
                    i2++;
                }
                String str2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, " OR ", null, null, 0, null, new z(arrayList), 30, null);
                if (str2.length() <= 0) {
                    z2 = false;
                }
                if (z2) {
                    sb.append(" AND ");
                    sb.append(str2);
                }
            }
            sb.append(" AND ");
            sb.append("(");
            Pattern pattern2 = m65.f7057a;
            sb.append("(cshot_id = 0 )");
            sb.append(" OR ");
            sb.append("(");
            sb.append("_id");
            sb.append(" IN ");
            sb.append("(");
            sb.append(" SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)");
            sb.append(")");
            sb.append(")");
            sb.append(")");
            kg8.c("PhotoPicker.GalleryProviderSource", 3, new a0(sb, arrayList));
            ebi.a aVar2 = new ebi.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.f = c;
            aVar2.g = sb.toString();
            aVar2.k = t();
            aVar2.h = (String[]) arrayList.toArray(new String[0]);
            aVar2.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar2).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                objectRef.element = h(cursor3, new b0(cursor3));
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("PhotoPicker.GalleryProviderSource", 3, r0, c0.INSTANCE);
        }
        kg8.c("PhotoPicker.GalleryProviderSource", 3, new d0(objectRef));
        Binder.restoreCallingIdentity(clearCallingIdentity);
        return (Cursor) objectRef.element;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.aiunit.vision.lm8 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.database.MatrixCursor] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.aq3
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.Cursor c(com.oplus.gallery.openabilitypage.photopicker.a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "queryExtra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            long r0 = android.os.Binder.clearCallingIdentity()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            android.database.MatrixCursor r3 = new android.database.MatrixCursor
            java.lang.String[] r4 = com.oplus.aiunit.vision.f3b.f3946a
            r3.<init>(r4)
            r2.element = r3
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x003c
            int r4 = r7.h
            if (r4 == 0) goto L_0x002f
            r5 = 1
            if (r4 == r5) goto L_0x002a
            r5 = 2
            if (r4 == r5) goto L_0x0025
            goto L_0x0033
        L_0x0025:
            android.database.MatrixCursor r3 = r6.q(r3, r7)     // Catch: all -> 0x003c
            goto L_0x0033
        L_0x002a:
            android.database.MatrixCursor r3 = r6.s(r3, r7)     // Catch: all -> 0x003c
            goto L_0x0033
        L_0x002f:
            android.database.MatrixCursor r3 = r6.u(r3, r7)     // Catch: all -> 0x003c
        L_0x0033:
            r2.element = r3     // Catch: all -> 0x003c
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003c
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x003c
            goto L_0x0047
        L_0x003c:
            r7 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0047:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            r3 = 3
            java.lang.String r4 = "PhotoPicker.GalleryProviderSource"
            if (r7 == 0) goto L_0x0055
            com.oplus.aiunit.vision.lm8$k r5 = com.oplus.aiunit.vision.lm8.k.INSTANCE
            com.oplus.aiunit.vision.kg8.m(r4, r3, r7, r5)
        L_0x0055:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            android.content.Context r6 = r6.f6835a
            java.lang.String r6 = o(r6)
            java.lang.String r5 = "android.provider.extra.MEDIA_COLLECTION_ID"
            r7.putString(r5, r6)
            T r6 = r2.element
            android.database.MatrixCursor r6 = (android.database.MatrixCursor) r6
            r6.setExtras(r7)
            com.oplus.aiunit.vision.lm8$l r6 = new com.oplus.aiunit.vision.lm8$l
            r6.<init>(r2)
            com.oplus.aiunit.vision.kg8.c(r4, r3, r6)
            android.os.Binder.restoreCallingIdentity(r0)
            T r6 = r2.element
            android.database.Cursor r6 = (android.database.Cursor) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.c(com.oplus.gallery.openabilitypage.photopicker.a):android.database.Cursor");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:95:0x027a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:130:0x0391 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:173:0x01ce */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:140:0x0415 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r1v1. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v6. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.database.MatrixCursor] */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r0v64, types: [T, android.database.MatrixCursor] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, android.database.MatrixCursor] */
    /* JADX WARN: Type inference failed for: r22v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARNING: Can't wrap try/catch for region: R(37:2|(1:4)(1:5)|6|160|7|(1:9)(1:10)|11|12|156|13|(1:15)|16|17|(6:177|19|20|154|21|(4:23|24|(1:26)(1:27)|28))(1:33)|(6:35|(4:37|(1:39)(1:40)|(2:42|180)(1:181)|43)|179|44|(1:46)(1:47)|(1:49))|50|51|(2:53|(1:55))|56|57|(1:173)|(3:171|59|(12:(3:158|62|(11:64|(8:69|(1:71)(2:72|73)|162|74|75|76|(1:78)(1:79)|80)(4:83|(1:88)(1:87)|(1:(1:94)(1:93))|96)|107|108|168|(5:110|111|164|112|(11:114|175|115|116|169|117|118|166|119|120|121)(1:129))(2:132|(4:134|135|136|137)(1:138))|139|149|(1:151)|152|153))|67|(0)(0)|107|108|168|(0)(0)|139|149|(0)|152|153))|99|(1:101)(1:102)|103|(1:105)|106|107|108|168|(0)(0)|139|149|(0)|152|153|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0415, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x027a, code lost:
        if (r18 != false) goto L_0x027c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02e6 A[Catch: all -> 0x0417, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x0417, blocks: (B:76:0x020c, B:79:0x023b, B:80:0x023e, B:85:0x025a, B:91:0x026b, B:96:0x027c, B:99:0x029c, B:102:0x02ba, B:103:0x02bd, B:105:0x02d4, B:106:0x02dc, B:107:0x02df, B:110:0x02e6), top: B:173:0x01ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x039a A[Catch: all -> 0x0415, TryCatch #10 {all -> 0x0415, blocks: (B:121:0x036c, B:132:0x039a, B:134:0x03e8, B:137:0x03ff, B:139:0x0410, B:128:0x0381, B:135:0x03ee), top: B:168:0x02e4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0440  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01ee A[Catch: all -> 0x0295, TRY_ENTER, TryCatch #12 {all -> 0x0295, blocks: (B:59:0x01d0, B:69:0x01ee, B:72:0x01ff), top: B:171:0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0254  */
    /* JADX WARNING: Unknown variable types count: 6 */
    @Override // com.oplus.aiunit.vision.aq3
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.Cursor d(com.oplus.gallery.openabilitypage.photopicker.a r29) {
        /*
        // Method dump skipped, instructions count: 1133
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.d(com.oplus.gallery.openabilitypage.photopicker.a):android.database.Cursor");
    }

    @Override // com.oplus.aiunit.vision.aq3
    public final sj4 e(Bundle bundle) {
        long j2;
        Intrinsics.checkNotNullParameter(bundle, "extras");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        String o2 = o(this.f6835a);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"max(generation_modified) as max_generation"};
        aVar.g = "is_trashed = ? OR is_trashed = ?";
        aVar.h = new String[]{"0", "1"};
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                th = null;
                if (cursor3.moveToFirst()) {
                    j2 = cursor3.getLong(cursor3.getColumnIndex("max_generation"));
                    sj4 sj4 = new sj4(o2, j2);
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    kg8.c("PhotoPicker.GalleryProviderSource", 3, new x(o2, j2));
                    return sj4;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        j2 = 0;
        sj4 sj4 = new sj4(o2, j2);
        Binder.restoreCallingIdentity(clearCallingIdentity);
        kg8.c("PhotoPicker.GalleryProviderSource", 3, new x(o2, j2));
        return sj4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0117 A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #4 {all -> 0x012a, blocks: (B:32:0x0107, B:33:0x0111, B:35:0x0117), top: B:59:0x0107 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x014b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor g(android.database.Cursor r25, com.oplus.gallery.openabilitypage.photopicker.a r26) {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.g(android.database.Cursor, com.oplus.gallery.openabilitypage.photopicker.a):android.database.MatrixCursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00e2 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor i(android.database.Cursor r22) {
        /*
            r21 = this;
            r1 = r22
            java.lang.String r0 = "cursor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.database.MatrixCursor r2 = new android.database.MatrixCursor
            java.lang.String[] r0 = com.oplus.aiunit.vision.f3b.b
            r2.<init>(r0)
            java.lang.String r0 = "album_id"
            int r3 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "bucket_ids"
            int r4 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "display_name"
            int r5 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "cover_info"
            int r6 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "date_taken"
            int r7 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "total_count"
            int r8 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "ordered_position"
            int r9 = r1.getColumnIndexOrThrow(r0)
            java.lang.String r0 = "ordered_sub_position"
            int r10 = r1.getColumnIndexOrThrow(r0)
        L_0x003f:
            boolean r0 = r22.moveToNext()
            if (r0 == 0) goto L_0x00ea
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x00c2
            int r0 = r1.getInt(r3)     // Catch: all -> 0x00c2
            java.lang.String r11 = r1.getString(r4)     // Catch: all -> 0x00c2
            java.lang.String r12 = r1.getString(r5)     // Catch: all -> 0x00c2
            r1.getString(r6)     // Catch: all -> 0x00c2
            long r13 = r1.getLong(r7)     // Catch: all -> 0x00c2
            int r15 = r1.getInt(r8)     // Catch: all -> 0x00c2
            int r16 = r1.getInt(r9)     // Catch: all -> 0x00c2
            int r17 = r1.getInt(r10)     // Catch: all -> 0x00c2
            int r18 = r(r0)     // Catch: all -> 0x00c2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: all -> 0x00c2
            r19 = r3
            r20 = r4
            long r3 = (long) r0
            r1 = r21
            java.lang.String r3 = r1.k(r3, r11, r12)     // Catch: all -> 0x00c0
            r4 = 9
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: all -> 0x00c0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)     // Catch: all -> 0x00c0
            r12 = 0
            r4[r12] = r11     // Catch: all -> 0x00c0
            java.lang.Long r11 = java.lang.Long.valueOf(r13)     // Catch: all -> 0x00c0
            r12 = 1
            r4[r12] = r11     // Catch: all -> 0x00c0
            r11 = 2
            r4[r11] = r3     // Catch: all -> 0x00c0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: all -> 0x00c0
            r3 = 3
            r4[r3] = r0     // Catch: all -> 0x00c0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r15)     // Catch: all -> 0x00c0
            r3 = 4
            r4[r3] = r0     // Catch: all -> 0x00c0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r16)     // Catch: all -> 0x00c0
            r3 = 5
            r4[r3] = r0     // Catch: all -> 0x00c0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r17)     // Catch: all -> 0x00c0
            r3 = 6
            r4[r3] = r0     // Catch: all -> 0x00c0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r18)     // Catch: all -> 0x00c0
            r3 = 7
            r4[r3] = r0     // Catch: all -> 0x00c0
            java.lang.String r0 = "com.coloros.gallery3d.photopicker"
            r3 = 8
            r4[r3] = r0     // Catch: all -> 0x00c0
            r2.addRow(r4)     // Catch: all -> 0x00c0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00c0
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x00c0
            goto L_0x00d3
        L_0x00c0:
            r0 = move-exception
            goto L_0x00c9
        L_0x00c2:
            r0 = move-exception
            r1 = r21
            r19 = r3
            r20 = r4
        L_0x00c9:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00d3:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00e2
            java.lang.String r3 = "convertMediaTypeAlbumCursorToCloudAlbumCursor: error="
            r4 = 0
            java.lang.String r11 = "PhotoPicker.GalleryProviderSource"
            r12 = 3
            com.oplus.aiunit.vision.v83.f(r3, r0, r11, r12, r4)
        L_0x00e2:
            r1 = r22
            r3 = r19
            r4 = r20
            goto L_0x003f
        L_0x00ea:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.i(android.database.Cursor):android.database.MatrixCursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0119 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #5 {all -> 0x012c, blocks: (B:32:0x0109, B:33:0x0113, B:35:0x0119), top: B:61:0x0109 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x014d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor j(android.database.Cursor r25, com.oplus.gallery.openabilitypage.photopicker.a r26) {
        /*
        // Method dump skipped, instructions count: 340
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.j(android.database.Cursor, com.oplus.gallery.openabilitypage.photopicker.a):android.database.MatrixCursor");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x003b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x007e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String k(long r10, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1 = 1
            r2 = 0
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x003d
            if (r12 == 0) goto L_0x0034
            int r4 = r12.length()     // Catch: all -> 0x003d
            if (r4 <= 0) goto L_0x0013
            r4 = r1
            goto L_0x0014
        L_0x0013:
            r4 = r2
        L_0x0014:
            if (r4 == 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r12 = r3
        L_0x0018:
            if (r12 == 0) goto L_0x0034
            com.oplus.gallery.openabilitypage.photopicker.datasource.GalleryProviderSource$convertBucketIdsToList$1$2$listType$1 r4 = new com.oplus.gallery.openabilitypage.photopicker.datasource.GalleryProviderSource$convertBucketIdsToList$1$2$listType$1     // Catch: all -> 0x003d
            r4.<init>()     // Catch: all -> 0x003d
            java.lang.reflect.Type r4 = r4.getType()     // Catch: all -> 0x003d
            java.lang.String r5 = "getType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: all -> 0x003d
            java.lang.Object r12 = com.oplus.aiunit.vision.ydb.d(r12, r4)     // Catch: all -> 0x003d
            java.lang.String r4 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)     // Catch: all -> 0x003d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003b
            goto L_0x0036
        L_0x0034:
            r12 = r0
            r0 = r3
        L_0x0036:
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x003b
            goto L_0x004b
        L_0x003b:
            r0 = move-exception
            goto L_0x0041
        L_0x003d:
            r12 = move-exception
            r8 = r0
            r0 = r12
            r12 = r8
        L_0x0041:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x004b:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0059
            java.lang.String r4 = "convertBucketIdsToList error: "
            java.lang.String r5 = "PhotoPicker.GalleryProviderSource"
            r6 = 3
            com.oplus.aiunit.vision.v83.f(r4, r0, r5, r6, r3)
        L_0x0059:
            java.util.List r12 = (java.util.List) r12
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0062:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x007e
            java.lang.Object r4 = r0.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            com.oplus.aiunit.vision.g48 r5 = com.oplus.aiunit.vision.g48.p()
            long r6 = (long) r4
            java.lang.String r4 = r5.q(r6)
            if (r4 == 0) goto L_0x0062
            goto L_0x007f
        L_0x007e:
            r4 = r3
        L_0x007f:
            java.util.HashMap<java.lang.Integer, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = com.oplus.aiunit.vision.nkk.f7634a
            int r10 = (int) r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            boolean r11 = r0.containsKey(r11)
            android.content.Context r9 = r9.f6835a
            if (r11 == 0) goto L_0x00aa
            android.content.res.Resources r11 = r9.getResources()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.lang.Object r0 = kotlin.collections.MapsKt.getValue(r0, r4)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.String r4 = r11.getString(r0)
        L_0x00aa:
            if (r4 == 0) goto L_0x00b4
            int r11 = r4.length()
            if (r11 != 0) goto L_0x00b3
            goto L_0x00b4
        L_0x00b3:
            r1 = r2
        L_0x00b4:
            if (r1 == 0) goto L_0x00cb
            java.lang.Object r11 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L_0x00ca
            int r11 = r11.intValue()
            java.lang.String r11 = com.oplus.aiunit.vision.vxb.g(r11, r3)
            if (r11 != 0) goto L_0x00c9
            goto L_0x00ca
        L_0x00c9:
            r13 = r11
        L_0x00ca:
            r4 = r13
        L_0x00cb:
            int r11 = com.oplus.aiunit.vision.pr4.i()
            if (r10 != r11) goto L_0x00dc
            android.content.res.Resources r9 = r9.getResources()
            int r10 = com.oplus.gallery.framework.datatmp.R$string.model_enhance_text
            java.lang.String r4 = r9.getString(r10)
            goto L_0x00ec
        L_0x00dc:
            int r11 = com.oplus.aiunit.vision.pr4.k()
            if (r10 != r11) goto L_0x00ec
            android.content.res.Resources r9 = r9.getResources()
            int r10 = com.oplus.gallery.framework.datatmp.R$string.base_filters_personal_favorites
            java.lang.String r4 = r9.getString(r10)
        L_0x00ec:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.k(long, java.lang.String, java.lang.String):java.lang.String");
    }

    public final int n(long j2, String str, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        CoverItem coverItem;
        Object obj;
        Integer num;
        qlc qlc;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Type type = new TypeToken<List<? extends CoverItem>>() { // from class: com.oplus.gallery.openabilitypage.photopicker.datasource.GalleryProviderSource$parseAlbumCoverItem$1$listType$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            List list = (List) ydb.d(str, type);
            if (list != null) {
                Intrinsics.checkNotNull(list);
                coverItem = (CoverItem) CollectionsKt.firstOrNull((List<? extends Object>) list);
            } else {
                coverItem = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r9 = Result.m99constructorimpl(ResultKt.createFailure(th));
            Throwable r4 = Result.m102exceptionOrNullimpl(r9);
            if (r4 != null) {
                kg8.s("PhotoPicker.GalleryProviderSource", 3, null, new rm8(r4), 4);
            }
            if (Result.m105isFailureimpl(r9)) {
                r9 = null;
            }
            coverItem = (CoverItem) r9;
        }
        if (coverItem == null) {
            return w(String.valueOf(j2), aVar.b);
        }
        String filePath = coverItem.getFilePath();
        String valueOf = String.valueOf(j2);
        if (filePath != null) {
            try {
                ys2 ys2 = ys2.f12691a;
                List listOf = CollectionsKt.listOf(filePath);
                ys2.getClass();
                List i2 = ys2.i(listOf);
                if (i2 == null || (qlc = (qlc) CollectionsKt.firstOrNull((List<? extends Object>) i2)) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(qlc.F());
                }
                obj = Result.m99constructorimpl(num);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r92 = Result.m102exceptionOrNullimpl(obj);
            if (r92 == null) {
                num2 = obj;
            } else {
                kg8.s("PhotoPicker.GalleryProviderSource", 3, null, new tm8(r92), 4);
            }
            Integer num3 = num2;
            if (num3 != null) {
                return num3.intValue();
            }
        }
        return w(valueOf, aVar.b);
    }

    public final Bundle p(long j2, int i2, String str, String str2) {
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        if (j2 > -1) {
            arrayList.add("android.provider.extra.SYNC_GENERATION");
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add("android.provider.extra.ALBUM_ID");
        }
        if (i2 > -1) {
            arrayList.add("android.provider.extra.PAGE_SIZE");
        }
        if (str2 != null) {
            arrayList.add("android.provider.extra.PAGE_TOKEN");
        }
        bundle.putString("android.provider.extra.MEDIA_COLLECTION_ID", o(this.f6835a));
        if (str2 != null) {
            bundle.putString("android.provider.extra.PAGE_TOKEN", str2);
        }
        bundle.putStringArrayList("android.content.extra.HONORED_ARGS", arrayList);
        return bundle;
    }

    public final MatrixCursor q(MatrixCursor matrixCursor, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        String valueOf = String.valueOf(l(aVar.b));
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 4;
        aVar2.b = 3;
        aVar2.a("album_set_scene", "3");
        aVar2.a("album_set_scene_condition", valueOf);
        aVar2.a("distinct", GalleryOpenProvider.STRING_TRUE);
        ys2.f12691a.getClass();
        aVar2.f = ys2.i;
        aVar2.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar2);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                matrixCursor = i(cursor2);
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return matrixCursor;
    }

    public final MatrixCursor s(MatrixCursor matrixCursor, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        String valueOf = String.valueOf(l(aVar.b));
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 4;
        aVar2.b = 3;
        aVar2.a("album_set_scene", "0");
        aVar2.a("album_set_scene_condition", valueOf);
        aVar2.a("exclude_album_flags", "14");
        aVar2.a("distinct", GalleryOpenProvider.STRING_TRUE);
        aVar2.l = String.valueOf(aVar.d);
        aVar2.f = kgd.w;
        aVar2.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar2);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                matrixCursor = g(cursor2, aVar);
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return matrixCursor;
    }

    public final MatrixCursor u(MatrixCursor matrixCursor, com.oplus.gallery.openabilitypage.photopicker.a aVar) {
        String valueOf = String.valueOf(l(aVar.b));
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 4;
        aVar2.b = 3;
        aVar2.a("album_set_scene", "4");
        aVar2.a("album_set_scene_condition", valueOf);
        aVar2.a("distinct", GalleryOpenProvider.STRING_TRUE);
        aVar2.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar2);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                matrixCursor = j(cursor2, aVar);
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return matrixCursor;
    }

    public final int w(String str, String[] strArr) {
        int i2;
        int i3;
        try {
            Result.Companion companion = Result.Companion;
            com.oplus.gallery.openabilitypage.photopicker.a a2 = a.C0831a.a(null);
            a2.f14305a = str;
            a2.d = 1;
            a2.b = strArr;
            Cursor d2 = d(a2);
            Cursor cursor = d2;
            if (cursor.moveToFirst()) {
                i3 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            } else {
                i3 = 0;
            }
            CloseableKt.closeFinally(d2, null);
            i2 = Result.m99constructorimpl(Integer.valueOf(i3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            i2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(i2);
        if (r4 != null) {
            kg8.s("PhotoPicker.GalleryProviderSource", 3, null, new g0(r4), 4);
            i2 = 0;
        }
        return ((Number) i2).intValue();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.database.MatrixCursor] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.database.AbstractCursor] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x013e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.aq3
    @androidx.annotation.RequiresExtension(extension = 30, version = 16)
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.Cursor mo53a(java.lang.String r26, com.oplus.gallery.openabilitypage.photopicker.a r27) {
        /*
        // Method dump skipped, instructions count: 576
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm8.mo53a(java.lang.String, com.oplus.gallery.openabilitypage.photopicker.a):android.database.Cursor");
    }
}
