package com.oplus.gallery.cloudsyncpage.gcloud;

import com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncStatusManager;
import com.oplus.gallery.framework.abilities.gcloudsync.statistics.GCloudSyncTrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GCloudSettingsActivity.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<Unit> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        GCloudSyncStatusManager.INSTANCE.gotoUpgradeStorageInPhotos(GCloudSyncStatusManager.GooglePhotosStorageUpgradeEntryPoint.SETTINGS);
        GCloudSyncTrackHelper.INSTANCE.trackItemClick("g_g_s");
    }
}
