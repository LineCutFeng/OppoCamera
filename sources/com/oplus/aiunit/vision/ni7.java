package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExportOliveTask.kt */
/* loaded from: classes11.dex */
public final class ni7 implements moa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pi7 f7611a;
    public final /* synthetic */ Ref.ObjectRef<moa> b;
    public final /* synthetic */ IHdrMetadataPack c;
    public final /* synthetic */ List<o7h> d;

    public ni7(pi7 pi7, Ref.ObjectRef objectRef, IHdrMetadataPack iHdrMetadataPack, ArrayList arrayList) {
        this.f7611a = pi7;
        this.b = objectRef;
        this.c = iHdrMetadataPack;
        this.d = arrayList;
    }

    @Override // com.oplus.aiunit.vision.moa
    public final void b(boolean z) {
        pi7 pi7 = this.f7611a;
        pi7.e.S(this.b.element);
        IHdrMetadataPack iHdrMetadataPack = this.c;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new mi7(pi7, z, this.d, iHdrMetadataPack, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.moa
    public final void c() {
        pi7 pi7 = this.f7611a;
        pi7.e.S(this.b.element);
        kg8.b("ExportOliveTask", 3, "processSaveLivePhoto onVideoSaveFail");
        pi7.i.b(new eme<>(2, v3j.a(2), null));
    }

    @Override // com.oplus.aiunit.vision.moa
    public final void d(float f) {
        this.f7611a.i.a(f);
    }

    @Override // com.oplus.aiunit.vision.moa
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.moa
    public final void a(int i) {
    }
}
