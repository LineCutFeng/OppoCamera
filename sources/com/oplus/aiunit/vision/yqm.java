package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.userprofile.labels.CommuteWayLabel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformRemember.kt */
@SourceDebugExtension({"SMAP\nTransformRemember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformRemember.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformRemember\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,211:1\n13309#2,2:212\n*S KotlinDebug\n*F\n+ 1 TransformRemember.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformRemember\n*L\n190#1:212,2\n*E\n"})
/* loaded from: classes10.dex */
public final class yqm {

    /* renamed from: a  reason: collision with root package name */
    public final z4a f12676a;
    public final boolean b;

    /* compiled from: TransformRemember.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<czl, Boolean> {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ yqm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yqm yqm, int i, Function0<Unit> function0) {
            super(1);
            this.this$0 = yqm;
            this.$requestCode = i;
            this.$block = function0;
        }

        public final Boolean invoke(czl czl) {
            Intrinsics.checkNotNullParameter(czl, "it");
            mp6 mp6 = (mp6) han.b(this.this$0.f12676a, "Pipeline/EditorResultState");
            boolean z = false;
            int i = mp6 != null ? mp6.f7270a : 0;
            if (this.$requestCode <= i) {
                mq.b("[runOnNextTextureUpdated] handle texture updated event,code:", i, "TransformRemember", 5);
                this.$block.invoke();
                z = true;
            } else {
                kg8.b("TransformRemember", 5, yge.a(new StringBuilder("[runOnNextTextureUpdated] ignore this response, requestCode:"), this.$requestCode, ", responseCode:", i));
            }
            return Boolean.valueOf(z);
        }
    }

    public yqm(xpa xpa) {
        boolean z;
        Intrinsics.checkNotNullParameter(xpa, CommuteWayLabel.BUS_TAG);
        this.f12676a = xpa;
        if (a() != null) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }

    public final tqm a() {
        boolean z;
        z4a z4a = this.f12676a;
        mse mse = (mse) han.b(z4a, "InputArgumentsVM/ParametricDataSource");
        if (mse != null) {
            z = mse.d;
        } else {
            z = false;
        }
        if (z) {
            return (tqm) han.d(z4a, "OperatingVM/FindRecordUntilNonParametric", "TransformEffect");
        }
        kg8.b("TransformRemember", 3, "[getTargetTransformRecord] don't support parametric, do return null");
        return null;
    }

    public final void b(Function0<Unit> function0) {
        z4a z4a = this.f12676a;
        dy6 dy6 = (dy6) han.b(z4a, "Pipeline/EffectRequest");
        if (dy6 != null) {
            han.m(z4a, "PreviewVM/TextureDiff", false, new a(this, dy6.c, function0));
            return;
        }
        kg8.o("TransformRemember", "[runOnNextTextureUpdated] error, can't get current requestCode", null);
        function0.invoke();
    }
}
