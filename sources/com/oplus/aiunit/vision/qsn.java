package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: WatermarkInfoEditorUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkInfoEditorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$getDisplayRectF$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1#2:473\n*E\n"})
/* loaded from: classes10.dex */
public final class qsn implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation<Pair<? extends RectF, ? extends RectF>> f9152a;
    public final /* synthetic */ Ref.ObjectRef<d4a.a> b;
    public final /* synthetic */ long c;
    public final /* synthetic */ d4a d;

    public qsn(CancellableContinuationImpl cancellableContinuationImpl, Ref.ObjectRef objectRef, long j, d4a d4a) {
        this.f9152a = cancellableContinuationImpl;
        this.b = objectRef;
        this.c = j;
        this.d = d4a;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        Pair pair;
        Intrinsics.checkNotNullParameter(str, "key");
        long j = this.c;
        CancellableContinuation<Pair<? extends RectF, ? extends RectF>> cancellableContinuation = this.f9152a;
        kg8.c("WatermarkInfoEditorUtil", 3, new psn(j, obj, cancellableContinuation));
        if ((obj instanceof RectF) && cancellableContinuation.isActive()) {
            Result.Companion companion = Result.Companion;
            if (Intrinsics.areEqual(str, Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT)) {
                pair = new Pair(obj, null);
            } else {
                pair = new Pair(null, obj);
            }
            cancellableContinuation.resumeWith(Result.m99constructorimpl(pair));
            Ref.ObjectRef<d4a.a> objectRef = this.b;
            d4a.a aVar = objectRef.element;
            d4a d4a = this.d;
            if (aVar != null) {
                d4a.h(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, aVar);
            }
            d4a.a aVar2 = objectRef.element;
            if (aVar2 != null) {
                d4a.h(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, aVar2);
            }
        }
    }
}
