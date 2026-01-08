package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class pd0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ cge $virtualAlbum;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pd0(int i, cge cge) {
        super(0);
        this.$albumId = i;
        this.$virtualAlbum = cge;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getOrCreateVirtualAlbum: bucket is not found,create " + this.$albumId + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$virtualAlbum.c;
    }
}
