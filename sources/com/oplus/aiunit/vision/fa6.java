package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.opengl.EGLContext;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.EffectRequestType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.EditingVM$createSession$1", f = "EditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fa6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditingVM this$0;

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ EditingVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditingVM editingVM) {
            super(1);
            this.this$0 = editingVM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "state");
            k8i<mp6> k8i = this.this$0.f;
            if (k8i != null) {
                k8i.a(mp6);
            }
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start time is " + System.currentTimeMillis();
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$currentTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$currentTime, new StringBuilder("getSupportedVideoEffects time is "));
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$currentTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$currentTime, new StringBuilder("viewModelBus time is "));
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$currentTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$currentTime, new StringBuilder("end time is "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fa6(EditingVM editingVM, Continuation<? super fa6> continuation) {
        super(2, continuation);
        this.this$0 = editingVM;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(EditingVM editingVM, d4a d4a, yde yde, int i, EffectRequestType effectRequestType) {
        k8i<dy6> k8i = editingVM.i;
        if (k8i != null) {
            k8i.a(new dy6(d4a, yde, i, effectRequestType));
        }
        k8i<d4a> k8i2 = editingVM.g;
        if (k8i2 != null) {
            k8i2.a(d4a);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fa6(this.this$0, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        eh1 n0;
        List<com.oplus.gallery.framework.abilities.editing.effect.a> a2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        z8a z8a;
        b65 b65;
        int i;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EditingVM editingVM = this.this$0;
            a0k a0k = editingVM.b;
            PipelineEditMode pipelineEditMode = (PipelineEditMode) editingVM.t.getValue();
            a aVar = new a(this.this$0);
            ook ook = new ook(this.this$0);
            a0k.getClass();
            Intrinsics.checkNotNullParameter(pipelineEditMode, "pipelineEditMode");
            Intrinsics.checkNotNullParameter(aVar, "sessionEditingState");
            Intrinsics.checkNotNullParameter(ook, "effectRequestCallback");
            EGLContext a3 = a0k.f.a();
            c9a c9a = a0k.b;
            th = null;
            if (c9a == null) {
                Context applicationContext = a0k.f1742a.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication2 = null;
                }
                if (galleryApplication2 != null) {
                    autoCloseable2 = galleryApplication2.a(z8a.class);
                } else {
                    autoCloseable2 = null;
                }
                z8a = (z8a) autoCloseable2;
                if (z8a != null) {
                    try {
                        r96 P4 = z8a.P4(a3, new u86(), aVar, new h0k(pipelineEditMode));
                        AutoCloseableKt.closeFinally(z8a, null);
                        c9a = P4;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                        }
                    }
                } else {
                    c9a = null;
                }
            }
            a0k.b = c9a;
            a0k.e = ook;
            xpa xpa = this.this$0.x;
            if (!(xpa == null || (b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource")) == null)) {
                a0k a0k2 = this.this$0.b;
                a0k2.getClass();
                Intrinsics.checkNotNullParameter(b65, "dataSource");
                c9a c9a2 = a0k2.b;
                if (c9a2 != null) {
                    di1 n = c9a2.a().n("EditingTrack", IAvTrack.AvTrackType.VIDEO);
                    a0k2.getClass();
                    bh1 a4 = c9a2.a();
                    IAvAsset.AvAssetType avAssetType = IAvAsset.AvAssetType.VIDEO;
                    sg1 k = a4.k(b65.f2226a, b65.b, avAssetType);
                    z3a b2 = k.b();
                    MetadataType metadataType = MetadataType.EXIF;
                    int i2 = b65.e % 360;
                    if (i2 < 0) {
                        i2 += 360;
                    }
                    if (i2 < 90) {
                        i = 1;
                    } else if (i2 < 180) {
                        i = 6;
                    } else if (i2 < 270) {
                        i = 3;
                    } else {
                        i = 8;
                    }
                    b2.e(metadataType, ExifInterface.TAG_ORIENTATION, String.valueOf(i));
                    k.b().e(MetadataType.DATABASE, "preview_photo_max_length", Integer.valueOf(wp4.b.d));
                    a0k2.c = k;
                    Uri uri = b65.f;
                    if (uri != null) {
                        sg1 k2 = c9a2.a().k(uri, null, avAssetType);
                        Intrinsics.checkNotNullParameter(k2, "otherAsset");
                        IAvAsset iAvAsset = a0k2.c;
                        if (iAvAsset != null) {
                            iAvAsset.a(k2);
                        }
                    }
                    a0k2.d = c9a2.a().c(n, k, fhm.d, "");
                }
            }
            EditingVM editingVM2 = this.this$0;
            editingVM2.getClass();
            kg8.c("EditingVM", 3, la6.INSTANCE);
            xpa xpa2 = editingVM2.x;
            boolean z = false;
            if (xpa2 != null) {
                han.e(xpa2, "DetectingVM/DetectAll", new Object[0]);
                k8i<Boolean> k8i = editingVM2.h;
                if (k8i != null) {
                    k8i.a(Boolean.TRUE);
                }
            }
            qi8.d("EditingVM.createSession");
            long currentTimeMillis = System.currentTimeMillis();
            kg8.c("EditingVM", 3, b.INSTANCE);
            EditingVM editingVM3 = this.this$0;
            a0k a0k3 = editingVM3.b;
            kg8.c("EditingVM", 3, ma6.INSTANCE);
            if (!((Boolean) editingVM3.s.getValue()).booleanValue()) {
                kg8.c("EditingVM", 3, na6.INSTANCE);
            } else {
                String i3 = bq4.i("last_language", null);
                String languageTag = xxb.a(editingVM3.getApplication()).toLanguageTag();
                z = !Intrinsics.areEqual(i3, languageTag);
                kg8.c("EditingVM", 3, new oa6(z));
                if (z) {
                    Context applicationContext2 = editingVM3.getApplication().getApplicationContext();
                    if (applicationContext2 instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext2;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    z8a = (yla) autoCloseable;
                    if (z8a != null) {
                        try {
                            Intrinsics.checkNotNull(languageTag);
                            z8a.X1(languageTag);
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                                AutoCloseableKt.closeFinally(z8a, th);
                            }
                        }
                    }
                }
                kg8.c("EditingVM", 3, pa6.INSTANCE);
            }
            c9a c9a3 = a0k3.b;
            if (!(c9a3 == null || (n0 = c9a3.n0()) == null || (a2 = n0.a(z, true)) == null)) {
                a0k3.h = a2;
                th = a2;
            }
            if (th != null) {
                EditingVM editingVM4 = this.this$0;
                kg8.c("EditingVM", 3, new c(currentTimeMillis));
                xpa xpa3 = editingVM4.x;
                if (xpa3 != null) {
                    han.e(xpa3, "MenuVM/AvEffectInfoList", th);
                }
                kg8.c("EditingVM", 3, new d(currentTimeMillis));
            }
            kg8.c("EditingVM", 3, new e(currentTimeMillis));
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fa6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
