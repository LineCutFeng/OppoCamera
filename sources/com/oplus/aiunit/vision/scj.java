package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.bri;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveToExternalDirTask.kt */
@SourceDebugExtension({"SMAP\nSaveToExternalDirTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveToExternalDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveToExternalDirTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes10.dex */
public final class scj extends jv1 {
    public final String b;
    public final String c = "SaveToExternalDirTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public scj(laj laj, String str) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        Intrinsics.checkNotNullParameter(str, "saveFileKey");
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        String str2;
        Long l;
        String str3;
        Long l2;
        long j;
        boolean z;
        Integer num;
        int i;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "SaveToExternalDirTask");
        if (context != null) {
            ContentValues contentValues = (ContentValues) laj.a("KEY_ORIGIN_CONTENT_VALUES", "SaveToExternalDirTask");
            if (contentValues != null) {
                str = contentValues.getAsString("mime_type");
            } else {
                str = null;
            }
            tt7 tt7 = (tt7) laj.a(this.b, "SaveToExternalDirTask");
            if (tt7 != null && (str2 = (String) laj.a("KEY_SAVE_FILE_NAME", "SaveToExternalDirTask")) != null && (l = (Long) laj.a("KEY_SAVE_TAG_FLAGS", "SaveToExternalDirTask")) != null) {
                long longValue = l.longValue();
                if (contentValues != null) {
                    str3 = contentValues.getAsString("_data");
                } else {
                    str3 = null;
                }
                if (contentValues != null) {
                    l2 = contentValues.getAsLong("cshot_id");
                } else {
                    l2 = null;
                }
                if (l2 == null) {
                    j = -1;
                } else {
                    j = l2.longValue();
                }
                ArrayMap<String, Object> arrayMap = laj.f6685a;
                if (arrayMap.get("KEY_ORIGIN_FILE_PROCESS_TYPE") != OriginFileProcessType.RECYCLE || !bq4.e("feature_is_support_project_save", false, 4)) {
                    z = false;
                } else {
                    z = true;
                }
                tt7 c = k52.c(context, bw4.d(j, str3, z), str2, k52.a(str));
                Boolean bool = Boolean.TRUE;
                tt7 J = a.J(c, bool);
                ICloudSyncProxyDM c2 = e01.c();
                if (contentValues != null) {
                    num = contentValues.getAsInteger("_file_upload_status");
                } else {
                    num = null;
                }
                if (num == null) {
                    i = 0;
                } else {
                    i = num.intValue();
                }
                boolean C0 = c2.C0(i);
                if (Intrinsics.areEqual(J.f(), str3) && !C0) {
                    tt7 a2 = a.a(new tt7(str3));
                    bri.a aVar = new bri.a();
                    aVar.f2485a = new tt7(str3);
                    aVar.g = true;
                    aVar.c = a2;
                    aVar.b = bool;
                    bw7 c3 = ut7.j().c(context, new bri(aVar));
                    if (c3 != null && c3.f2552a) {
                        IMediaDBSyncDM f = e01.f();
                        String b = c3.b();
                        Intrinsics.checkNotNullExpressionValue(b, "getFilePath(...)");
                        f.p(new String[]{b});
                        str3 = c3.b();
                    }
                    if (contentValues != null) {
                        contentValues.put("_data", str3);
                    }
                    if (m65.I(j)) {
                        arrayMap.put("KEY_ORIGIN_FILE_PROCESS_TYPE", OriginFileProcessType.NONE);
                    }
                }
                ContentValues contentValues2 = (ContentValues) laj.a("KEY_TARGET_CONTENT_VALUES", "SaveToExternalDirTask");
                if (contentValues2 != null) {
                    contentValues2.put("tagflags", Long.valueOf(longValue));
                    bw7 e = k52.e(context, J, tt7, contentValues2, z);
                    if (e != null) {
                        kg8.e("SaveToExternalDirTask", "run, isSuccess=" + e.f2552a + " file=" + que.b.a(J.f()), null);
                        tt7 tt72 = e.e;
                        if (tt72 != null) {
                            Intrinsics.checkNotNull(tt72);
                            arrayMap.put("KEY_SAVE_FILE", tt72);
                            arrayMap.put("KEY_FILE_PATH", tt72.f());
                            if (z && Intrinsics.areEqual(tt72.f(), str3)) {
                                e01.c().p0(tt72.f());
                            }
                        }
                        Uri uri = e.c;
                        if (uri != null) {
                            Intrinsics.checkNotNull(uri);
                            arrayMap.put("KEY_RESULT_URI", uri);
                        }
                    }
                    if (arrayMap.get("KEY_RESULT_URI") == null) {
                        throw new SaveTaskException(2, "SaveToExternalDir failed,no uri");
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
