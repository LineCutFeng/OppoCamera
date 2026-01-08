package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.bd9;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yc9 implements MediaStoreScannerHelper.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12492a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yc9(int i, Object obj, Object obj2, Object obj3) {
        this.f12492a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.c
    public final void onScanCompleted(String str, Uri uri) {
        fue fue;
        int i = this.f12492a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                bw7 bw7 = (bw7) obj3;
                Function1 function1 = (Function1) obj2;
                bd9.b bVar = (bd9.b) obj;
                Intrinsics.checkNotNullParameter(function1, "$operatorStateCallback");
                Intrinsics.checkNotNullParameter(bVar, "$saveParams");
                String b = bw7.b();
                Intrinsics.checkNotNullExpressionValue(b, "getFilePath(...)");
                qwb o = fwb.o(b);
                fue fue2 = null;
                if (o != null) {
                    fue = o.b;
                } else {
                    fue = null;
                }
                if (fue != null) {
                    fue2 = j45.e(fue);
                }
                function1.invoke(new xc9(uri, fue, fue2, bw7.b(), bVar.f2319a, 0));
                return;
            default:
                nli.a((ArrayList) obj3, (wli) obj2, (ArrayList) obj, str, uri);
                return;
        }
    }
}
