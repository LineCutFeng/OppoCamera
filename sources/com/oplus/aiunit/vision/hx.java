package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionEnterOrExitAnimation.kt */
@SourceDebugExtension({"SMAP\nAiCompositionEnterOrExitAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionEnterOrExitAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/animation/AiCompositionEnterOrExitAnimation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,210:1\n288#2,2:211\n288#2,2:213\n13309#3,2:215\n*S KotlinDebug\n*F\n+ 1 AiCompositionEnterOrExitAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/animation/AiCompositionEnterOrExitAnimation\n*L\n65#1:211,2\n74#1:213,2\n178#1:215,2\n*E\n"})
/* loaded from: classes10.dex */
public final class hx {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f5252a;
    public final xpa b;

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "exitAnimation, -->  animation.step1";
        }
    }

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ hx this$0;

        /* compiled from: AiCompositionEnterOrExitAnimation.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "exitAnimation, -->  animation.step2";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hx hxVar) {
            super(0);
            this.this$0 = hxVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            xpa xpa = this.this$0.b;
            if (xpa != null) {
                han.e(xpa, "Preview/AnimationCommand", c.f.f14989a);
            }
            if (xpa != null) {
                han.e(xpa, "Preview/AnimationCommand", c.e.f14988a);
            }
            kg8.c("AiCompositionEnterOrExitAnimation", 3, a.INSTANCE);
        }
    }

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onTextureUpdated;

        /* compiled from: AiCompositionEnterOrExitAnimation.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "exitAnimation, -->  animation.step3";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0) {
            super(0);
            this.$onTextureUpdated = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AiCompositionEnterOrExitAnimation", 3, a.INSTANCE);
            this.$onTextureUpdated.invoke();
        }
    }

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<czl, Boolean> {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ int $code;
        final /* synthetic */ hx this$0;

        /* compiled from: AiCompositionEnterOrExitAnimation.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Integer $responseCode;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Integer num) {
                super(0);
                this.$responseCode = num;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "runOnNextTextureUpdated. Handle texture updated event,code:" + this.$responseCode;
            }
        }

        /* compiled from: AiCompositionEnterOrExitAnimation.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $code;
            final /* synthetic */ Integer $responseCode;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, Integer num) {
                super(0);
                this.$code = i;
                this.$responseCode = num;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "runOnNextTextureUpdated. Ignore this response, requestCode:" + this.$code + ", responseCode:" + this.$responseCode;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(hx hxVar, int i, Function0<Unit> function0) {
            super(1);
            this.this$0 = hxVar;
            this.$code = i;
            this.$block = function0;
        }

        public final Boolean invoke(czl czl) {
            boolean z;
            Intrinsics.checkNotNullParameter(czl, "it");
            mp6 mp6 = (mp6) han.b(this.this$0.b, "Pipeline/EditorResultState");
            Integer valueOf = mp6 != null ? Integer.valueOf(mp6.f7270a) : null;
            int i = this.$code;
            if (valueOf != null && i == valueOf.intValue()) {
                kg8.c("AiCompositionEnterOrExitAnimation", 5, new a(valueOf));
                this.$block.invoke();
                z = true;
            } else {
                kg8.c("AiCompositionEnterOrExitAnimation", 5, new b(this.$code, valueOf));
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AiCompositionEnterOrExitAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runOnNextTextureUpdated. Error, can't get current requestCode";
        }
    }

    public hx(EditingVM editingVM) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.f5252a = editingVM;
        this.b = editingVM.x;
    }

    public final void a(Function0<Unit> function0) {
        int i;
        Integer num;
        Intrinsics.checkNotNullParameter(function0, "onTextureUpdated");
        kg8.c("AiCompositionEnterOrExitAnimation", 3, a.INSTANCE);
        int z = this.f5252a.b.z();
        b(Integer.valueOf(z), new b(this));
        xpa xpa = this.b;
        if (xpa != null) {
            Integer valueOf = Integer.valueOf(z);
            c cVar = new c(function0);
            Intrinsics.checkNotNullParameter(xpa, "<this>");
            Intrinsics.checkNotNullParameter(cVar, "block");
            if (valueOf != null) {
                i = valueOf.intValue();
            } else {
                dy6 dy6 = (dy6) han.b(xpa, "Pipeline/EffectRequest");
                if (dy6 != null) {
                    num = Integer.valueOf(dy6.c);
                } else {
                    num = null;
                }
                if (num != null) {
                    i = num.intValue();
                } else {
                    kg8.s("AiCompositionHelper", 5, null, lx.INSTANCE, 4);
                    cVar.invoke();
                    return;
                }
            }
            han.m(xpa, "PreviewVM/PreviewRenderState", false, new kx(i, cVar));
        }
    }

    public final void b(Integer num, Function0<Unit> function0) {
        Integer num2;
        dy6 dy6;
        xpa xpa = this.b;
        if (num == null) {
            if (xpa == null || (dy6 = (dy6) han.b(xpa, "Pipeline/EffectRequest")) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(dy6.c);
            }
            if (num2 != null) {
                num = num2;
            } else {
                kg8.s("AiCompositionEnterOrExitAnimation", 3, null, e.INSTANCE, 4);
                function0.invoke();
                return;
            }
        }
        int intValue = num.intValue();
        if (xpa != null) {
            han.m(xpa, "PreviewVM/TextureDiff", false, new d(this, intValue, function0));
        }
    }
}
