package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CloudFileOperation.kt */
/* loaded from: classes9.dex */
public final class nf3 {

    /* compiled from: CloudFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDBAfterRename, gallery id is less than 0";
        }
    }

    /* compiled from: CloudFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$result = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDBAfterRename, update res: " + this.$result;
        }
    }

    public static tt7 a(boolean z, tt7 tt7) {
        String f = tt7.f();
        if (!z) {
            return tt7;
        }
        Intrinsics.checkNotNull(f);
        Intrinsics.checkNotNullExpressionValue(".trashed-", "getRecyclerRelativePathR(...)");
        if (!(StringsKt__StringsKt.contains$default(f, ".trashed-", false, 2, (Object) null))) {
            return tt7;
        }
        String H = com.oplus.gallery.standard_lib.file.utils.a.H(f);
        if (!TextUtils.isEmpty(H)) {
            return new tt7(H);
        }
        return tt7;
    }

    @JvmStatic
    public static final boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return pv7.m(new tt7(str));
        }
        kg8.e("CloudFileOperation", "deleteCacheFile, filepath is empty, return false", null);
        return false;
    }

    @JvmStatic
    public static final ContentValues c(bw7 bw7, boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(bw7, "response");
        Uri uri = bw7.c;
        if (uri != null) {
            j = ContentUris.parseId(uri);
        } else {
            j = -1;
        }
        ContentValues contentValues = new ContentValues();
        if (j > 0) {
            contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(j));
        }
        contentValues.put("_data", bw7.b());
        contentValues.put("is_trashed", Integer.valueOf(z ? 1 : 0));
        contentValues.put("relative_path", com.oplus.gallery.standard_lib.file.utils.a.t(bw7.b(), true));
        contentValues.put("title", com.oplus.gallery.standard_lib.file.utils.a.z(bw7.b()));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.m(bw7.b()));
        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.h(bw7.b()));
        contentValues.put("bucket_id", com.oplus.gallery.standard_lib.file.utils.a.d(bw7.b()));
        return contentValues;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.bw7 d(com.oplus.aiunit.vision.tt7 r13, com.oplus.aiunit.vision.tt7 r14, boolean r15, boolean r16, long r17, boolean r19) {
        /*
        // Method dump skipped, instructions count: 375
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nf3.d(com.oplus.aiunit.vision.tt7, com.oplus.aiunit.vision.tt7, boolean, boolean, long, boolean):com.oplus.aiunit.vision.bw7");
    }

    @JvmStatic
    public static final bw7 e(tt7 tt7, tt7 tt72, boolean z, boolean z2, long j, int i) {
        Intrinsics.checkNotNullParameter(tt7, "<this>");
        Intrinsics.checkNotNullParameter(tt72, "destFile");
        bw7 d = d(tt7, tt72, z, z2, j, false);
        if (d == null) {
            return null;
        }
        f(d, i, z2);
        ujc.a().a(d.b());
        return d;
    }

    public static void f(bw7 bw7, int i, boolean z) {
        if (i <= 0) {
            kg8.H("CloudFileOperation", 3, a.INSTANCE);
            return;
        }
        String a2 = bic.a("_id = ", i);
        int q = ixb.f5668a.q(c(bw7, z), a2, null);
        if (q <= 0) {
            kg8.c("CloudFileOperation", 3, new b(q));
        }
    }
}
