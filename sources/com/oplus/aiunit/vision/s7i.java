package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.IBinder;

/* compiled from: ProviderCursor.java */
/* loaded from: classes4.dex */
public final class s7i extends MatrixCursor {
    public static final String[] b = {"col"};
    public static volatile s7i c = null;

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f9789a;

    public s7i(String[] strArr, IBinder iBinder) {
        super(strArr);
        Bundle bundle = new Bundle();
        this.f9789a = bundle;
        bundle.putBinder("IBinder", iBinder);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final Bundle getExtras() {
        return this.f9789a;
    }
}
