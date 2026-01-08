package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class nvb implements qja {

    /* renamed from: a  reason: collision with root package name */
    public final qja f7790a;
    public byte[] b;
    public final g52 c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public nvb(g52 g52, String str, Context context, Uri uri) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(g52, "contentRegionDecoder");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        this.f7790a = g52;
        this.d = g52.getWidth();
        this.e = g52.getHeight();
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ);
            this.b = fileExtendedContainer.getExtensionData("local.hdr.meta.data");
            byte[] extensionData = fileExtendedContainer.getExtensionData("local.hdr.linear.mask");
            if (extensionData != null) {
                g52 g522 = new g52(extensionData, extensionData.length);
                this.c = g522;
                this.f = g522.getWidth();
                this.g = g522.getHeight();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            CloseableKt.closeFinally(fileExtendedContainer, null);
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.m("LocalHdrBitmapRegionDecoder", 3, r2, new gvb(str));
        }
    }

    @Override // com.oplus.aiunit.vision.qja
    public final String a() {
        return this.f7790a.a();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final void b() {
        this.f7790a.b();
        g52 g52 = this.c;
        if (g52 != null) {
            g52.b();
        }
        this.b = null;
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final ad2 c() {
        return this.f7790a.c();
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final void d(ad2 ad2) {
        Intrinsics.checkNotNullParameter(ad2, "tombstone");
        this.f7790a.d(ad2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x0113 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:11:0x002c, B:13:0x0033, B:14:0x003a, B:16:0x003e, B:17:0x0045, B:19:0x0049, B:21:0x004d, B:23:0x0051, B:26:0x0057, B:28:0x0091, B:30:0x0095, B:32:0x00a1, B:34:0x00a5, B:36:0x00ad, B:38:0x00b3, B:40:0x00be, B:42:0x00d2, B:46:0x00db, B:48:0x00ed, B:49:0x00f0, B:51:0x0113, B:53:0x0118, B:54:0x011d), top: B:63:0x002c }] */
    @Override // com.oplus.aiunit.vision.qja
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa e(android.graphics.Rect r21, android.graphics.BitmapFactory.Options r22, boolean r23) {
        /*
        // Method dump skipped, instructions count: 325
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nvb.e(android.graphics.Rect, android.graphics.BitmapFactory$Options, boolean):com.oplus.aiunit.vision.dsa");
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getHeight() {
        return this.f7790a.getHeight();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getWidth() {
        return this.f7790a.getWidth();
    }
}
