package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hm4;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyModelMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class xz1 extends bxc {
    public boolean c;
    public final a d = new a(this);
    public final String e = "BeautyModelMenuItemViewUpdater";

    /* compiled from: BeautyModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a implements hm4.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xz1 f12331a;

        /* compiled from: BeautyModelMenuItemViewUpdater.kt */
        /* renamed from: com.oplus.aiunit.vision.xz1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0569a extends Lambda implements Function1<sl6, Unit> {
            public static final C0569a INSTANCE = new C0569a();

            public C0569a() {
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
                sl6.setStatus(ItemStatus.INSTALLING);
            }
        }

        /* compiled from: BeautyModelMenuItemViewUpdater.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<sl6, Unit> {
            final /* synthetic */ int $progress;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i) {
                super(1);
                this.$progress = i;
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
                float f = (float) 100;
                sl6.setLoadProgress(((float) this.$progress) / f);
                sl6.setOldLoadProgress(((float) this.$progress) / f);
            }
        }

        /* compiled from: BeautyModelMenuItemViewUpdater.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<sl6, Unit> {
            public static final c INSTANCE = new c();

            public c() {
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

        public a(xz1 xz1) {
            this.f12331a = xz1;
        }

        @Override // com.oplus.aiunit.vision.hm4.a
        public final void a() {
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onFileDownloadSuccess");
            if (!xz1.c) {
                xz1.e(C0569a.INSTANCE);
            }
        }

        @Override // com.oplus.aiunit.vision.hm4.a
        public final void b(c5i c5i) {
            Intrinsics.checkNotNullParameter(c5i, "result");
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onFileDownloadFailure");
            xz1.f();
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void c(c5i c5i) {
            Intrinsics.checkNotNullParameter(c5i, "result");
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onFailure");
            xz1.f();
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onCancel() {
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onCancel");
            xz1.c = true;
            xz1.f();
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onProgress(int i) {
            xz1 xz1 = this.f12331a;
            if (!xz1.c) {
                xz1.e(new b(i));
            }
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onStart() {
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onStart");
            xz1.c = false;
        }

        @Override // com.oplus.aiunit.vision.rn.a
        public final void onSuccess() {
            xz1 xz1 = this.f12331a;
            kg8.b(xz1.e, 3, "onSuccess");
            if (!xz1.c) {
                xz1.e(c.INSTANCE);
            }
        }
    }

    /* compiled from: BeautyModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<sl6, Unit> {
        public static final b INSTANCE = new b();

        public b() {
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
            sl6.setStatus(ItemStatus.READY_LOAD);
            sl6.setNonDefaultStatusIconResId(R$drawable.ic_editor_download);
        }
    }

    /* compiled from: BeautyModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<sl6, Unit> {
        public static final c INSTANCE = new c();

        public c() {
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

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xz1(EditorMenuAdapter<sl6> editorMenuAdapter, int i) {
        super(editorMenuAdapter, i);
        Intrinsics.checkNotNullParameter(editorMenuAdapter, "adapter");
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final String b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void c() {
        kg8.b(this.e, 3, "release  unregisterListener");
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void d() {
        f();
    }

    public final void f() {
        boolean z;
        if (bq4.f("beauty_component_version", -1) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            e(b.INSTANCE);
        } else {
            e(c.INSTANCE);
        }
    }
}
