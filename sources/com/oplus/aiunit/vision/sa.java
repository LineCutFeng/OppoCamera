package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class sa implements p3d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xa f9816a;

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDownloadCancel";
        }
    }

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<sl6, Unit> {
        final /* synthetic */ long $bytesRead;
        final /* synthetic */ long $contentLength;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, long j2) {
            super(1);
            this.$bytesRead = j;
            this.$contentLength = j2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sl6 sl6) {
            invoke(sl6);
            return Unit.INSTANCE;
        }

        public final void invoke(sl6 sl6) {
            Intrinsics.checkNotNullParameter(sl6, "it");
            sl6.setStatus(ItemStatus.LOADING);
            sl6.setLoadProgress(((float) this.$bytesRead) / ((float) this.$contentLength));
            sl6.setOldLoadProgress(((float) this.$bytesRead) / ((float) this.$contentLength));
        }
    }

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onInstallSuccess";
        }
    }

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<sl6, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sl6 sl6) {
            invoke(sl6);
            return Unit.INSTANCE;
        }

        public final void invoke(sl6 sl6) {
            Intrinsics.checkNotNullParameter(sl6, "it");
            sl6.setStatus(ItemStatus.DEFAULT);
        }
    }

    public sa(xa xaVar) {
        this.f9816a = xaVar;
    }

    @Override // com.oplus.aiunit.vision.v2d
    public final void a() {
        xa xaVar = this.f9816a;
        kg8.i(xaVar.c, c.INSTANCE, 2);
        xaVar.e(d.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.v2d
    public final void b() {
        xa xaVar = this.f9816a;
        kg8.i(xaVar.c, wa.INSTANCE, 2);
        xa.f(xaVar);
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void c() {
        xa xaVar = this.f9816a;
        kg8.i(xaVar.c, ta.INSTANCE, 2);
        xa.f(xaVar);
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void d(long j, long j2) {
        this.f9816a.e(new b(j, j2));
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void e() {
        xa xaVar = this.f9816a;
        kg8.i(xaVar.c, ua.INSTANCE, 2);
        xaVar.e(va.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void f() {
        xa xaVar = this.f9816a;
        kg8.i(xaVar.c, a.INSTANCE, 2);
        xa.f(xaVar);
    }
}
