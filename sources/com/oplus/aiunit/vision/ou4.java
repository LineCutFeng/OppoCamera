package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.pu4;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ou4 implements MediaStoreScannerHelper.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f8224a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ pu4 c;

    public /* synthetic */ ou4(Ref.IntRef intRef, ArrayList arrayList, pu4 pu4) {
        this.f8224a = intRef;
        this.b = arrayList;
        this.c = pu4;
    }

    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.c
    public final void onScanCompleted(String str, Uri uri) {
        Ref.IntRef intRef = this.f8224a;
        Intrinsics.checkNotNullParameter(intRef, "$scanCount");
        ArrayList arrayList = this.b;
        Intrinsics.checkNotNullParameter(arrayList, "$paths");
        pu4 pu4 = this.c;
        Intrinsics.checkNotNullParameter(pu4, "this$0");
        int i = intRef.element + 1;
        intRef.element = i;
        int ceil = (int) Math.ceil(((((double) i) / ((double) arrayList.size())) * ((double) 10)) + ((double) 90));
        kg8.c("CopyFileHelper", 3, new su4(intRef, arrayList, ceil));
        pu4.b bVar = pu4.f8688a;
        if (bVar != null) {
            bVar.a(ceil);
        }
    }
}
