package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
import java.lang.ref.WeakReference;
import java.util.Date;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.IOUtils;

/* compiled from: PhotoToPdfOperation.kt */
/* loaded from: classes8.dex */
public final class h1h implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i1h f4889a;

    public h1h(i1h i1h) {
        this.f4889a = i1h;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        String str2;
        h6i h6i;
        Context context;
        if (z) {
            if (bq4.e("is_region_cn", false, 6)) {
                str2 = (String) j21.g.getValue();
            } else {
                str2 = (String) j21.f.getValue();
            }
            pv7.s(str2);
            String format = uam.d("yyyy-MM-dd HH-mm-ss", null).format(new Date(System.currentTimeMillis()));
            i1h i1h = this.f4889a;
            if (i1h.n == null) {
                WeakReference<Context> weakReference = i1h.i;
                if (weakReference == null || (context = weakReference.get()) == null) {
                    h6i = null;
                } else {
                    h6i.a aVar = new h6i.a(context, true);
                    aVar.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new lwe(i1h, 1));
                    aVar.e = 10000;
                    aVar.j(context.getString(R$string.base_converting_to_pdf));
                    aVar.f(false);
                    aVar.e(false);
                    h6i = aVar.a();
                }
                i1h.n = h6i;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new g1h(i1h, str2 + IOUtils.DIR_SEPARATOR_UNIX + format + ".pdf", null), 2, null);
        }
    }
}
