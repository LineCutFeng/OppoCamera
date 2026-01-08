package com.oplus.aiunit.vision;

import android.app.Application;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VideoEngine.kt */
@SourceDebugExtension({"SMAP\nVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEngine.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/VideoEngine\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n45#2,4:291\n45#2,4:295\n45#2,4:302\n1#3:299\n1855#4,2:300\n*S KotlinDebug\n*F\n+ 1 VideoEngine.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/VideoEngine\n*L\n114#1:291,4\n118#1:295,4\n179#1:302,4\n128#1:300,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ven implements mpa, CoroutineScope {
    public static final Lazy<Boolean> k = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final String f11213a;
    public final /* synthetic */ CoroutineScope b;
    public NvsStreamingContext c;
    public final Lazy d = LazyKt.lazy(xen.INSTANCE);
    public boolean e;
    public ExportImpl f;
    public m16 g;
    public e1b h;
    public cbh i;
    public wam j;

    /* compiled from: VideoEngine.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_uhdr_transform", false, 6));
        }
    }

    public ven(Application application, CoroutineScope coroutineScope, String str) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(str, "videoPath");
        this.f11213a = str;
        this.b = coroutineScope;
        this.c = rpc.f9565a.a(application, "VideoEngine");
    }

    @Override // com.oplus.aiunit.vision.mpa
    public final cbh Q() {
        return this.i;
    }

    public final void a() {
        yfa.c(this.g, this.i, this.f, this.h);
        wam wam = this.j;
        if (wam != null) {
            for (int size = wam.size() - 1; -1 < size; size--) {
                wam.remove(size);
            }
            NvsStreamingContext nvsStreamingContext = this.c;
            if (nvsStreamingContext != null) {
                nvsStreamingContext.removeTimeline(wam.f11623a);
            }
            NvsStreamingContext nvsStreamingContext2 = this.c;
            if (nvsStreamingContext2 != null) {
                nvsStreamingContext2.clearCachedResources(false);
            }
        }
        this.j = null;
        if (this.c != null) {
            this.c = null;
            rpc.f9565a.b("VideoEngine");
        }
    }

    @Override // com.oplus.aiunit.vision.mpa
    public final ExportImpl c() {
        return this.f;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // com.oplus.aiunit.vision.mpa
    public final e1b k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.mpa
    public final m16 s() {
        return this.g;
    }
}
