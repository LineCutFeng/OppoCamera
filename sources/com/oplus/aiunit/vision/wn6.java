package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.zd6;

/* compiled from: EditorPhotoDataAdapter.java */
/* loaded from: classes10.dex */
public final class wn6 implements gbj.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6.b f11777a;

    public wn6(zd6.b bVar) {
        this.f11777a = bVar;
    }

    @Override // com.oplus.aiunit.vision.gbj.a
    public final void a(int i) {
        zd6.b bVar = this.f11777a;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    @Override // com.oplus.aiunit.vision.gbj.a
    public final void b(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap) {
        zd6.b bVar = this.f11777a;
        if (bVar != null) {
            bVar.b(uri, fue, fue2, bitmap);
        }
    }
}
