package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COERenderer.kt */
@SourceDebugExtension({"SMAP\nCOERenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/LinkProxyImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,772:1\n1855#2,2:773\n*S KotlinDebug\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/LinkProxyImpl\n*L\n81#1:773,2\n*E\n"})
/* loaded from: classes4.dex */
public final class rnb implements uca {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Integer, uia> f9547a;
    public final Map<String, List<Function1<String, Unit>>> b;

    public rnb(CopyOnWriteArrayList<BaseRenderer> copyOnWriteArrayList, HashMap<Integer, uia> hashMap, Map<String, List<Function1<String, Unit>>> map) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "layers");
        Intrinsics.checkNotNullParameter(hashMap, "playMap");
        Intrinsics.checkNotNullParameter(map, "notifiers");
        this.f9547a = hashMap;
        this.b = map;
        Iterator<BaseRenderer> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, Animator> animators = it.next().getAnimators();
            if (animators != null) {
                for (Map.Entry<String, Animator> entry : animators.entrySet()) {
                    this.f9547a.put(Integer.valueOf(entry.getValue().getData().getId()), entry.getValue());
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uca
    public final void a(String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "key");
        List<Function1<String, Unit>> list = this.b.get(str);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Function1 function1 = (Function1) it.next();
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                function1.invoke(str3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uca
    public final uia b(int i) {
        return this.f9547a.get(Integer.valueOf(i));
    }
}
