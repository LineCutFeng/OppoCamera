package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvEditorConstant.kt */
/* loaded from: classes9.dex */
public final class mp6 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7270a;
    public final EditorRequestResult b;
    public final int c;
    public final String d;

    public /* synthetic */ mp6(int i, EditorRequestResult editorRequestResult) {
        this(i, editorRequestResult, 0, "");
    }

    public final boolean equals(Object obj) {
        mp6 mp6;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mp6) && this.f7270a == (mp6 = (mp6) obj).f7270a && this.b == mp6.b && this.c == mp6.c && Intrinsics.areEqual(this.d, mp6.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.d.hashCode() + l65.a(this.c, (hashCode + (Integer.hashCode(this.f7270a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorResultState(responseCode=");
        sb.append(this.f7270a);
        sb.append(", requestResult=");
        sb.append(this.b);
        sb.append(", algoDriveResultCode=");
        sb.append(this.c);
        sb.append(", algoDriveResultMsg=");
        return q15.a(sb, this.d, ')');
    }

    public mp6(int i, EditorRequestResult editorRequestResult, int i2, String str) {
        Intrinsics.checkNotNullParameter(editorRequestResult, "requestResult");
        Intrinsics.checkNotNullParameter(str, "algoDriveResultMsg");
        this.f7270a = i;
        this.b = editorRequestResult;
        this.c = i2;
        this.d = str;
    }
}
