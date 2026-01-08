package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COEEngine.kt */
@SourceDebugExtension({"SMAP\nCOEEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine$internalCoeEngineListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,943:1\n1855#2,2:944\n1855#2,2:946\n1855#2,2:948\n1855#2,2:950\n1855#2,2:952\n1855#2,2:954\n1855#2,2:956\n*S KotlinDebug\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine$internalCoeEngineListener$1\n*L\n100#1:944,2\n105#1:946,2\n110#1:948,2\n115#1:950,2\n120#1:952,2\n125#1:954,2\n130#1:956,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ri2 implements b5a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ si2 f9491a;

    public ri2(si2 si2) {
        this.f9491a = si2;
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void a() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.a();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.a();
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void b() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.b();
        }
        ArrayList<b5a> arrayList = si2.p;
        Iterator<b5a> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        arrayList.clear();
        si2.o.clear();
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void c() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.c();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.c();
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onInit() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.onInit();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.onInit();
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onRenderQuit() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.onRenderQuit();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.onRenderQuit();
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onRenderStart() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.onRenderStart();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.onRenderStart();
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onStart() {
        si2 si2 = this.f9491a;
        b5a b5a = si2.h;
        if (b5a != null) {
            b5a.onStart();
        }
        for (b5a b5a2 : si2.p) {
            b5a2.onStart();
        }
    }
}
