package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.protocol.AIProtocol;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VersionUtils.kt */
/* loaded from: classes5.dex */
public final class ibn {

    /* renamed from: a  reason: collision with root package name */
    public static int f5438a = -1;

    @JvmStatic
    public static final boolean a(Context context) {
        boolean z;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        AIUnit.Companion companion = AIUnit.Companion;
        boolean isDeviceSupported = companion.isDeviceSupported(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle extras = AIProtocol.getExtras(context);
        extras.putInt("ai::key::ocr::ocr_type", 1);
        Unit unit = Unit.INSTANCE;
        DetectData detectData = companion.getDetectData(context, "ocr_ar", extras);
        c0c.c("VersionUtils", "ocrStaticSupport = " + detectData.isSupport() + " ocrStaticAvailable = " + detectData.isAvailable());
        if (!detectData.isSupport() || !detectData.isAvailable()) {
            z = false;
        } else {
            z = true;
        }
        if (rhl.f9487a == null) {
            try {
                Result.Companion companion2 = Result.Companion;
                rhl.f9487a = Boolean.valueOf(bpl.c("ro.version.softwareconfidential", false));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                c0c.b("IsShowSuperTextUtils", "isSoftWareConfidential(),error");
            }
        }
        Boolean bool = rhl.f9487a;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            z2 = false;
        }
        StringBuilder b = nx9.b("deviceSupport = ", isDeviceSupported, ", isOcrStatic=true, supportOcr = ", z, ", isSoftWareConfidential = ");
        b.append(z2);
        c0c.c("VersionUtils", b.toString());
        c0c.c("VersionUtils", "sdk version = 15.0.1-alphadc72d96");
        if (!isDeviceSupported || !z) {
            return false;
        }
        return true;
    }
}
