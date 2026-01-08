package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h0k;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingSession.kt */
/* loaded from: classes9.dex */
public final class o96 implements pzj {

    /* renamed from: a  reason: collision with root package name */
    public wh1 f7947a;
    public float b;
    public IAvSink c;
    public final wh1 d;
    public final float e;
    public final IAvSink f;
    public String g;
    public boolean h;
    public PipelineEditMode i;
    public float j;
    public final int k;
    public int l;
    public float m;
    public final /* synthetic */ ozj n;

    public o96(ozj ozj) {
        this.n = ozj;
        nth nth = ozj.e;
        this.f7947a = nth.f7766a;
        this.b = nth.b;
        this.c = nth.c;
        dme dme = ozj.d;
        this.d = dme.f3334a;
        this.e = dme.b;
        this.f = dme.c;
        this.g = ozj.f8285a;
        this.h = ozj.b;
        this.i = ozj.c;
        this.j = ozj.f;
        this.k = ozj.g;
        this.l = ozj.h;
        this.m = ozj.i;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void a(h0k.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "scope");
        n96 n96 = new n96(this.n);
        aVar.invoke((h0k.a) n96);
        this.f7947a = n96.f7495a;
        this.b = n96.b;
        this.c = n96.c;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void b(PipelineEditMode pipelineEditMode) {
        Intrinsics.checkNotNullParameter(pipelineEditMode, "<set-?>");
        this.i = pipelineEditMode;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void c() {
        this.m = 1.0f;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void d() {
        this.j = 4.0f;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void e() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    @Override // com.oplus.aiunit.vision.pzj
    public final void g(int i) {
        this.l = i;
    }
}
