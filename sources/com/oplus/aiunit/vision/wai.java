package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.Closeable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: QueryOriginFileTask.kt */
/* loaded from: classes10.dex */
public final class wai extends jv1 {
    public static final String[] c = {"datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "mime_type", "latitude", "longitude", "is_favorite", "sync_status", "cshot_id", "ext_tag_flags", "_file_upload_status"};
    public final String b = "QueryOriginFileTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wai(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Object obj;
        T t;
        b65 b65 = (b65) this.f6060a.a("KEY_DATA_SOURCE", "QueryOriginFileTask");
        if (b65 != null) {
            Lazy lazy = aaj.f1841a;
            Uri uri = b65.f2226a;
            if (aaj.c(uri)) {
                kg8.e("QueryOriginFileTask", "[run] from safe box, return", null);
                return;
            }
            String[] strArr = c;
            c6d c6d = new c6d(this, b65);
            long i = oc7.i(uri);
            if (i == -1) {
                kg8.o("QueryOriginFileTask", "querySource parseId invalid. mSourceUri: " + que.b.a(uri.toString()), null);
                c6d.a(null);
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = strArr;
                aVar.g = "media_id =  ? ";
                aVar.h = new String[]{String.valueOf(i)};
                aVar.m = new e93();
                Cursor cursor = (Cursor) j35.b.c(new ebi(aVar));
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    boolean moveToNext = cursor.moveToNext();
                    t = cursor;
                    if (moveToNext) {
                        c6d.a(cursor);
                        t = cursor;
                    }
                } else {
                    t = 0;
                }
                objectRef.element = t;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                jq.a("querySource error:", r0, "QueryOriginFileTask", null);
            }
            yfa.a((Closeable) objectRef.element);
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
