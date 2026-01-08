package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrigDownloadTask.kt */
/* loaded from: classes8.dex */
public final class pje extends dn9 {
    public final /* synthetic */ qje b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pje(qje qje, Handler handler) {
        super(handler);
        this.b = qje;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Context context = null;
        kg8.e("OrigDownloadTask", "onChange: allowDownloadOnMobileObserver", null);
        qje qje = this.b;
        er4 er4 = qje.r;
        if (er4 != null) {
            er4.b();
        }
        qje.r = null;
        qje.e();
        List<wt5> f = qje.f();
        FileProcessScene fileProcessScene = qje.l;
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        Intrinsics.checkNotNullParameter(f, "downloadMediaItems");
        long j = 0;
        for (wt5 wt5 : f) {
            j += wt5.f;
        }
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        int i = R$string.base_original_download_size;
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String string = context2.getString(i, a.A(j, context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        fke.b("2006014023", new eke(fileProcessScene, true, f, string));
    }
}
