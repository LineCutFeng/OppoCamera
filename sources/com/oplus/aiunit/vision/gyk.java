package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.vision.e3a;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SlowMotionPipelineImpl.kt */
@SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,371:1\n1#2:372\n29#3:373\n29#3:375\n81#4:374\n81#4:376\n*S KotlinDebug\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl\n*L\n278#1:373\n293#1:375\n278#1:374\n293#1:376\n*E\n"})
/* loaded from: classes10.dex */
public final class gyk implements CoroutineScope {
    public static final long g;
    public static final long h;
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public final cdn f4854a;
    public final Application b;
    public final xpa c;
    public final qlc d;
    public final ryk e;
    public Job f;

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e3a {
        @Override // com.oplus.aiunit.vision.e3a
        public final Set<AvEffect> a() {
            return SetsKt.emptySet();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final String b(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z) {
            return e3a.a.a(str, str2, inputSourceType, str3, str4, z);
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> c() {
            return MapsKt.emptyMap();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> d() {
            return MapsKt.mapOf(TuplesKt.to(AvEffect.e0.f14101a, e3a.a.b(this, BuildConfig.FLAVOR, "slowmotion_plugin", InputSourceType.CPU, null, "com.oplus.gallery.plugins.slowmotion.provider.SlowMotionPluginMetaProvider", false, 80)));
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$state = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start: " + this.$state;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        g = DurationKt.toDuration(130L, durationUnit);
        h = DurationKt.toDuration(10L, durationUnit);
    }

    public gyk(cdn cdn) {
        qlc qlc;
        Intrinsics.checkNotNullParameter(cdn, "videoEditVM");
        this.f4854a = cdn;
        EditingVM editingVM = cdn.f9810a;
        this.b = editingVM.getApplication();
        xpa xpa = editingVM.x;
        this.c = xpa;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        this.d = qlc;
        this.e = new ryk(0);
    }

    public final void a(boolean z) {
        kg8.c("SlowMotionPipelineImpl", 3, new b(z));
        if (!z) {
            kg8.c("SlowMotionPipelineImpl", 3, iyk.INSTANCE);
            Job job = this.f;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            k8i<ryk> k8i = this.f4854a.v;
            if (k8i != null) {
                k8i.a(null);
            }
            this.f = null;
        } else if (this.f == null) {
            synchronized (this.e) {
                ryk ryk = this.e;
                ryk.f9697a = 0;
                ryk.b = null;
                ryk.c = 0;
                ryk.d = 0.0f;
                ryk.f = null;
                ryk.g = null;
                Unit unit = Unit.INSTANCE;
            }
            this.f = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new kyk(this, null), 2, null);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f4854a.getCoroutineContext();
    }
}
