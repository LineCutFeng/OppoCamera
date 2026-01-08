package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.aiunit.vision.ewi;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class zjm extends Lambda implements Function0<ArrayList<ewi.b>> {
    final /* synthetic */ ojm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zjm(ojm ojm) {
        super(0);
        this.this$0 = ojm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<ewi.b> invoke() {
        int i;
        fin fin = (fin) this.this$0.r.getValue();
        String[] strArr = ewi.f3872a;
        Intrinsics.checkNotNullParameter(fin, "spec");
        Size size = new Size(fin.f4158a, fin.b);
        if (!ewi.f(ewi.b("4K"), size)) {
            i = 5;
        } else if (!ewi.f(ewi.b("2K"), size)) {
            i = 4;
        } else if (!ewi.f(ewi.b("1080p"), size)) {
            i = 3;
        } else {
            i = (ewi.f(ewi.b("720p"), size) && !ewi.f(ewi.b("480p"), size)) ? 1 : 2;
        }
        ArrayList<ewi.b> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < i; i2++) {
            String str = ewi.f3872a[i2];
            arrayList.add(new ewi.b(i2, ewi.b[i2], str, str));
        }
        kg8.c("ResolutionUtil", 3, new iwi(fin, i));
        return arrayList;
    }
}
