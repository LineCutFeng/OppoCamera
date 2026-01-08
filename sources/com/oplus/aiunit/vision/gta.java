package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageExtendedDataWriter.kt */
/* loaded from: classes9.dex */
public final class gta {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4734a;
    public final Uri b;
    public boolean c;
    public FileExtendedContainer d;
    public FileExtendedContainer.Editor e;

    public gta(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        this.f4734a = context;
        this.b = uri;
    }
}
