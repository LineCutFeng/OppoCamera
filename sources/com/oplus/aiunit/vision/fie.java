package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.OplusUhdrInfoStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusUhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class fie implements qja {

    /* renamed from: a  reason: collision with root package name */
    public final qja f4153a;
    public UltraHdrInfo b;
    public final g52 c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public fie(g52 g52, String str, Context context, Uri uri) {
        Object obj;
        UltraHdrInfo ultraHdrInfo;
        Unit unit;
        Intrinsics.checkNotNullParameter(g52, "contentRegionDecoder");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        this.f4153a = g52;
        this.d = g52.getWidth();
        this.e = g52.getHeight();
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ);
            byte[] extensionData = fileExtendedContainer.getExtensionData("local.uhdr.gainmap.info");
            if (extensionData != null) {
                ultraHdrInfo = new OplusUhdrInfoStruct(extensionData).a();
            } else {
                ultraHdrInfo = null;
            }
            this.b = ultraHdrInfo;
            byte[] extensionData2 = fileExtendedContainer.getExtensionData("local.uhdr.gainmap.data");
            if (extensionData2 != null) {
                g52 g522 = new g52(extensionData2, extensionData2.length);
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
            kg8.m("OplusUhdrBitmapRegionDecoder", 3, r2, new zhe(str));
        }
    }

    @Override // com.oplus.aiunit.vision.qja
    public final String a() {
        return this.f4153a.a();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final void b() {
        this.f4153a.b();
        g52 g52 = this.c;
        if (g52 != null) {
            g52.b();
        }
        this.b = null;
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final ad2 c() {
        return this.f4153a.c();
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final void d(ad2 ad2) {
        Intrinsics.checkNotNullParameter(ad2, "tombstone");
        this.f4153a.d(ad2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:71:0x0129  */
    @Override // com.oplus.aiunit.vision.qja
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa e(android.graphics.Rect r19, android.graphics.BitmapFactory.Options r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 320
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fie.e(android.graphics.Rect, android.graphics.BitmapFactory$Options, boolean):com.oplus.aiunit.vision.dsa");
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getHeight() {
        return this.f4153a.getHeight();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getWidth() {
        return this.f4153a.getWidth();
    }
}
