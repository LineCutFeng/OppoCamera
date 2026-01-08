package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoEdgeEditorImpl.kt */
@SourceDebugExtension({"SMAP\nVideoEdgeEditorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEdgeEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/edge/VideoEdgeEditorImpl\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,291:1\n46#2,3:292\n46#2,3:311\n46#2,3:331\n372#3,7:295\n372#3,7:303\n372#3,7:314\n372#3,7:322\n372#3,7:334\n1855#4:302\n1856#4:310\n1855#4:321\n1856#4:330\n1855#4,2:341\n1855#4:343\n1856#4:346\n1#5:329\n215#6,2:344\n*S KotlinDebug\n*F\n+ 1 VideoEdgeEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/edge/VideoEdgeEditorImpl\n*L\n107#1:292,3\n176#1:311,3\n260#1:331,3\n126#1:295,7\n131#1:303,7\n197#1:314,7\n200#1:322,7\n261#1:334,7\n128#1:302\n128#1:310\n199#1:321\n199#1:330\n262#1:341,2\n280#1:343\n280#1:346\n281#1:344,2\n*E\n"})
/* loaded from: classes10.dex */
public final class xcn {

    /* renamed from: a  reason: collision with root package name */
    public final wam f12059a;
    public jbe b;
    public final LinkedHashMap c = new LinkedHashMap();
    public boolean d = true;
    public float e = 1.0f;

    public xcn(NvsStreamingContext nvsStreamingContext, wam wam) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        this.f12059a = wam;
    }

    public final win a() {
        clm<?, ?> c = this.f12059a.c(TrackType.VIDEO);
        if (c instanceof win) {
            return (win) c;
        }
        return null;
    }

    public final void b() {
        win a2 = a();
        if (a2 == null) {
            kg8.K("VideoEdgeEditorImpl", "getOrLog: [removeScaleFx] videoTrack is null.", null);
            a2 = null;
        }
        if (a2 != null) {
            LinkedHashMap linkedHashMap = this.c;
            Object obj = linkedHashMap.get("Transform 2D");
            if (obj == null) {
                obj = new LinkedHashMap();
                linkedHashMap.put("Transform 2D", obj);
            }
            Map map = (Map) obj;
            Iterator<dcn> it = a2.iterator();
            while (it.hasNext()) {
                dcn next = it.next();
                NvsVideoFx nvsVideoFx = (NvsVideoFx) map.get(next);
                if (nvsVideoFx != null) {
                    int fxCount = ((NvsVideoClip) next.f6256a).getFxCount();
                    for (int i = 0; i < fxCount; i++) {
                        NvsVideoClip nvsVideoClip = (NvsVideoClip) next.f6256a;
                        if (Intrinsics.areEqual(nvsVideoClip.getFxByIndex(i), nvsVideoFx)) {
                            nvsVideoClip.removeFx(i);
                            map.remove(next);
                        }
                    }
                }
            }
        }
        this.e = 1.0f;
    }
}
