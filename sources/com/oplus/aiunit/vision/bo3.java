package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class bo3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f2449a;
    public final /* synthetic */ long b;

    public /* synthetic */ bo3(Activity activity, long j) {
        this.f2449a = activity;
        this.b = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity = this.f2449a;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        CloudSyncTrackHelper.s(1, 3);
        mo3 mo3 = new mo3(activity);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new eo3(this.b, mo3, activity, null), 2, null);
    }
}
