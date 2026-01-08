package com.oplus.aiunit.vision;

import com.oplus.aiunit.download.core.DownloadInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class fh extends bqk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2<Integer, Long, Unit> f4129a;

    public fh(s5b s5b) {
        this.f4129a = s5b;
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onQuery(DownloadInfo downloadInfo) {
        Unit unit;
        kg8.b("AIUnitDownloadAbility", 3, "queryDownloadState info:" + downloadInfo);
        Function2<Integer, Long, Unit> function2 = this.f4129a;
        if (downloadInfo != null) {
            function2.invoke(Integer.valueOf(downloadInfo.getState()), Long.valueOf(downloadInfo.getFullSize()));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            function2.invoke(0, 0L);
        }
    }
}
