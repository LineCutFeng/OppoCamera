package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkTextContentWindow.kt */
@SourceDebugExtension({"SMAP\nWatermarkTextContentWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkTextContentWindow.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/popupwindow/WatermarkTextContentWindow$show$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1855#2,2:150\n*S KotlinDebug\n*F\n+ 1 WatermarkTextContentWindow.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/popupwindow/WatermarkTextContentWindow$show$3\n*L\n92#1:150,2\n*E\n"})
/* loaded from: classes10.dex */
public final class yzn extends Lambda implements Function1<List<dxc>, Unit> {
    final /* synthetic */ List<dxc> $menuList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzn(List<dxc> list) {
        super(1);
        this.$menuList = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<dxc> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<dxc> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (dxc dxc : this.$menuList) {
            list.add(dxc);
        }
    }
}
