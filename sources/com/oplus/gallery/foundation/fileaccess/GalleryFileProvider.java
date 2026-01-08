package com.oplus.gallery.foundation.fileaccess;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import androidx.core.content.FileProvider;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.y11;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: GalleryFileProvider.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0016JO\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/foundation/fileaccess/GalleryFileProvider;", "Landroidx/core/content/FileProvider;", "Landroid/database/Cursor;", "cursor", "", "", "projection", "Landroid/net/Uri;", "uri", "fixCursor", "(Landroid/database/Cursor;[Ljava/lang/String;Landroid/net/Uri;)Landroid/database/Cursor;", "getCallPackage", RequestParamConstant.RSP_KEY_MODE, "Landroid/os/ParcelFileDescriptor;", "openFile", "selection", "selectionArgs", "sortOrder", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "libfileaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryFileProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryFileProvider.kt\ncom/oplus/gallery/foundation/fileaccess/GalleryFileProvider\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,373:1\n112#2:374\n86#2:375\n*S KotlinDebug\n*F\n+ 1 GalleryFileProvider.kt\ncom/oplus/gallery/foundation/fileaccess/GalleryFileProvider\n*L\n97#1:374\n100#1:375\n*E\n"})
/* loaded from: classes9.dex */
public final class GalleryFileProvider extends FileProvider {
    public static final String GALLERY_AUTHORITY = "com.oplus.gallery.FileProvider";
    private static final String GALLERY_PROVIDER_URI_TEXT = "content://com.oplus.gallery.FileProvider/";
    private static final Uri OPEN_PROVIDER_URI;
    private static final String OPEN_PROVIDER_URI_TEXT;
    private static final String PACKAGE_KUAIYING = "com.kwai.videoeditor";
    private static final String TAG = "GalleryFileProvider";
    public static final a Companion = new a();
    private static final Map<Uri, ReentrantReadWriteLock> URI_LOCK_RECORD = Collections.synchronizedMap(new WeakHashMap());

    /* compiled from: GalleryFileProvider.kt */
    @SourceDebugExtension({"SMAP\nGalleryFileProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryFileProvider.kt\ncom/oplus/gallery/foundation/fileaccess/GalleryFileProvider$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,373:1\n1#2:374\n13309#3,2:375\n1855#4,2:377\n*S KotlinDebug\n*F\n+ 1 GalleryFileProvider.kt\ncom/oplus/gallery/foundation/fileaccess/GalleryFileProvider$Companion\n*L\n273#1:375,2\n352#1:377,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: GalleryFileProvider.kt */
        /* renamed from: com.oplus.gallery.foundation.fileaccess.GalleryFileProvider$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0766a extends Lambda implements Function0<String> {
            public static final C0766a INSTANCE = new C0766a();

            public C0766a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] uri authority is null!";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] file type cast fail";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] getFileForUri invoke return null!";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] getPathStrategy invoke return null!";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] fail, error:";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] uriText not startsWith " + GalleryFileProvider.OPEN_PROVIDER_URI_TEXT;
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<String> {
            final /* synthetic */ int $prefixLen;
            final /* synthetic */ String $uriText;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(String str, int i) {
                super(0);
                this.$uriText = str;
                this.$prefixLen = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] uri length: " + this.$uriText.length() + ", prefixLen: " + this.$prefixLen;
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[filePathFromFileUri] decode url fail, cause: ";
            }
        }

        /* compiled from: GalleryFileProvider.kt */
        /* loaded from: classes9.dex */
        public static final class i extends Lambda implements Function0<String> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getUriFromFile] grantUriPermission failed, caused: ";
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:47:0x0142  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x014e  */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.String a(android.net.Uri r12) {
            /*
            // Method dump skipped, instructions count: 344
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.fileaccess.GalleryFileProvider.a.a(android.net.Uri):java.lang.String");
        }

        @JvmStatic
        public static Uri b(Context context, tt7 tt7) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Uri uriForFile = FileProvider.getUriForFile(context, GalleryFileProvider.GALLERY_AUTHORITY, tt7.b);
            Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
            return uriForFile;
        }

        @JvmStatic
        public static Uri c(tt7 tt7) {
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Uri build = GalleryFileProvider.OPEN_PROVIDER_URI.buildUpon().appendPath(tt7.o()).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        }

        @JvmStatic
        public static Uri d(Context context, tt7 tt7, int i2, String... strArr) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(strArr, "toPackageList");
            Uri b2 = b(context, tt7);
            for (String str : strArr) {
                a aVar = GalleryFileProvider.Companion;
                try {
                    Result.Companion companion = Result.Companion;
                    context.grantUriPermission(str, b2, i2);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                if (r2 != null) {
                    kg8.q(GalleryFileProvider.TAG, r2, i.INSTANCE);
                }
            }
            return b2;
        }

        @JvmStatic
        public static Uri e(Context context, tt7 tt7, String... strArr) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(strArr, "toPackageList");
            return d(context, tt7, 1, (String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @JvmStatic
        public static Uri f(Context context, String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return b(context, new tt7(str));
            }
            return null;
        }

        @JvmStatic
        public static boolean g(Uri uri) {
            if (uri == null) {
                return false;
            }
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            return StringsKt__StringsJVMKt.startsWith$default(uri2, GalleryFileProvider.GALLERY_PROVIDER_URI_TEXT, false, 2, null);
        }

        @JvmStatic
        public static boolean h(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            return StringsKt__StringsJVMKt.startsWith$default(uri2, GalleryFileProvider.OPEN_PROVIDER_URI_TEXT, false, 2, null);
        }

        @JvmStatic
        public static ReentrantReadWriteLock i(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) GalleryFileProvider.URI_LOCK_RECORD.get(uri);
            if (reentrantReadWriteLock != null) {
                return reentrantReadWriteLock;
            }
            ReentrantReadWriteLock reentrantReadWriteLock2 = new ReentrantReadWriteLock();
            Map map = GalleryFileProvider.URI_LOCK_RECORD;
            Intrinsics.checkNotNullExpressionValue(map, "access$getURI_LOCK_RECORD$cp(...)");
            map.put(uri, reentrantReadWriteLock2);
            return reentrantReadWriteLock2;
        }
    }

    /* compiled from: GalleryFileProvider.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SecurityException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SecurityException securityException) {
            super(0);
            this.$e = securityException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCallPackage] e:" + this.$e;
        }
    }

    static {
        String a2 = vdo.a(new StringBuilder(UriUtils.CONTENT_PREFIX), (String) y11.c.f.getValue(), "/share");
        OPEN_PROVIDER_URI_TEXT = a2;
        OPEN_PROVIDER_URI = Uri.parse(a2);
    }

    @JvmStatic
    public static final String filePathFromFileUri(Uri uri) {
        Companion.getClass();
        return a.a(uri);
    }

    private final Cursor fixCursor(Cursor cursor, String[] strArr, Uri uri) {
        boolean z;
        int i;
        List list;
        if (strArr == null || (list = ArraysKt.toList(strArr)) == null || !list.contains("_data")) {
            z = false;
        } else {
            z = true;
        }
        if (!z || cursor.getCount() != 1 || !cursor.moveToNext()) {
            return cursor;
        }
        String[] strArr2 = new String[cursor.getColumnNames().length + 1];
        Object[] objArr = new Object[cursor.getColumnNames().length + 1];
        String[] columnNames = cursor.getColumnNames();
        Intrinsics.checkNotNullExpressionValue(columnNames, "getColumnNames(...)");
        int i2 = 0;
        for (String str : columnNames) {
            Object obj = null;
            if (Intrinsics.areEqual(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, str)) {
                strArr2[i2] = GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME;
                i = i2 + 1;
                int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
                if (!cursor.isNull(columnIndex)) {
                    obj = cursor.getString(columnIndex);
                }
                objArr[i2] = obj;
            } else if (Intrinsics.areEqual(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, str)) {
                strArr2[i2] = GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE;
                i = i2 + 1;
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
                if (!cursor.isNull(columnIndex2)) {
                    obj = Long.valueOf(cursor.getLong(columnIndex2));
                }
                objArr[i2] = obj;
            }
            i2 = i;
        }
        strArr2[i2] = "_data";
        objArr[i2] = uri.getPath();
        MatrixCursor matrixCursor = new MatrixCursor(strArr2, 1);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @JvmStatic
    public static final Uri fromFile(Context context, tt7 tt7) {
        Companion.getClass();
        return a.b(context, tt7);
    }

    @JvmStatic
    public static final Uri fromOpenFile(tt7 tt7) {
        Companion.getClass();
        return a.c(tt7);
    }

    private final String getCallPackage() {
        String str;
        PackageManager packageManager;
        try {
            return getCallingPackage();
        } catch (SecurityException e) {
            Context context = this.getContext();
            if (context == null || (packageManager = context.getPackageManager()) == null) {
                str = null;
            } else {
                str = packageManager.getNameForUid(Binder.getCallingUid());
            }
            kg8.s(TAG, 3, null, new b(e), 4);
            return str;
        }
    }

    @JvmStatic
    @SuppressLint({"QueryPermissionsNeeded"})
    public static final Uri getFileProviderUri(Context context, Intent intent, tt7 tt7, int i) {
        Companion.getClass();
        Uri uri = null;
        if (context == null || intent == null || tt7 == null) {
            kg8.u(TAG, null, new a(context, intent, tt7), 2);
        } else if (!tt7.e()) {
            kg8.u(TAG, null, b.INSTANCE, 2);
        } else {
            uri = a.b(context, tt7);
            context.grantUriPermission(context.getPackageName(), uri, i);
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 131072);
            Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                context.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 1);
            }
        }
        return uri;
    }

    @JvmStatic
    public static final Uri getUriFromFile(Context context, tt7 tt7, int i, String... strArr) {
        Companion.getClass();
        return a.d(context, tt7, i, strArr);
    }

    @JvmStatic
    public static final boolean isGalleryUri(Uri uri) {
        Companion.getClass();
        return a.g(uri);
    }

    @JvmStatic
    public static final boolean isOpenUri(Uri uri) {
        Companion.getClass();
        return a.h(uri);
    }

    @JvmStatic
    public static final ReentrantReadWriteLock recordUriLock(Uri uri) {
        Companion.getClass();
        return a.i(uri);
    }

    @JvmStatic
    public static final void recycleUriPermission(Context context, Iterable<? extends Uri> iterable, int i, String str) {
        Companion.getClass();
        if (context == null || iterable == null || str == null) {
            kg8.u(TAG, null, new c(context, iterable, str), 2);
            return;
        }
        for (Uri uri : iterable) {
            context.revokeUriPermission(str, uri, i);
        }
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, RequestParamConstant.RSP_KEY_MODE);
        ReentrantReadWriteLock reentrantReadWriteLock = URI_LOCK_RECORD.get(uri);
        if (reentrantReadWriteLock == null) {
            return super.openFile(uri, str);
        }
        long currentTimeMillis = System.currentTimeMillis();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        readLock.lock();
        try {
            StringBuilder sb = new StringBuilder("[openFile] open file with read lock, wait lock cost: ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append(" ms.");
            kg8.e(TAG, sb.toString(), null);
            return super.openFile(uri, str);
        } finally {
            readLock.unlock();
        }
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Cursor query = super.query(uri, strArr, str, strArr2, str2);
        Intrinsics.checkNotNullExpressionValue(query, "query(...)");
        if (Intrinsics.areEqual(PACKAGE_KUAIYING, getCallPackage())) {
            return fixCursor(query, strArr, uri);
        }
        return query;
    }

    @JvmStatic
    public static final Uri getUriFromFile(Context context, tt7 tt7, String... strArr) {
        Companion.getClass();
        return a.e(context, tt7, strArr);
    }

    @JvmStatic
    public static final Uri getUriFromFile(Context context, String str) {
        Companion.getClass();
        return a.f(context, str);
    }

    @JvmStatic
    public static final void recycleUriPermission(Context context, Uri uri, int i, String str) {
        Companion.getClass();
        if (context == null || uri == null || str == null) {
            kg8.u(TAG, null, new d(context, uri, str), 2);
        } else {
            context.revokeUriPermission(str, uri, i);
        }
    }
}
