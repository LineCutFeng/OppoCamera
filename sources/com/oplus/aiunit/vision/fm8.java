package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProducedArtifactAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class fm8 extends Lambda implements Function0<String> {
    final /* synthetic */ OpenFileMode $openFileMode;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fm8(Uri uri, OpenFileMode openFileMode) {
        super(0);
        this.$uri = uri;
        this.$openFileMode = openFileMode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[useFileExtendedContainer] failed to set data source, uri: " + this.$uri + ", openFileMode: " + this.$openFileMode;
    }
}
