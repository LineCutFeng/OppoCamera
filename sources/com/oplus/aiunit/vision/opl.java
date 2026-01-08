package com.oplus.aiunit.vision;

import android.os.ParcelFileDescriptor;
import java.io.FileDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TBLPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class opl extends Lambda implements Function0<String> {
    final /* synthetic */ ParcelFileDescriptor $pfd;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public opl(ParcelFileDescriptor parcelFileDescriptor) {
        super(0);
        this.$pfd = parcelFileDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<getVideoSourceSize> fileDescriptor=");
        sb.append(this.$pfd.getFileDescriptor());
        sb.append(" isValid=");
        FileDescriptor fileDescriptor = this.$pfd.getFileDescriptor();
        sb.append(fileDescriptor != null ? Boolean.valueOf(fileDescriptor.valid()) : null);
        sb.append(" source is invalid, skip retrieve olive video size.");
        return sb.toString();
    }
}
