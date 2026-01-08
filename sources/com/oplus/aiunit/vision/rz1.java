package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.tbluniformeditor.plugins.beauty.data.Const;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: BeautyEntry.kt */
/* loaded from: classes10.dex */
public final class rz1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9699a;
    public int b;
    public int c;
    public boolean d;
    public IntRange e;
    public String f;
    public final int g;

    public rz1(int i, boolean z, int i2, int i3) {
        IntRange intRange;
        String str = null;
        if ((i3 & 16) != 0) {
            intRange = new IntRange(0, 100);
        } else {
            intRange = null;
        }
        str = (i3 & 32) != 0 ? "" : str;
        i2 = (i3 & 64) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(intRange, "effectRange");
        Intrinsics.checkNotNullParameter(str, "type");
        this.f9699a = i;
        this.b = 0;
        this.c = 0;
        this.d = z;
        this.e = intRange;
        this.f = str;
        this.g = i2;
    }

    public final String a() {
        int i = R$id.picture3d_editor_id_beauty_one_key_beauty;
        int i2 = this.f9699a;
        if (i2 == i) {
            return Const.KEY_BEAUTY_ONE_KEY_BEAUTY;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_whitening) {
            return Const.KEY_BEAUTY_SKIN_BRIGHT;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_dermabrasion) {
            return Const.KEY_BEAUTY_SKIN_SOFTEN;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_eliminate_acne) {
            return Const.KEY_BEAUTY_DEBLEMISH;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_face_lift) {
            return Const.KEY_BEAUTY_SLENDER_FACE;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_enlarge_eyes) {
            return Const.KEY_BEAUTY_ENLARGEMENT_EYE;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_brighten_eyes) {
            return Const.KEY_BEAUTY_EYE_BRIGHT;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_eliminate_under_eye_bags) {
            return Const.KEY_BEAUTY_DEPOUCH;
        }
        if (i2 == R$id.picture3d_editor_id_beauty_whiten_teeth) {
            return Const.KEY_BEAUTY_TEETH_WHITE;
        }
        return "";
    }

    public final boolean equals(Object obj) {
        rz1 rz1;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rz1) && this.f9699a == (rz1 = (rz1) obj).f9699a && this.b == rz1.b && this.c == rz1.c && this.d == rz1.d && Intrinsics.areEqual(this.e, rz1.e) && Intrinsics.areEqual(this.f, rz1.f) && this.g == rz1.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9699a) * 31, 31), 31), 31);
        return Integer.hashCode(this.g) + nl.b(this.f, (this.e.hashCode() + a2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BeautyEntry(viewId=");
        sb.append(this.f9699a);
        sb.append(", displayValue=");
        sb.append(this.b);
        sb.append(", effectValue=");
        sb.append(this.c);
        sb.append(", isSingleItem=");
        sb.append(this.d);
        sb.append(", effectRange=");
        sb.append(this.e);
        sb.append(", type=");
        sb.append(this.f);
        sb.append(", position=");
        return kj1.a(sb, this.g, ')');
    }
}
