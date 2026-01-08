package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.zbc;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MateriaDownloadLoader.kt */
/* loaded from: classes9.dex */
public final class bcc extends csk {
    public final /* synthetic */ f3j b;
    public final /* synthetic */ fcc c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bcc(String str, f3j f3j, fcc fcc) {
        super(str);
        this.b = f3j;
        this.c = fcc;
    }

    @Override // com.oplus.aiunit.vision.csk, com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        StringBuilder sb = new StringBuilder("[onFailure] url: ");
        que que = que.b;
        String str = this.f2974a;
        xr4.c(que, str, sb, ", resName: ");
        sb.append(this.b.b);
        sb.append(", result: ");
        sb.append(c5i);
        kg8.l("MateriaDownloadLoader", 3, sb.toString(), null);
        fcc.a(this.c, str, c5i);
    }

    @Override // com.oplus.aiunit.vision.csk, com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
        StringBuilder sb = new StringBuilder("[onCancel] url: ");
        que que = que.b;
        String str = this.f2974a;
        sb.append(que.a(str));
        kg8.G(3, "MateriaDownloadLoader", sb.toString());
        fcc.a(this.c, str, new c5i(ProcessResultCode.FAIL));
    }

    @Override // com.oplus.aiunit.vision.csk, com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        ArrayList arrayList;
        Object obj;
        String str;
        if (bi8.H()) {
            kg8.b("MateriaDownloadLoader", 3, "[onProgress] url: " + que.b.a(this.f2974a) + ", progress: " + i);
        }
        fcc fcc = this.c;
        String str2 = this.f2974a;
        List<zbc> list = fcc.b;
        Intrinsics.checkNotNullExpressionValue(list, "downloadListeners");
        synchronized (list) {
            arrayList = new ArrayList(fcc.b);
            Unit unit = Unit.INSTANCE;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zbc zbc = (zbc) it.next();
            Iterator<T> it2 = zbc.b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (Intrinsics.areEqual(((f3j) obj).d, str2)) {
                    break;
                }
            }
            f3j f3j = (f3j) obj;
            if (!(f3j == null || (str = f3j.d) == null)) {
                Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
                zbc.a().put(str, new Triple<>(zbc.a.DOWNLOADING, null, Integer.valueOf(i)));
                int i2 = 0;
                for (Map.Entry<String, Triple<zbc.a, c5i, Integer>> entry : zbc.a().entrySet()) {
                    i2 += entry.getValue().getThird().intValue();
                }
                zbc.d(i2 / zbc.a().size());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.csk, com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        f3j g;
        StringBuilder sb = new StringBuilder("[onSuccess] url: ");
        xr4.c(que.b, this.f2974a, sb, ", resName: ");
        t58.c(sb, this.b.b, "MateriaDownloadLoader", 3);
        fcc.a(this.c, this.f2974a, new c5i(ProcessResultCode.SUCCESS));
        fcc fcc = this.c;
        f3j f3j = this.b;
        fcc.getClass();
        String str = f3j.f3952a;
        if (!(str == null || (g = h2j.f4894a.g(str)) == null)) {
            synchronized (fcc.d) {
                if ((!StringsKt.isBlank(g.f)) && (!StringsKt.isBlank(g.b))) {
                    ArrayList<f3j> arrayList = (ArrayList) fcc.d.get(f3j.d);
                    if (arrayList != null) {
                        for (f3j f3j2 : arrayList) {
                            f3j a2 = f3j.a(f3j2, null, g.b, null, g.f, 477);
                            h2j.f4894a.d(a2, false);
                            if (a2.c == RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue() || a2.c == RestrictWatermarkResourceType.ICON_IMAGE.getValue()) {
                                new xzi();
                                xzi.y(a2);
                            }
                        }
                    }
                    fcc.d.remove(f3j.d);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
