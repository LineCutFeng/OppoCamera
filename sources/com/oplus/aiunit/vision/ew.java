package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ew implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f3867a;

    public /* synthetic */ ew(a aVar) {
        this.f3867a = aVar;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        boolean z;
        xpa xpa;
        cee cee;
        kv kvVar;
        a aVar = this.f3867a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "key");
        kg8.e("AdjustmentVM", "value observer key : " + str + " , value = " + obj, null);
        AdjustEntry adjustEntry = aVar.g;
        if (adjustEntry != null && adjustEntry.c() == AdjustEntry.AdjustAttr.AUTO_ENHANCE.getOrder()) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }");
            HashMap hashMap = (HashMap) obj;
            HashMap<Integer, AdjustEntry> hashMap2 = aVar.k;
            Iterator<Map.Entry<Integer, AdjustEntry>> it = hashMap2.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                z = true;
                boolean z2 = false;
                xpa = aVar.c;
                if (!hasNext) {
                    break;
                }
                Map.Entry<Integer, AdjustEntry> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Map.Entry<Integer, AdjustEntry> entry = next;
                AdjustEntry value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                AdjustEntry adjustEntry2 = value;
                String b = adjustEntry2.b();
                if (AdjustEntry.e(adjustEntry2)) {
                    if (hashMap.containsKey(b)) {
                        Object obj2 = hashMap.get(b);
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                        float floatValue = ((Float) obj2).floatValue();
                        Intrinsics.checkNotNull(b);
                        AdjustEntry.AdjustState adjustState = AdjustEntry.AdjustState.ENABLE;
                        aVar.p(b, floatValue, adjustState);
                        float t = aVar.t(adjustEntry2, floatValue);
                        adjustEntry2.h = adjustState;
                        int i = (int) t;
                        int c = adjustEntry2.c();
                        int i2 = adjustEntry2.f;
                        adjustEntry2.d(i);
                        if (!(xpa == null || (kvVar = (kv) han.b(xpa, "AdjustmentVM/UiState")) == null)) {
                            sl6 sl6 = kvVar.l.get(c);
                            if (sl6.isDisableStyle()) {
                                sl6.setDisableStyle(false);
                                z2 = true;
                            }
                            if (i2 != i) {
                                sl6.setOldLoadProgress(aVar.q(Float.valueOf((float) i2), Float.valueOf(100.0f)));
                                sl6.setLoadProgress(aVar.q(Float.valueOf((float) i), Float.valueOf(100.0f)));
                            } else {
                                z = z2;
                            }
                            if (z) {
                                Job unused = BuildersKt__Builders_commonKt.launch$default(aVar, tfj.i(Dispatchers.INSTANCE), null, new iw(kvVar, c, aVar, null), 2, null);
                            }
                        }
                    }
                    Integer key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    hashMap2.put(key, adjustEntry2);
                }
            }
            if (xpa != null && (cee = (cee) han.b(xpa, "OperatingVM/Record")) != null) {
                yde yde = cee.f2759a;
                String e = yde.e();
                AvEffect.c.f14096a.getClass();
                if (Intrinsics.areEqual(e, AvEffect.c.b)) {
                    yde.l(aVar.l);
                    qlc qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
                    if (qlc == null || !vlc.r(qlc)) {
                        z = false;
                    }
                    if (z) {
                        han.d(xpa, "AdjustmentVM/AdjustAuto", aVar.l);
                        kg8.e("AdjustmentVM", "updateLastAdjustRecord adjustRecord = " + aVar.l, null);
                    }
                }
            }
        }
    }
}
