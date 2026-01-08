package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* compiled from: AbsVideoLabelClassifyEngine.java */
/* loaded from: classes9.dex */
public final class fp implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f4228a;

    public fp(Context context) {
        this.f4228a = context;
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        ign ign = new ign();
        Context context = this.f4228a;
        jgn jgn = new jgn(context, ign);
        qpi qpi = hashMap.get(jgn.t);
        int i = gp.b;
        kg8.c("gp", 5, new Function0() { // from class: com.oplus.aiunit.vision.ep
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "onSuccess:" + qpi.this;
            }
        });
        ign.e = qpi;
        if (context instanceof GalleryApplication) {
            ((IDownloadAbility) ((GalleryApplication) context).a(IDownloadAbility.class)).j4(IDownloadAbility.Priority.BACKGROUND, null, jgn, true);
        }
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        int i2 = gp.b;
        hx2.b("onFailure, code = ", i, "gp");
    }
}
