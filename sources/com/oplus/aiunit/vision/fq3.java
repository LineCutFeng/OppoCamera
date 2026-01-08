package com.oplus.aiunit.vision;

import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fq3 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4237a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fq3(Object obj, int i) {
        this.f4237a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f4237a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "PackageChangedReceiver.onReceive: " + ((SyncStateInfo) obj);
            case 1:
                return zo5.a("[getResultEntriesFromCursorExtras] resultEntries = ", (ArrayList) obj);
            default:
                CpuFrequencyManager.Action action = muc.k;
                return dic.a((List) obj, new StringBuilder("updateMemoriesDataInfo list.size = "));
        }
    }
}
