package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* compiled from: CloudMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class kl3 implements nu7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ll3 f6366a;
    public final /* synthetic */ Ref.ObjectRef<Uri> b;
    public final /* synthetic */ Object c;

    public kl3(ll3 ll3, Ref.ObjectRef<Uri> objectRef, Object obj) {
        this.f6366a = ll3;
        this.b = objectRef;
        this.c = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.net.Uri */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.nu7
    public final void a(int i, int i2, boolean z, Uri uri) {
        if (i == this.f6366a.b.f10117a.z()) {
            this.b.element = uri;
            Object obj = this.c;
            synchronized (obj) {
                obj.notify();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nu7
    public final void b(int i, int i2) {
    }
}
