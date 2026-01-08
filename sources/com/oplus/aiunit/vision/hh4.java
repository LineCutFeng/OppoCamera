package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CollageSolutionViewBinder.kt */
/* loaded from: classes8.dex */
public final class hh4 extends Lambda implements Function2<Uri, Function1<? super Bitmap, ? extends Unit>, Unit> {
    final /* synthetic */ lh4 $solutionViewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hh4(lh4 lh4) {
        super(2);
        this.$solutionViewModel = lh4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri, Function1<? super Bitmap, ? extends Unit> function1) {
        invoke(uri, (Function1<? super Bitmap, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(Uri uri, Function1<? super Bitmap, Unit> function1) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(function1, "onResultCallback");
        lh4 lh4 = this.$solutionViewModel;
        lh4.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(function1, "onResultCallback");
        l24 l24 = lh4.e;
        synchronized (l24) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(function1, "onResultCallback");
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            synchronized (l24) {
                bitmap = l24.c.get(uri2);
            }
        }
        if (bitmap != null) {
            function1.invoke(bitmap);
            return;
        }
        synchronized (l24) {
            l24.d.put(uri, BuildersKt__Builders_commonKt.launch$default(l24.b, Dispatchers.getIO(), null, new h24(l24, uri, function1, null), 2, null));
        }
    }
}
