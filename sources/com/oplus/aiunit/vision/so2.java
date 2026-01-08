package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotInputArgumentViewModel.kt */
/* loaded from: classes8.dex */
public final class so2 extends nr2 {
    public final uha c;
    public final MutableLiveData<a> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Bitmap> f = new MutableLiveData<>();

    /* compiled from: CShotInputArgumentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f10015a;
        public final String b;
        public final int c;
        public final int d;
        public final Bundle e;

        public a(Bundle bundle, String str, int i, int i2, String str2) {
            Intrinsics.checkNotNullParameter(str, "modelType");
            Intrinsics.checkNotNullParameter(str2, "setPath");
            Intrinsics.checkNotNullParameter(bundle, "extra");
            this.f10015a = str;
            this.b = str2;
            this.c = i;
            this.d = i2;
            this.e = bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f10015a, aVar.f10015a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.e.hashCode() + l65.a(this.d, l65.a(this.c, nl.b(this.b, this.f10015a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DataSource(modelType=");
            sb.append(this.f10015a);
            sb.append(", setPath=");
            sb.append(this.b);
            sb.append(", selectionSessionId=");
            sb.append(this.c);
            sb.append(", focus=");
            sb.append(this.d);
            sb.append(", extra=");
            return kjd.a(sb, this.e, ')');
        }
    }

    static {
        new Intent();
        new Bundle();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public so2(uha uha) {
        super(uha);
        Intrinsics.checkNotNullParameter(uha, "pageViewModel");
        this.c = uha;
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        MutableLiveData<Bitmap> mutableLiveData = this.f;
        Bitmap value = mutableLiveData.getValue();
        if (value != null) {
            if (!value.isRecycled()) {
                value.recycle();
            }
            mutableLiveData.setValue(null);
        }
    }
}
