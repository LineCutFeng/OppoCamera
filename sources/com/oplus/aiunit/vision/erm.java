package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.operating.SubPageState;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class erm implements g03 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransformSection f3822a;

    /* compiled from: TransformSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ TransformSection this$0;

        /* compiled from: TransformSection.kt */
        /* renamed from: com.oplus.aiunit.vision.erm$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0170a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $support;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0170a(boolean z) {
                super(0);
                this.$support = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onStartBtnClicked, imageQualityEnhanceEntryCheck = " + this.$support;
            }
        }

        /* compiled from: TransformSection.kt */
        /* loaded from: classes10.dex */
        public static final class b implements dee {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TransformSection f3823a;

            /* compiled from: TransformSection.kt */
            /* renamed from: com.oplus.aiunit.vision.erm$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0171a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $isConsumed;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0171a(boolean z) {
                    super(0);
                    this.$isConsumed = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onStartBtnClicked. ENTER isConsumed: " + this.$isConsumed;
                }
            }

            public b(TransformSection transformSection) {
                this.f3823a = transformSection;
            }

            @Override // com.oplus.aiunit.vision.dee
            public final void onResult(boolean z) {
                kg8.c("TransformSection", 3, new C0171a(z));
                doj doj = TransformSection.g0;
                han.e(this.f3823a.j, "MenuVM/SelectMenu", Integer.valueOf(R$id.strategy_image_quality_enhance_transform_entry));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransformSection transformSection) {
            super(1);
            this.this$0 = transformSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            TransformSection transformSection;
            gmd<Unit> gmd;
            kg8.c("TransformSection", 3, new C0170a(z));
            if (z && (gmd = (transformSection = this.this$0).U) != null) {
                gmd.a(SubPageState.ENTER, new b(transformSection));
            }
        }
    }

    public erm(TransformSection transformSection) {
        this.f3822a = transformSection;
    }

    @Override // com.oplus.aiunit.vision.g03
    public final void b() {
        doj doj = TransformSection.g0;
        TransformSection transformSection = this.f3822a;
        transformSection.z0();
        View view = transformSection.v;
        if (view != null) {
            view.setClickable(false);
        }
        a aVar = new a(transformSection);
        Context context = transformSection.c.Y().getContext();
        Unit unit = null;
        if (context != null) {
            bwa bwa = transformSection.Y;
            if (bwa != null) {
                bwa.a(context, aVar, new frm(transformSection));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                aVar.invoke((a) Boolean.TRUE);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            aVar.invoke((a) Boolean.TRUE);
        }
    }

    @Override // com.oplus.aiunit.vision.g03
    public final void a() {
    }
}
