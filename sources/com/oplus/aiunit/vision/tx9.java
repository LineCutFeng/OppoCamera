package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.oplus.aiunit.vision.f3l;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class tx9 implements oka {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudConfigCtrl f10566a;
    public final /* synthetic */ String b;

    public tx9(CloudConfigCtrl cloudConfigCtrl, String str) {
        this.f10566a = cloudConfigCtrl;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.oka
    public final void a(String str, f3l.a aVar) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(aVar, "headerGet");
        String invoke = aVar.invoke((f3l.a) "TAP-APP-CONF-VER");
        if (invoke != null) {
            List list = StringsKt__StringsKt.split$default(invoke, new String[]{EventType.EventAssociationExtra.JOINT}, false, 0, 6, (Object) null);
            if (list.size() >= 2) {
                String str2 = ((String) CollectionsKt.first((List<? extends Object>) list)).toString();
                int c = s6o.c(StringsKt.toIntOrNull((String) list.get(1)));
                if (Intrinsics.areEqual(str2, this.b)) {
                    this.f10566a.notifyProductUpdated(c);
                }
            }
        }
    }
}
