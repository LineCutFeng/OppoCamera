package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeCoreViewManager.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeCoreViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager$startRecognizedAnimation$2$1\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,643:1\n344#2,3:644\n*S KotlinDebug\n*F\n+ 1 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager$startRecognizedAnimation$2$1\n*L\n264#1:644,3\n*E\n"})
/* loaded from: classes10.dex */
public final class d1 extends Lambda implements Function1<COERuntimeShaderView, Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Ref.IntRef $count;
    final /* synthetic */ RectF $faceRect;
    final /* synthetic */ List<RectF> $faceRectList;
    final /* synthetic */ v0 this$0;

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ Ref.IntRef $count;
        final /* synthetic */ List<RectF> $faceRectList;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends android.graphics.RectF> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, List<? extends RectF> list, Function0<Unit> function0) {
            super(0);
            this.$count = intRef;
            this.$faceRectList = list;
            this.$callback = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Ref.IntRef intRef = this.$count;
            int i = intRef.element + 1;
            intRef.element = i;
            if (i == this.$faceRectList.size()) {
                this.$callback.invoke();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.RectF> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d1(v0 v0Var, RectF rectF, Ref.IntRef intRef, List<? extends RectF> list, Function0<Unit> function0) {
        super(1);
        this.this$0 = v0Var;
        this.$faceRect = rectF;
        this.$count = intRef;
        this.$faceRectList = list;
        this.$callback = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COERuntimeShaderView cOERuntimeShaderView) {
        invoke(cOERuntimeShaderView);
        return Unit.INSTANCE;
    }

    public final void invoke(COERuntimeShaderView cOERuntimeShaderView) {
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        LinkedHashMap linkedHashMap = this.this$0.c;
        RectF rectF = this.$faceRect;
        Rect rect = new Rect();
        rectF.roundOut(rect);
        linkedHashMap.put(rect, cOERuntimeShaderView);
        Ref.IntRef intRef = this.$count;
        List<RectF> list = this.$faceRectList;
        Function0<Unit> function0 = this.$callback;
        e.a.a(cOERuntimeShaderView, "default", true, null, 4);
        e.a.a(cOERuntimeShaderView, "focus-in", false, new a(intRef, list, function0), 2);
        cOERuntimeShaderView.d();
    }
}
