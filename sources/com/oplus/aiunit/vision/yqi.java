package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.z8d;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yqi implements z8d.a, ljk.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12673a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yqi(Object obj, Object obj2) {
        this.f12673a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        ((h90) this.f12673a).q((zd6.b) this.b, z);
    }

    @Override // com.oplus.aiunit.vision.z8d.a
    public final void c(OplusEnvironment.StorageType storageType, StorageLimitHelper.State state) {
        zqi.a((Ref.ObjectRef) this.f12673a, (Ref.ObjectRef) this.b, storageType, state);
    }
}
