package com.oplus.aiunit.vision;

import com.oplus.aiunit.download.core.DownloadInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: AIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class gh extends bqk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function4<String, Integer, Long, Long, Unit> f4579a;

    public gh(eij eij) {
        this.f4579a = eij;
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onQuery(DownloadInfo downloadInfo) {
        Unit unit;
        kg8.b("AIUnitDownloadAbility", 3, "queryDownloadState info:" + downloadInfo);
        Function4<String, Integer, Long, Long, Unit> function4 = this.f4579a;
        if (downloadInfo != null) {
            function4.invoke(downloadInfo.getGroupName(), Integer.valueOf(downloadInfo.getState()), Long.valueOf(downloadInfo.getFullSize()), Long.valueOf(downloadInfo.getOffsetSize()));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            function4.invoke("", 0, 0L, 0L);
        }
    }
}
