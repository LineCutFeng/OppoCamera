package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustmentVM.kt */
/* loaded from: classes10.dex */
public final class hw extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ List<yde> $recordList;
    final /* synthetic */ Function1<Bitmap, Unit> $result;
    final /* synthetic */ a this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hw(Function1<? super Bitmap, Unit> function1, a aVar, List<? extends yde> list) {
        super(4);
        this.$result = function1;
        this.this$0 = aVar;
        this.$recordList = list;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.$result.invoke(bitmap);
        this.this$0.f9810a.b.k(CollectionsKt.reversed(this.$recordList), b77.a(wh1.d), true);
        a aVar = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar2 = aVar.r;
        if (aVar2 != null) {
            aVar.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar2);
            aVar.r = null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
