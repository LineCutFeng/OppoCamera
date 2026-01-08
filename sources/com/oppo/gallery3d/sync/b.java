package com.oppo.gallery3d.sync;

import com.oppo.gallery3d.sync.SyncGallery3dService;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SyncGallery3dService.AnonymousClass1 f16304a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(SyncGallery3dService.AnonymousClass1 r1, String str) {
        this.f16304a = r1;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SyncGallery3dService.AnonymousClass1.b(this.f16304a, this.b, (List) obj);
    }
}
