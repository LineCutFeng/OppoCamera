package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tki;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RecycleAlbumEncryptBinding.kt */
/* loaded from: classes8.dex */
public final class rji implements tki.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ sji f9510a;

    public rji(sji sji) {
        this.f9510a = sji;
    }

    @Override // com.oplus.aiunit.vision.tki.a
    public final void a() {
        sji sji = this.f9510a;
        sji.getClass();
        kg8.c("RecycleAlbumEncryptBinding", 3, lji.INSTANCE);
        sji.c(false);
        Job unused = BuildersKt__Builders_commonKt.launch$default(sji.b, tfj.b(Dispatchers.INSTANCE), null, new mji(sji, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.tki.a
    public final void b() {
        sji sji = this.f9510a;
        sji.getClass();
        kg8.c("RecycleAlbumEncryptBinding", 3, pji.INSTANCE);
        sji.c(false);
        Job unused = BuildersKt__Builders_commonKt.launch$default(sji.b, tfj.b(Dispatchers.INSTANCE), null, new qji(sji, null), 2, null);
    }
}
