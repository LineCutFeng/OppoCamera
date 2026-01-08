package com.google.common.io;

import com.google.common.io.TempFileCreator;
import java.nio.file.attribute.FileAttribute;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e implements TempFileCreator.JavaNioCreator.PermissionSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FileAttribute f1463a;

    public /* synthetic */ e(FileAttribute fileAttribute) {
        this.f1463a = fileAttribute;
    }

    @Override // com.google.common.io.TempFileCreator.JavaNioCreator.PermissionSupplier
    public final FileAttribute get() {
        return TempFileCreator.JavaNioCreator.lambda$userPermissions$3(this.f1463a);
    }
}
