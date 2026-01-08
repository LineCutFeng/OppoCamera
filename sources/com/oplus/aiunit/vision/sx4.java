package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: CreateAlbumSelectionSaveStrategyImpl.kt */
/* loaded from: classes8.dex */
public final class sx4 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Bundle, Unit> f10123a;
    public final /* synthetic */ ux4 b;
    public final /* synthetic */ SelectInputData c;
    public final /* synthetic */ List<fue> d;

    public sx4(Function1 function1, ux4 ux4, SelectInputData selectInputData, ArrayList arrayList) {
        this.f10123a = function1;
        this.b = ux4;
        this.c = selectInputData;
        this.d = arrayList;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        Function1<Bundle, Unit> function1 = this.f10123a;
        if (z) {
            this.b.getClass();
            function1.invoke(ux4.g(this.c, this.d));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(FontsContractCompat.Columns.RESULT_CODE, 0);
        bundle.putBoolean("download_orig_fail", true);
        function1.invoke(bundle);
    }
}
