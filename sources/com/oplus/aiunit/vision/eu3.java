package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* compiled from: CloudSyncStatusManager.java */
/* loaded from: classes9.dex */
public final class eu3 implements r6a<FunctionScopeRsp> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f3848a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ au3 e;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public eu3(au3 au3, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        this.e = au3;
        this.f3848a = function0;
        this.b = function02;
        this.c = function03;
        this.d = function04;
    }

    @Override // com.oplus.aiunit.vision.r6a
    public final void onError(@NonNull CloudKitError cloudKitError) {
        this.e.h.post(new du3(this.f3848a, cloudKitError, this.d));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.r6a
    public final void onSuccess(@NonNull FunctionScopeRsp functionScopeRsp) {
        FunctionScopeRsp functionScopeRsp2 = functionScopeRsp;
        Function0 function0 = this.f3848a;
        if (function0 != null) {
            function0.invoke();
        }
        if (!functionScopeRsp2.globalEnabled) {
            return;
        }
        if (Objects.equals(functionScopeRsp2.ocloudRegionState, "enabled")) {
            Function0 function02 = this.b;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        Function0 function03 = this.c;
        if (function03 != null) {
            function03.invoke();
        }
    }
}
