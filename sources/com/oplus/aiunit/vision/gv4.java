package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.bv4;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyOriginFileToExternalDirTask.kt */
/* loaded from: classes10.dex */
public final class gv4 extends jv1 {
    public final String b = "CopyOriginFileToExternalDirTask";

    /* compiled from: CopyOriginFileToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, originalFilePath is null";
        }
    }

    /* compiled from: CopyOriginFileToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ bw7 $copyResponse;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bw7 bw7) {
            super(0);
            this.$copyResponse = bw7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, response=" + this.$copyResponse;
        }
    }

    /* compiled from: CopyOriginFileToExternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ bw7 $copyResponse;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(bw7 bw7) {
            super(0);
            this.$copyResponse = bw7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, filePath=");
            que que = que.b;
            sb.append(que.a(this.$copyResponse.b()));
            sb.append(", uri=");
            sb.append(que.a(this.$copyResponse.c.toString()));
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gv4(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        ContentValues contentValues;
        String str;
        String asString;
        boolean z;
        boolean z2;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "CopyOriginFileToExternalDirTask");
        if (context != null && (contentValues = (ContentValues) laj.a("KEY_ORIGIN_CONTENT_VALUES", "CopyOriginFileToExternalDirTask")) != null && (str = (String) laj.a("KEY_SAVE_FILE_NAME", "CopyOriginFileToExternalDirTask")) != null && (asString = contentValues.getAsString("_data")) != null) {
            Long asLong = contentValues.getAsLong("cshot_id");
            wse.f11839a.getClass();
            lse i = wse.i(asString);
            if (i != null) {
                String c2 = i.c();
                if (c2 == null || c2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    kg8.u("CopyOriginFileToExternalDirTask", null, a.INSTANCE, 2);
                    return;
                }
                boolean z3 = StorageLimitHelper.f14066a;
                if (TextUtils.isEmpty(c2)) {
                    z2 = false;
                } else {
                    z2 = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, new tt7(c2).t());
                }
                if (z2) {
                    StringBuilder sb = new StringBuilder();
                    Intrinsics.checkNotNull(asLong);
                    sb.append(bw4.d(asLong.longValue(), asString, true));
                    sb.append(tt7.c);
                    sb.append(str);
                    sb.append(".");
                    sb.append(com.oplus.gallery.standard_lib.file.utils.a.p(c2));
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    bv4.a aVar = new bv4.a();
                    aVar.f2540a = new tt7(c2);
                    aVar.c = new tt7(sb2);
                    aVar.b = Boolean.TRUE;
                    aVar.g = true;
                    bw7 h = ut7.j().h(context, new bv4(aVar));
                    kg8.i("CopyOriginFileToExternalDirTask", new b(h), 2);
                    if (h == null || !h.f2552a) {
                        throw new SaveTaskException(3, "copy file fail!");
                    }
                    tt7 tt7 = h.e;
                    ArrayMap<String, Object> arrayMap = laj.f6685a;
                    arrayMap.put("KEY_SAVE_FILE", tt7);
                    arrayMap.put("KEY_FILE_PATH", h.b());
                    arrayMap.put("KEY_RESULT_URI", h.c);
                    IMediaDBSyncDM f = e01.f();
                    Uri uri = h.c;
                    Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
                    f.c(new Uri[]{uri});
                    kg8.i("CopyOriginFileToExternalDirTask", new c(h), 2);
                    return;
                }
                throw new SaveTaskException(1, "space not available!");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
