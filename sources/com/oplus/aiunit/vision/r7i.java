package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import android.os.Bundle;

/* compiled from: ProviderCursor.java */
/* loaded from: classes5.dex */
public final class r7i extends MatrixCursor {
    public static final String[] b = {"col"};

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f9313a;

    public r7i(Bundle bundle, String[] strArr) {
        super(strArr);
        this.f9313a = new Bundle(bundle);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final Bundle getExtras() {
        return this.f9313a;
    }
}
