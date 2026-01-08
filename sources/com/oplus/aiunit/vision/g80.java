package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.d80;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.track.AiLightingGalleryError;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AiLightingVM.kt */
/* loaded from: classes10.dex */
public final class g80 extends Lambda implements Function1<h70, Unit> {
    final /* synthetic */ CompletableDeferred<Unit> $onAiLightingResultDeferred;
    final /* synthetic */ d80 this$0;

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleResult] Failed to report exception because media is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g80(CompletableDeferred<Unit> completableDeferred, d80 d80) {
        super(1);
        this.$onAiLightingResultDeferred = completableDeferred;
        this.this$0 = d80;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(h70 h70) {
        invoke(h70);
        return Unit.INSTANCE;
    }

    public final void invoke(h70 h70) {
        Reason reason;
        if (!this.$onAiLightingResultDeferred.isCompleted() && this.$onAiLightingResultDeferred.isActive()) {
            if (h70 == null) {
                JobKt.cancelChildren((Job) this.this$0.o, (CancellationException) new d80.a());
                return;
            }
            Intrinsics.checkNotNullParameter(h70, "<this>");
            int value = ErrorCode.kErrorNone.value();
            boolean z = true;
            int i = h70.f4940a;
            Unit unit = null;
            if (i == value) {
                Bitmap bitmap = h70.e;
                if (bitmap != null) {
                    this.this$0.l.put("ResultBitmap", bitmap);
                }
                HashMap<String, Object> hashMap = this.this$0.l;
                LightType lightType = h70.f;
                if (lightType == null) {
                    lightType = LightType.BASIC;
                }
                hashMap.put("ResultProcessingLightType", lightType);
                this.this$0.l.put("lighting_strength", Float.valueOf(60.000004f));
                this.$onAiLightingResultDeferred.complete(Unit.INSTANCE);
                kg8.l("AiLightingVM", 3, "[acquireRenderResult] extras:" + this.this$0.l, null);
                return;
            }
            d80 d80 = this.this$0;
            Intrinsics.checkNotNullParameter(h70, "<this>");
            if (i == 800012 || i == ErrorCode.kErrorNoInternet.value()) {
                reason = Reason.NETWORK_DISCONNECT;
            } else {
                if (((i == ErrorCode.KErrorNetworkUnavailable.value() || i == ErrorCode.kErrorNoInternet.value()) || i == 3000502) || i == 800006) {
                    reason = NetworkMonitor.c() ? Reason.NETWORK_ERROR : Reason.NETWORK_DISCONNECT;
                } else if (i == ErrorCode.kErrorTimeOut.value()) {
                    reason = Reason.NETWORK_ERROR;
                } else if (i == 800013) {
                    reason = Reason.WEAK_NETWORK;
                } else {
                    if (!(i == 3000600 || i == 3000603)) {
                        z = false;
                    }
                    if (z) {
                        reason = Reason.PHOTOS_POSE_RISKS;
                    } else if (i == 429) {
                        reason = Reason.SERVER_MORE_USAGE;
                    } else if (i == 3000429) {
                        reason = Reason.EXCESSIVE_USAGE;
                    } else {
                        reason = i == 3000607 ? Reason.NO_PERSON : null;
                    }
                }
            }
            d80.k = reason;
            kg8.l("AiLightingVM", 3, "[onLightingResultCallback] " + i, null);
            d80 d802 = this.this$0;
            if (d802.p != null) {
                d802.u(AiLightingGalleryError.ERROR_AIUNIT_ALGORITHM, h70);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.c("AiLightingVM", 3, a.INSTANCE);
            }
            JobKt.cancelChildren((Job) this.this$0.o, (CancellationException) new d80.a());
        }
    }
}
