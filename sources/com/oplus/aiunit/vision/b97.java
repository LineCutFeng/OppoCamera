package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController;
import com.support.appcompat.R$style;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EnhanceBusiness.kt */
@SourceDebugExtension({"SMAP\nEnhanceBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnhanceBusiness.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/business/EnhanceBusiness\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,187:1\n29#2:188\n81#3:189\n*S KotlinDebug\n*F\n+ 1 EnhanceBusiness.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/business/EnhanceBusiness\n*L\n179#1:188\n179#1:189\n*E\n"})
/* loaded from: classes10.dex */
public abstract class b97 {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f2268a;
    public final ICapsuleViewController b;
    public boolean c;
    public final vpa d;
    public bwa e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    /* compiled from: EnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isExitCurrentPage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isExitCurrentPage = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cancel  isExitCurrentPage:" + this.$isExitCurrentPage;
        }
    }

    /* compiled from: EnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "execute.";
        }
    }

    /* compiled from: EnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ b97 this$0;

        /* compiled from: EnhanceBusiness.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "execute, supportCheck failed!";
            }
        }

        /* compiled from: EnhanceBusiness.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ b97 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(b97 b97) {
                super(0);
                this.this$0 = b97;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                b97 b97 = this.this$0;
                b97.getClass();
                kg8.i("EnhanceBusiness", c97.INSTANCE, 2);
                han.e(b97.d, "ImageQualityEnhanceVM/EnhanceExecute", Boolean.TRUE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(b97 b97) {
            super(1);
            this.this$0 = b97;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (!z) {
                kg8.u("EnhanceBusiness", null, a.INSTANCE, 2);
                return;
            }
            b97 b97 = this.this$0;
            b bVar = new b(b97);
            if (b97.f2268a.Y().getContext() != null) {
                boolean d = bq4.d("first_using_image_quality_enhance", true, true);
                kg8.c("EnhanceBusiness", 3, new d97(d));
                if (d) {
                    b97.c = true;
                    b97.c(bVar);
                    return;
                }
                bVar.invoke();
            }
        }
    }

    /* compiled from: EnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showGuideDialog] onDismiss";
        }
    }

    /* compiled from: EnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showGuideDialog] onDismiss, Error";
        }
    }

    public b97(ala ala, c03 c03) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(c03, "capsuleViewCtl");
        this.f2268a = ala;
        this.b = c03;
        this.d = ala.K();
    }

    public final void a(boolean z) {
        kg8.i("EnhanceBusiness", new a(z), 2);
        han.e(this.d, "ImageQualityEnhanceVM/EnhanceInterrupt", Boolean.valueOf(z));
    }

    public final void b() {
        kg8.i("EnhanceBusiness", b.INSTANCE, 2);
        c cVar = new c(this);
        Context context = this.f2268a.Y().getContext();
        if (context != null) {
            bwa bwa = new bwa(null);
            this.e = bwa;
            bwa.a(context, cVar, new e97(this));
        }
    }

    public final void c(Function0<Unit> function0) {
        Context requireContext = this.f2268a.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder = new ImageQualityEnhanceIntroductionDialogBuilder(requireContext, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
        imageQualityEnhanceIntroductionDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener(function0) { // from class: com.oplus.aiunit.vision.a97
            public final /* synthetic */ Function0 b;

            {
                this.b = r2;
            }

            /* JADX INFO: finally extract failed */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x004b  */
            /* JADX WARNING: Removed duplicated region for block: B:25:0x0058  */
            /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
            @Override // android.content.DialogInterface.OnDismissListener
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onDismiss(android.content.DialogInterface r6) {
                /*
                    r5 = this;
                    com.oplus.aiunit.vision.b97 r6 = com.oplus.aiunit.vision.b97.this
                    java.lang.String r0 = "this$0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.oplus.aiunit.vision.b97$d r0 = com.oplus.aiunit.vision.b97.d.INSTANCE
                    java.lang.String r1 = "EnhanceBusiness"
                    r2 = 3
                    com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                    com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r0 = r6.f2268a
                    com.oplus.gallery.photoeditor.EditingFragment r0 = r0.Y()
                    android.content.Context r0 = r0.getContext()
                    r3 = 0
                    if (r0 == 0) goto L_0x0048
                    android.content.Context r0 = r0.getApplicationContext()
                    boolean r4 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
                    if (r4 == 0) goto L_0x0027
                    com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
                    goto L_0x0028
                L_0x0027:
                    r0 = r3
                L_0x0028:
                    if (r0 == 0) goto L_0x0031
                    java.lang.Class<com.oplus.aiunit.vision.yla> r4 = com.oplus.aiunit.vision.yla.class
                    java.lang.AutoCloseable r0 = r0.a(r4)
                    goto L_0x0032
                L_0x0031:
                    r0 = r3
                L_0x0032:
                    com.oplus.aiunit.vision.yla r0 = (com.oplus.aiunit.vision.yla) r0
                    if (r0 == 0) goto L_0x0048
                    r0.m3()     // Catch: all -> 0x0041
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0041
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    goto L_0x0049
                L_0x0041:
                    r5 = move-exception
                    throw r5     // Catch: all -> 0x0043
                L_0x0043:
                    r6 = move-exception
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r5)
                    throw r6
                L_0x0048:
                    r0 = r3
                L_0x0049:
                    if (r0 != 0) goto L_0x0051
                    com.oplus.aiunit.vision.b97$e r0 = com.oplus.aiunit.vision.b97.e.INSTANCE
                    r4 = 4
                    com.oplus.aiunit.vision.kg8.s(r1, r2, r3, r0, r4)
                L_0x0051:
                    r0 = 0
                    r6.c = r0
                    kotlin.jvm.functions.Function0 r5 = r5.b
                    if (r5 == 0) goto L_0x005b
                    r5.invoke()
                L_0x005b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a97.onDismiss(android.content.DialogInterface):void");
            }
        });
        imageQualityEnhanceIntroductionDialogBuilder.show();
    }
}
