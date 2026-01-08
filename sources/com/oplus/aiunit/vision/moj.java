package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SecurityShareBaseService.kt */
/* loaded from: classes8.dex */
public abstract class moj implements ila, hla {
    @Override // com.oplus.aiunit.vision.ila
    public jpj a(ipj ipj) {
        Intrinsics.checkNotNullParameter(ipj, "securityShareRequest");
        qlc qlc = ipj.f5593a;
        zwh f = f(qlc);
        if (f.f13172a || f.b) {
            kg8.e("SecurityShareBaseService", "executeSecurityShare hasPrivateInfo = " + f, null);
            boolean z = ipj.c;
            String d = d(qlc, z);
            if (d == null) {
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                Intrinsics.checkNotNullParameter(w, "filePath");
                return new jpj(2, "security_share_other_error", w);
            } else if (e(d, g(qlc), ipj.b, z)) {
                Intrinsics.checkNotNullParameter(d, "filePath");
                return new jpj(1, "security_share_success", d);
            } else {
                Intrinsics.checkNotNullParameter(d, "filePath");
                return new jpj(2, "security_share_exif_error", d);
            }
        } else {
            kg8.e("SecurityShareBaseService", "executeSecurityShare no privateInfo", null);
            String w2 = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
            Intrinsics.checkNotNullParameter(w2, "filePath");
            return new jpj(4, "security_share_no_need_do", w2);
        }
    }

    @Override // com.oplus.aiunit.vision.hla
    public boolean e(String str, List list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "cacheFilePath");
        Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
        return true;
    }

    public List<Long> g(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return CollectionsKt.emptyList();
    }

    public final String h(String str, boolean z) {
        String str2;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "srcFilePath");
        String m = a.m(str);
        if (z) {
            str2 = noj.b() + System.currentTimeMillis() + FilenameUtils.EXTENSION_SEPARATOR + FilesKt.getExtension(new File(str));
        } else {
            str2 = noj.b() + m;
        }
        String b = noj.b();
        if (b != null) {
            tt7 tt7 = new tt7(b);
            if (!tt7.e()) {
                z2 = tt7.x();
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            kg8.o("SecurityShareBaseService", "getCacheSaveFilePath !SecurityShareCacheFileUtils.checkCacheExists() ", null);
        }
        return str2;
    }

    @Override // com.oplus.aiunit.vision.hla
    public final void b() {
    }

    @Override // com.oplus.aiunit.vision.ila
    public void c() {
    }
}
