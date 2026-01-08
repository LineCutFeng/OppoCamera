package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveEditingTask.kt */
/* loaded from: classes10.dex */
public final class jzd extends ps1 {
    public final String h = "OliveEditingTask";
    public final List<tka> i;
    public final List<jv1> j;
    public final List<jv1> k;
    public final List<tka> l;
    public final List<tka> m;
    public final List<tka> n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.i = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new cv4(laj), new sk7(laj), new yx4(laj), new g6n(laj), new n1e(laj), new ycj(laj, "KEY_TEMP_FILE_URI"), new xmi(laj), new q1e(laj, true), new y4i(laj), new xmh(laj), new omd(laj), new g87(laj));
        this.j = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new cv4(laj), new g6n(laj), new zb7(laj, true, 2), new n1e(laj), new yyi(laj), new xmi(laj), new scj(laj, "KEY_TEMP_FILE"), new q1e(laj, true), new y4i(laj), new xmh(laj), new omd(laj));
        this.k = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new dv4(laj, false), new fcj(laj), new z61(laj), new p0e(laj), new a6n(laj), new g6n(laj), new n1e(laj), new q0e(laj), new ycj(laj, "KEY_RESULT_URI"), new scj(laj, "KEY_TEMP_FILE"), new xmi(laj), new q1e(laj, true), new y4i(laj), new xmh(laj), new omd(laj));
        this.l = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new cv4(laj), new q3d(laj), new g6n(laj), new n1e(laj), new ycj(laj, "KEY_RESULT_URI"), new xmi(laj), new q1e(laj, false), new y4i(laj), new xmh(laj), new omd(laj));
        this.m = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new dv4(laj, false), new zb7(laj, false, 6), new a6n(laj), new g6n(laj), new n1e(laj), new q0e(laj), new ycj(laj, "KEY_RESULT_URI"), new scj(laj, "KEY_SAVE_FILE"), new xmi(laj), new q1e(laj, true), new y4i(laj), new xmh(laj), new omd(laj));
        this.n = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new dv4(laj, true), new fcj(laj), new z61(laj), new p0e(laj), new q0e(laj), new ycj(laj, "KEY_RESULT_URI"), new scj(laj, "KEY_TEMP_FILE"), new xmi(laj), new q1e(laj, true), new y4i(laj), new xmh(laj), new omd(laj));
    }

    @Override // com.oplus.aiunit.vision.ps1
    public final List<jv1> c() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.ps1
    public final List<tka> d() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ps1
    public final List<tka> e() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.ps1
    public final List<tka> f() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.ps1
    public final List<tka> g() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.h;
    }
}
