package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.util.UploadListener;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.si7;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Response;
import com.oplus.epona.ipc.local.RemoteTransfer;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairEffectView;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class et7 implements UploadListener, haa, by2, VFXTextureView.e, Call$Callback, n2l.a, bkl, GlShaderProgram.ErrorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3835a;

    public /* synthetic */ et7(Object obj) {
        this.f3835a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public void a() {
        kke kke = (kke) this.f3835a;
        Intrinsics.checkNotNullParameter(kke, "this$0");
        qlc qlc = kke.j;
        if (qlc != null) {
            kke.d(kke.b(qlc.z()), false);
        }
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public void b() {
        si7.e.invoke$lambda$0((si7) this.f3835a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.u1.invoke$lambda$0((jle) this.f3835a);
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.e
    public void f() {
        AIRepairEffectView aIRepairEffectView = (AIRepairEffectView) this.f3835a;
        int i = AIRepairEffectView.g;
        Intrinsics.checkNotNullParameter(aIRepairEffectView, "this$0");
        kg8.e("AIRepairEffectView", "[init] onRepairEffectFinish", null);
        Function0<Unit> function0 = aIRepairEffectView.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return lda.b("onResume: ", (String) this.f3835a);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.ErrorListener
    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
        ((VideoFrameProcessor.Listener) this.f3835a).onError(videoFrameProcessingException);
    }

    @Override // com.oplus.epona.Call$Callback
    public void onReceive(Response response) {
        RemoteTransfer.a((ITransferCallback) this.f3835a, response);
    }

    @Override // com.customer.feedback.sdk.util.UploadListener
    public void onUploaded(boolean z) {
        FeedbackHelper.openFeedBackUpLogWithCode$lambda$8$lambda$7((FeedbackHelper.UploadListener) this.f3835a, z);
    }
}
