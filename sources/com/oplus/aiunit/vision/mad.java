package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.mtp.MtpDevice;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MtpImageBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nMtpImageBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MtpImageBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/MtpImageBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
/* loaded from: classes9.dex */
public final class mad implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final rad f7097a;
    public final rxi b;
    public final k5a c;

    public mad(rad rad, rxi rxi, k5a k5a) {
        Intrinsics.checkNotNullParameter(rad, "mtpResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        this.f7097a = rad;
        this.b = rxi;
        this.c = k5a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        byte[] bArr;
        Object obj;
        Bitmap f;
        Bitmap bitmap;
        rxi rxi = this.b;
        boolean j = m6m.j(rxi.f9686a);
        rad rad = this.f7097a;
        if (j) {
            pad pad = rad.f9349a;
            kad c = pad.W.c();
            String deviceName = UsbDevice.getDeviceName(pad.V);
            int i = pad.a0;
            MtpDevice b = c.b(deviceName);
            if (b == null) {
                bArr = null;
            } else {
                bArr = b.getThumbnail(i);
            }
            if (bArr == null) {
                bArr = rad.f9349a.g0();
            }
        } else {
            bArr = rad.f9349a.g0();
        }
        if (bArr == null) {
            kg8.K("MtpImageRequest", "decoding thumbnail failed bytes is null!", null);
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            f = q64.f(new lyi(this.c), bArr, 0, bArr.length, null, 960, rxi.f9686a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (f != null) {
            Intrinsics.checkNotNull(f);
            if (m6m.j(rxi.f9686a)) {
                bitmap = w52.t(f, 960, true);
            } else {
                bitmap = w52.w(f, 960, true);
            }
            Intrinsics.checkNotNull(bitmap);
            return new pxa<>(bitmap, false);
        }
        obj = Result.m99constructorimpl(null);
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 == null) {
            return null;
        }
        kg8.K("MtpImageRequest", "decoding thumbnail failed=" + r10.getMessage(), null);
        return null;
    }
}
