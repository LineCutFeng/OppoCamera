package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeViewData.kt */
/* loaded from: classes8.dex */
public final class vam extends uln implements f2a {

    /* renamed from: a  reason: collision with root package name */
    public String f11169a;
    public long b;
    public int c;
    public String d;
    public a.e e;
    public final ExtraMap f;
    public x62 g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vam(String str, int i, String str2, long j, int i2, String str3, a.e eVar, ExtraMap extraMap, x62 x62) {
        super(str, i, "");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter("", "modelType");
        Intrinsics.checkNotNullParameter(str2, "mimeType");
        Intrinsics.checkNotNullParameter(extraMap, "supportedAbilities");
        this.f11169a = str2;
        this.b = j;
        this.c = i2;
        this.d = str3;
        this.e = eVar;
        this.f = extraMap;
        this.g = x62;
    }

    @Override // com.oplus.aiunit.vision.f2a
    public final Bitmap getAdjustBitmap() {
        a.e eVar = this.e;
        if (eVar != null) {
            return eVar.c;
        }
        return null;
    }

    public final String toString() {
        return "[version: " + this.b + ", pos: " + getPosition() + ", mediaType: " + this.c + ", id: " + getId() + ", support: " + this.f + ']';
    }
}
