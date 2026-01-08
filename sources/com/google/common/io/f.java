package com.google.common.io;

import com.google.common.io.TempFileCreator;
import java.io.IOException;
import java.nio.file.attribute.FileAttribute;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements TempFileCreator.JavaNioCreator.PermissionSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IOException f1464a;

    public /* synthetic */ f(IOException iOException) {
        this.f1464a = iOException;
    }

    @Override // com.google.common.io.TempFileCreator.JavaNioCreator.PermissionSupplier
    public final FileAttribute get() {
        return TempFileCreator.JavaNioCreator.lambda$userPermissions$4(this.f1464a);
    }
}
