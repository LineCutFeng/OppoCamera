package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.aicaption.AICaptionClient;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import com.oplus.gallery.photoeditor.editingvvm.operating.a;
import com.oplus.gallery.photoeditor.editingvvm.operating.a0;
import com.oplus.gallery.photoeditor.editingvvm.operating.b;
import com.oplus.gallery.photoeditor.editingvvm.operating.b0;
import com.oplus.gallery.photoeditor.editingvvm.operating.c;
import com.oplus.gallery.photoeditor.editingvvm.operating.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class xi1 implements AIConnector.Action {

    /* renamed from: a  reason: collision with root package name */
    public final Object f12128a;
    public final Object b;

    public xi1(pm7 pm7, acb acb) {
        this.f12128a = pm7;
        this.b = acb;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String tag = ((pm7) this.f12128a).getTAG();
        AILog.e(tag, "getModelVersion failure code:" + errorCode + ", msg:" + str);
        Object obj = this.b;
        acb acb = (acb) obj;
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
        acb.f1864a = errorCode;
        ((acb) obj).b = dlm.a("getModelVersion failure code:", errorCode, ", msg:", str);
        return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public final Object run() {
        pm7 pm7 = (pm7) this.f12128a;
        FrameInputSlot createInputSlot = pm7.getDetector().createInputSlot();
        FrameOutputSlot createOutputSlot = pm7.getDetector().createOutputSlot();
        createInputSlot.setCustomParam("method", AICaptionClient.METHOD_GET_VERSION);
        ErrorCode process = pm7.getDetector().process(createInputSlot, createOutputSlot);
        if (process == ErrorCode.kErrorNone) {
            return createOutputSlot.getJsonResult();
        }
        String tag = pm7.getTAG();
        AILog.e(tag, "getModelVersion failed, code:" + process);
        acb acb = (acb) this.b;
        mm1.a(process, acb, process);
        acb.f1864a = process;
        acb.b = dei.a(process, "getModelVersion failed, code:");
        return null;
    }

    public xi1(RecoverPreviewManager recoverPreviewManager, a0 a0Var, b0 b0Var) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        Intrinsics.checkNotNullParameter(a0Var, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(b0Var, "onFailCallback");
        this.f12128a = recoverPreviewManager;
        this.b = new zfi(CollectionsKt.arrayListOf(new i1b(recoverPreviewManager), new a(recoverPreviewManager), new d(recoverPreviewManager), new b(recoverPreviewManager), new na3(recoverPreviewManager), new c(recoverPreviewManager)), a0Var, b0Var);
    }
}
