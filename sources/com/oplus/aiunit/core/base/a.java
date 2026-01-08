package com.oplus.aiunit.core.base;

import com.oplus.aiunit.core.callback.DetectStateCallback;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1620a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(String str, int i, String str2) {
        this.f1620a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DetectStateCallback) obj).onAllFail(this.f1620a, this.b, this.c);
    }
}
