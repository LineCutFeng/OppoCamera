package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.okhttp.trace.SampleRatioEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TraceSettingStore.kt */
/* loaded from: classes6.dex */
public final class wkm implements o3k {

    /* renamed from: a  reason: collision with root package name */
    public volatile int f11734a;
    public volatile List<String> b = new ArrayList();
    public volatile boolean c;
    public final j0c d;

    /* compiled from: TraceSettingStore.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<SampleRatioEntity, Unit> {
        final /* synthetic */ wkm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wkm wkm) {
            super(1);
            this.this$0 = wkm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SampleRatioEntity sampleRatioEntity) {
            invoke(sampleRatioEntity);
            return Unit.INSTANCE;
        }

        public final void invoke(SampleRatioEntity sampleRatioEntity) {
            Intrinsics.checkNotNullParameter(sampleRatioEntity, "cloud");
            this.this$0.f11734a = sampleRatioEntity.getSampleRatio();
            this.this$0.b = CollectionsKt.toMutableList((Collection) CollectionsKt.listOf(sampleRatioEntity.getUploadUrl()));
            j0c j0c = this.this$0.d;
            if (j0c != null) {
                j0c.f("TraceSetting", "update sample setting ratio " + this.this$0.f11734a + ", upload address is " + this.this$0.b, null, new Object[0]);
            }
        }
    }

    public wkm(j0c j0c) {
        this.d = j0c;
    }

    @Override // com.oplus.aiunit.vision.o3k
    public final int a() {
        return this.f11734a;
    }

    @Override // com.oplus.aiunit.vision.o3k
    public final List<String> b() {
        return this.b;
    }

    public final void c(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudControl");
        if (!this.c) {
            synchronized (this) {
                if (!this.c) {
                    this.c = true;
                    Unit unit = Unit.INSTANCE;
                    o2k o2k = (o2k) cloudConfigCtrl.create(o2k.class);
                    SampleRatioEntity b = o2k.b();
                    if (!(b == null || b.getSampleRatio() == 0)) {
                        this.f11734a = b.getSampleRatio();
                        this.b = CollectionsKt.toMutableList((Collection) CollectionsKt.listOf(b.getUploadUrl()));
                        j0c j0c = this.d;
                        if (j0c != null) {
                            j0c.f("TraceSetting", "set sample setting ratio " + this.f11734a + ", upload address is " + this.b, null, new Object[0]);
                        }
                    }
                    o2k.a().subscribe(new a(this));
                }
            }
        }
    }
}
