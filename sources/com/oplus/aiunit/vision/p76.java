package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutSetModel.kt */
/* loaded from: classes9.dex */
public final class p76 extends vi0 implements apa, ida {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8369a;
    public final vjk b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p76(Bundle bundle, boolean z, boolean z2) {
        super(t1l.U, "/Local/Shortcut/Edit", z);
        vjk vjk;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.f8369a = z2;
        wmc packedMediaSet = getPackedMediaSet();
        if (packedMediaSet instanceof vjk) {
            vjk = (vjk) packedMediaSet;
        } else {
            vjk = null;
        }
        this.b = vjk;
        wmc mediaSet = getMediaSet();
        if (mediaSet != null) {
            dpc dpc = new dpc(3);
            if (bundle.getBoolean("unsupportOlive")) {
                dpc.b = true;
            }
            if (bundle.getBoolean("unsupportPortraitBlur")) {
                dpc.c = true;
            }
            if (bundle.getBoolean("unsupportDolby")) {
                dpc.d = true;
            }
            mediaSet.d0(dpc);
        }
        if (vjk != null) {
            Intrinsics.checkNotNullParameter(this, "mapChecker");
            vjk.u = this;
        }
    }

    @Override // com.oplus.aiunit.vision.ida
    public final boolean isSupportMap() {
        return this.f8369a;
    }

    @Override // com.oplus.aiunit.vision.apa
    public final void updateSafeBoxStatus(boolean z) {
        apa apa;
        wmc mediaSet = getMediaSet();
        if (mediaSet instanceof apa) {
            apa = (apa) mediaSet;
        } else {
            apa = null;
        }
        if (apa != null) {
            apa.updateSafeBoxStatus(z);
        }
    }
}
