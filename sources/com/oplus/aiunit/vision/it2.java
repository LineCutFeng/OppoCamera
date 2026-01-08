package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class it2 extends Lambda implements Function0<String> {
    final /* synthetic */ a $album;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public it2(a aVar) {
        super(0);
        this.$album = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "makeAlbumPathByMaxBucketId: not found valid bucket id return " + this.$album.f13970a + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$album.c;
    }
}
