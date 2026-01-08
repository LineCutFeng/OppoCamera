package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.zd6;

/* compiled from: SuperTextAdjustSheet.kt */
/* loaded from: classes10.dex */
public final class nhl implements gbj.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6.b f7607a;
    public final /* synthetic */ mhl b;

    public nhl(zd6.b bVar, mhl mhl) {
        this.f7607a = bVar;
        this.b = mhl;
    }

    @Override // com.oplus.aiunit.vision.gbj.a
    public final void a(int i) {
        zd6.b bVar = this.f7607a;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    @Override // com.oplus.aiunit.vision.gbj.a
    public final void b(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap) {
        if (this.b.t() != null) {
            e01.c().p0(str);
        }
        zd6.b bVar = this.f7607a;
        if (bVar != null) {
            bVar.b(uri, fue, fue2, bitmap);
        }
    }
}
