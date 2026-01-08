package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditorTrackerHelper.kt */
/* loaded from: classes11.dex */
public final class xdn extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $editFrom;
    final /* synthetic */ int $ifSaveVideo;
    final /* synthetic */ String $saveType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xdn(int i, String str, String str2) {
        super(1);
        this.$ifSaveVideo = i;
        this.$saveType = str;
        this.$editFrom = str2;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        singleTrack.putProperty("item_click", VideoEditorTrackerHelper.b.toString());
        VideoEditorTrackerHelper.f15689a.getClass();
        HashMap hashMap = new HashMap();
        try {
            Result.Companion companion = Result.Companion;
            Collection<egn> values = tgn.e.a().f().values();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
            for (egn egn : values) {
                arrayList.add(egn.f3678a);
            }
            List list = CollectionsKt.toList(arrayList);
            HashMap e = VideoEditorTrackerHelper.e();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : e.entrySet()) {
                if (list.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List list2 = CollectionsKt.toList(CollectionsKt.flatten(linkedHashMap.values()));
            List<VideoEditorTrackerHelper.a> list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (VideoEditorTrackerHelper.a aVar : list3) {
                arrayList2.add(Long.valueOf(aVar.b));
            }
            hashMap.put("source_size", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList2), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list4 = list2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            for (VideoEditorTrackerHelper.a aVar2 : list4) {
                arrayList3.add(aVar2.c);
            }
            hashMap.put("source_resolution", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList3), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list5 = list2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            for (VideoEditorTrackerHelper.a aVar3 : list5) {
                arrayList4.add(Long.valueOf(aVar3.d));
            }
            hashMap.put("source_duration", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList4), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list6 = list2;
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
            for (VideoEditorTrackerHelper.a aVar4 : list6) {
                arrayList5.add(aVar4.e);
            }
            hashMap.put("source_mimetype", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList5), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list7 = list2;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
            for (VideoEditorTrackerHelper.a aVar5 : list7) {
                arrayList6.add(aVar5.f);
            }
            hashMap.put("source_hdr_type", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList6), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list8 = list2;
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
            for (VideoEditorTrackerHelper.a aVar6 : list8) {
                arrayList7.add(aVar6.g);
            }
            hashMap.put("source_type", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList7), ",", null, null, 0, null, null, 62, null));
            List<VideoEditorTrackerHelper.a> list9 = list2;
            ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10));
            for (VideoEditorTrackerHelper.a aVar7 : list9) {
                arrayList8.add(aVar7.h);
            }
            hashMap.put("source_fps", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.toList(arrayList8), ",", null, null, 0, null, null, 62, null));
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        singleTrack.putProperties(hashMap);
        singleTrack.putProperty("exit_msg", VideoEditorTrackerHelper.c.toString());
        singleTrack.putProperty("save_video", Integer.valueOf(this.$ifSaveVideo));
        singleTrack.putProperty("save_type", this.$saveType);
        singleTrack.putProperty("edit_from", this.$editFrom);
        singleTrack.save();
        VideoEditorTrackerHelper.f();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }
}
