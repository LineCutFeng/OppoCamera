package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class whi<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecoverPreviewManager f11699a;

    public whi(RecoverPreviewManager recoverPreviewManager) {
        this.f11699a = recoverPreviewManager;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object emit = this.f11699a.q.emit(Boxing.boxInt(((Number) obj).intValue()), continuation);
        if (emit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return emit;
        }
        return Unit.INSTANCE;
    }
}
