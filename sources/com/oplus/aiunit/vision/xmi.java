package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper;
import com.oplus.gallery.olive_editor.OLiveEditor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RefreshOliveVideoInfoTask.kt */
/* loaded from: classes10.dex */
public final class xmi extends jv1 {
    public final String b = "RefreshOliveVideoInfoTask";

    /* compiled from: RefreshOliveVideoInfoTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run]: file not exist";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xmi(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        String str2;
        boolean z;
        laj laj = this.f6060a;
        b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "RefreshOliveVideoInfoTask");
        if (b65 == null || (str = b65.b) == null) {
            str = "";
        }
        Context context = (Context) laj.a("KEY_CONTEXT", "RefreshOliveVideoInfoTask");
        if (context != null && (str2 = (String) laj.a("KEY_FILE_PATH", "RefreshOliveVideoInfoTask")) != null) {
            if (!d61.c(str2)) {
                kg8.c("RefreshOliveVideoInfoTask", 3, a.INSTANCE);
                return;
            }
            boolean z2 = true;
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                OLiveEditor create = OLiveEditor.create(context, str2);
                Intrinsics.checkNotNullParameter(str, "filePath");
                npd b = new xod(new tv7(str)).b();
                if (!(b == null || create == null)) {
                    Intrinsics.checkNotNullParameter(create, "<this>");
                    Intrinsics.checkNotNullParameter(b, "srcOlivePhoto");
                    Long l = b.f;
                    long j = 1;
                    if (l == null || (l.longValue() & 1) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        Long l2 = b.f;
                        if (l2 != null) {
                            j = 1 | l2.longValue();
                        }
                        create.setOliveFeatureFlag(j);
                        kg8.c("OliveExt", 3, new yzd(j, b));
                    }
                }
            }
            OliveFileExtenderContainerHelper.INSTANCE.refreshOliveVideoLength(str2);
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
