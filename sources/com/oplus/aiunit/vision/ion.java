package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkCameraAutoTestUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkCameraAutoTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil$getAllPhotoAndVideoListViewData$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraAutoTestUtil.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraAutoTestUtil$getAllPhotoAndVideoListViewData$1$1\n*L\n205#1:343,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ion extends Lambda implements Function1<Map<WatermarkMasterStyle, iqa>, Unit> {
    final /* synthetic */ List<pzn> $allPhotoListViewData;
    final /* synthetic */ List<pzn> $allVideoListViewData;
    final /* synthetic */ Function1<Pair<? extends List<pzn>, ? extends List<pzn>>, Unit> $callback;
    final /* synthetic */ List<pzn> $restrictStyleListViewData;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.Pair<? extends java.util.List<com.oplus.aiunit.vision.pzn>, ? extends java.util.List<com.oplus.aiunit.vision.pzn>>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ion(List<pzn> list, List<pzn> list2, Function1<? super Pair<? extends List<pzn>, ? extends List<pzn>>, Unit> function1, List<pzn> list3) {
        super(1);
        this.$allPhotoListViewData = list;
        this.$restrictStyleListViewData = list2;
        this.$callback = function1;
        this.$allVideoListViewData = list3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<WatermarkMasterStyle, iqa> map) {
        invoke(map);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<WatermarkMasterStyle, iqa> map) {
        Intrinsics.checkNotNullParameter(map, "styleMap");
        Set<WatermarkMasterStyle> keySet = map.keySet();
        List<pzn> list = this.$allPhotoListViewData;
        for (WatermarkMasterStyle watermarkMasterStyle : keySet) {
            list.add(new pzn(watermarkMasterStyle.getStyleId(), watermarkMasterStyle.getTitle(), watermarkMasterStyle.getDescription(), 248));
        }
        this.$allPhotoListViewData.addAll(this.$restrictStyleListViewData);
        this.$callback.invoke(new Pair<>(this.$allPhotoListViewData, this.$allVideoListViewData));
    }
}
