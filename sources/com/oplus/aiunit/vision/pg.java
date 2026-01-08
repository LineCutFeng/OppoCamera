package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AISceneryVM.kt */
@SourceDebugExtension({"SMAP\nAISceneryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AISceneryVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aiscenery/AISceneryVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
/* loaded from: classes10.dex */
public final class pg extends s96 {
    public k8i<Bitmap> f;
    public volatile boolean g;
    public final a h = new a();
    public k8i<Integer> i;

    /* compiled from: AISceneryVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            ie72.a(false, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AISceneryVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pg(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        this.g = false;
        kg8.c("AISceneryVM", 3, b.INSTANCE);
        kg8.c("AISceneryVM", 3, ug.INSTANCE);
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = xpa.j(null, "InputArgumentsVM/OriginThumbnail");
            xpa.o("OperatingAction/Cancel", this.h);
            this.i = han.g(xpa, "AISceneryVM/Status", "AIScenerySection");
        }
        tg tgVar = new tg(this, new wg(this));
        long currentTimeMillis = System.currentTimeMillis();
        xpa xpa2 = this.c;
        if (xpa2 != null) {
            han.j(xpa2, "PreviewVM/PreviewLoaded", new qg(currentTimeMillis, this, tgVar));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        kg8.c("AISceneryVM", 3, vg.INSTANCE);
        xpa xpa = this.c;
        if (xpa != null) {
            han.p(xpa, "InputArgumentsVM/OriginThumbnail", this.f);
            xpa.b("OperatingAction/Cancel", this.h);
            han.o(xpa, "AISceneryVM/Status", "AIScenerySection", this.i);
        }
        this.g = true;
    }
}
