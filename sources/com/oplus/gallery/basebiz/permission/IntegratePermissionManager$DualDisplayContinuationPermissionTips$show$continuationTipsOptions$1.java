package com.oplus.gallery.basebiz.permission;

import android.app.ActivityOptions;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntegratePermissionManager.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/basebiz/permission/IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1", "Landroidx/core/app/ActivityOptionsCompat;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIntegratePermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
/* loaded from: classes8.dex */
public final class IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1 extends ActivityOptionsCompat {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13460a;

    public IntegratePermissionManager$DualDisplayContinuationPermissionTips$show$continuationTipsOptions$1(int i) {
        this.f13460a = i;
    }

    @Override // androidx.core.app.ActivityOptionsCompat
    public final Bundle toBundle() {
        ActivityOptions makeBasic = ActivityOptions.makeBasic();
        makeBasic.setLaunchDisplayId(this.f13460a);
        return makeBasic.toBundle();
    }
}
