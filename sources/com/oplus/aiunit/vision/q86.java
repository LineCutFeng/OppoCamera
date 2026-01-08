package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vn6;

/* compiled from: EditablePhotoPage.java */
/* loaded from: classes10.dex */
public final class q86 implements vn6.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r86 f8860a;

    public q86(r86 r86) {
        this.f8860a = r86;
    }

    @Override // com.oplus.aiunit.vision.vn6.c
    public final void a() {
        r86 r86 = this.f8860a;
        r86.F.m(true);
        if (r86.R != null) {
            kg8.y("EditablePhotoPage", "onTextureCacheSaveFailed, hide dialog.");
            r86.R.a(300);
        }
    }

    @Override // com.oplus.aiunit.vision.vn6.c
    public final void b() {
        r86 r86 = this.f8860a;
        r86.P.post(new fz2(r86, 6));
    }
}
