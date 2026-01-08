package com.oplus.gallery.cloudsyncpage.gcloud;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GCloudSettingsActivity.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ Long $limit;
    final /* synthetic */ Long $usage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Long l, Long l2) {
        super(0);
        this.$limit = l;
        this.$usage = l2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshStorageSpaceItem limit:" + this.$limit + ", usage:" + this.$usage;
    }
}
