package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoAdjustEditorImpl.kt */
@SourceDebugExtension({"SMAP\nVideoAdjustEditorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoAdjustEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/adjust/VideoAdjustEditorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,141:1\n1#2:142\n372#3,7:143\n372#3,7:151\n1855#4:150\n1856#4:158\n1855#4:159\n1856#4:162\n215#5,2:160\n*S KotlinDebug\n*F\n+ 1 VideoAdjustEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/adjust/VideoAdjustEditorImpl\n*L\n81#1:143,7\n83#1:151,7\n82#1:150\n82#1:158\n131#1:159\n131#1:162\n132#1:160,2\n*E\n"})
/* loaded from: classes10.dex */
public final class obn {

    /* renamed from: a  reason: collision with root package name */
    public final wam f7975a;
    public final LinkedHashMap b = new LinkedHashMap();

    public obn(wam wam) {
        Intrinsics.checkNotNullParameter(wam, "timeline");
        this.f7975a = wam;
    }

    public final void a(HashMap<String, Object> hashMap, String str, Function1<? super NvsVideoFx, Unit> function1) {
        win win;
        Iterator<Map.Entry<String, Object>> it;
        clm<?, ?> c = this.f7975a.c(TrackType.VIDEO);
        if (c instanceof win) {
            win = (win) c;
        } else {
            win = null;
        }
        if (win == null) {
            kg8.b("VideoAdjustEditorImpl", 3, "[adjustTimeline] can't set because can't find video track");
            return;
        }
        LinkedHashMap linkedHashMap = this.b;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = new LinkedHashMap();
            linkedHashMap.put(str, obj);
        }
        Map map = (Map) obj;
        Iterator<dcn> it2 = win.iterator();
        while (it2.hasNext()) {
            dcn next = it2.next();
            Object obj2 = map.get(next);
            if (obj2 == null) {
                NvsVideoFx appendBuiltinFx = ((NvsVideoClip) next.f6256a).appendBuiltinFx(str);
                if (appendBuiltinFx != null) {
                    Intrinsics.checkNotNull(appendBuiltinFx);
                    function1.invoke(appendBuiltinFx);
                    obj2 = appendBuiltinFx;
                } else {
                    obj2 = null;
                }
                map.put(next, obj2);
            }
            NvsVideoFx nvsVideoFx = (NvsVideoFx) obj2;
            if (nvsVideoFx != null) {
                Iterator<Map.Entry<String, Object>> it3 = hashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry<String, Object> next2 = it3.next();
                    Object value = next2.getValue();
                    boolean z = true;
                    if (value instanceof Float) {
                        Number number = (Number) value;
                        it = it3;
                        if (nvsVideoFx.getFloatVal(next2.getKey()) != ((double) number.floatValue())) {
                            z = false;
                        }
                        if (!z) {
                            nvsVideoFx.setFloatVal(next2.getKey(), (double) number.floatValue());
                        }
                    } else {
                        it = it3;
                        if (value instanceof Double) {
                            Number number2 = (Number) value;
                            if (nvsVideoFx.getFloatVal(next2.getKey()) != number2.doubleValue()) {
                                z = false;
                            }
                            if (!z) {
                                nvsVideoFx.setFloatVal(next2.getKey(), number2.doubleValue());
                            }
                        } else if (value instanceof Boolean) {
                            if (!Intrinsics.areEqual(Boolean.valueOf(nvsVideoFx.getBooleanVal(next2.getKey())), value)) {
                                nvsVideoFx.setBooleanVal(next2.getKey(), ((Boolean) value).booleanValue());
                            }
                        } else if ((value instanceof String) && !Intrinsics.areEqual(nvsVideoFx.getStringVal(next2.getKey()), value)) {
                            nvsVideoFx.setStringVal(next2.getKey(), (String) value);
                        }
                    }
                    it3 = it;
                }
            }
        }
        e7c.f(win, map);
    }
}
