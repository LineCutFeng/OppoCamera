package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import com.oplus.gallery.videoeditorpage.widget.SquareProgressBar;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSaveUIController.kt */
/* loaded from: classes11.dex */
public final class wq6 implements ii7<f4j> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorSaveUIController f11811a;

    /* compiled from: EditorSaveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ eme<f4j> $outputData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(eme<f4j> eme) {
            super(0);
            this.$outputData = eme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onExportComplete] outputData: " + this.$outputData;
        }
    }

    /* compiled from: EditorSaveUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController$exportListener$1$onExportComplete$2", f = "EditorSaveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ eme<f4j> $outputData;
        int label;
        final /* synthetic */ EditorSaveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(eme<f4j> eme, EditorSaveUIController editorSaveUIController, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$outputData = eme;
            this.this$0 = editorSaveUIController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$outputData, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Size size;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                eme<f4j> eme = this.$outputData;
                pq6 pq6 = null;
                EditorActivity editorActivity = null;
                if (eme.f3756a == 0) {
                    EditorSaveUIController editorSaveUIController = this.this$0;
                    Context context = editorSaveUIController.c;
                    if (context instanceof EditorActivity) {
                        editorActivity = (EditorActivity) context;
                    }
                    if (editorActivity != null) {
                        Bitmap bitmap = editorSaveUIController.s.n;
                        if (bitmap != null) {
                            size = new Size(bitmap.getWidth(), bitmap.getHeight());
                        } else {
                            size = new Size(0, 0);
                        }
                        editorActivity.n0(eme.c, size);
                    } else {
                        editorSaveUIController.e.N();
                    }
                } else {
                    EditorSaveUIController editorSaveUIController2 = this.this$0;
                    editorSaveUIController2.getClass();
                    if (eme.f3756a == 5) {
                        kg8.H("EditorSaveUIController", 3, xq6.INSTANCE);
                    } else {
                        kim.c(R$string.common_saving_failure);
                        ee6 ee6 = editorSaveUIController2.e;
                        if (ee6 instanceof pq6) {
                            pq6 = (pq6) ee6;
                        }
                        if (pq6 != null) {
                            pq6.y0();
                        }
                        ee6.N();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public wq6(EditorSaveUIController editorSaveUIController) {
        this.f11811a = editorSaveUIController;
    }

    @Override // com.oplus.aiunit.vision.ii7
    public final void a(float f) {
        EditorSaveUIController editorSaveUIController = this.f11811a;
        ((SquareProgressBar) editorSaveUIController.u.getValue()).setProgress(f);
        StringBuilder sb = new StringBuilder();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sb.append(format);
        sb.append('%');
        ((SquareProgressBar) editorSaveUIController.u.getValue()).setProgressValueText(sb.toString());
    }

    @Override // com.oplus.aiunit.vision.ii7
    public final void b(eme<f4j> eme) {
        Intrinsics.checkNotNullParameter(eme, "outputData");
        kg8.c("EditorSaveUIController", 3, new a(eme));
        EditorSaveUIController editorSaveUIController = this.f11811a;
        LifecycleRegistry lifecycleRegistry = editorSaveUIController.b;
        Intrinsics.checkNotNullExpressionValue(lifecycleRegistry, "<get-lifecycle>(...)");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleRegistry), Dispatchers.getMain(), null, new b(eme, editorSaveUIController, null), 2, null);
    }
}
