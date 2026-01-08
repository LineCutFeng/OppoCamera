package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.linker.api.DisplayDevice;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HeyOafCast.kt */
@SourceDebugExtension({"SMAP\nHeyOafCast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeyOafCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/oaf/HeyOafCast$startSearchDevice$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1154:1\n1855#2,2:1155\n1855#2,2:1157\n*S KotlinDebug\n*F\n+ 1 HeyOafCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/oaf/HeyOafCast$startSearchDevice$1\n*L\n752#1:1155,2\n760#1:1157,2\n*E\n"})
/* loaded from: classes9.dex */
public final class my9 implements jja {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hy9 f7380a;

    public my9(hy9 hy9) {
        this.f7380a = hy9;
    }

    @Override // com.oplus.aiunit.vision.jja
    public final void a(List<? extends DisplayDevice> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "deviceList");
        if (bi8.f2380a) {
            String str = "ability=";
            for (DisplayDevice displayDevice : list) {
                StringBuilder a2 = wdo.a(str);
                a2.append(displayDevice.getAbility());
                a2.append(FileHighlighter.PARAMS_DIVIDER);
                str = a2.toString();
            }
            if3.b("startQueryDevice onQueriedCastDeviceResult abilities=", "count=" + list.size() + ' ' + str, "HeyOafCast", null);
        }
        hy9 hy9 = this.f7380a;
        synchronized (hy9.h) {
            hy9.h.clear();
            for (DisplayDevice displayDevice2 : list) {
                kg8.e("HeyOafCast", "startQueryDevice onQueriedCastDeviceResult device=" + displayDevice2.getName() + ' ' + displayDevice2.getAbility(), null);
                if (displayDevice2.getAbility() == -1 || (displayDevice2.getAbility() & 128) != 128) {
                    z = false;
                } else {
                    z = true;
                }
                kg8.e("HeyOafCast", "startQueryDevice onQueriedCastDeviceResult isSupportAdaptive=" + z, null);
                if (z) {
                    hy9.h.add(new oy9(displayDevice2));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        hy9 hy92 = this.f7380a;
        u5a u5a = hy92.i;
        if (u5a != null) {
            u5a.c(hy92.h);
        }
    }

    @Override // com.oplus.aiunit.vision.jja
    public final void b(int i) {
        kg8.e("HeyOafCast", "startQueryDevice onQueriedFail errorCode=" + i, null);
        String valueOf = String.valueOf(i);
        Intrinsics.checkNotNullParameter(valueOf, "errorMsg");
        ynm.c(kom.b, "2006022003", "2006022", null, false, new l83("0", valueOf), 12);
    }
}
