package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Request;

/* compiled from: OrigDownloadTrackHelper.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTrackHelper.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTrackHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: classes8.dex */
public final class fke {
    public static final nui a(Request request) {
        Intrinsics.checkNotNullParameter(request, "$this$getAttachInfo");
        return (nui) request.tag(nui.class);
    }

    public static void b(String str, Function1 function1) {
        ynm.c(kom.b, str, "2006014", new DcsSingleTrackTemplate(), false, function1, 8);
    }

    public static final void c(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            obj.wait();
        } catch (InterruptedException unused) {
            kg8.K("ObjectExt", "unexpected interrupt: " + obj, null);
        }
    }
}
