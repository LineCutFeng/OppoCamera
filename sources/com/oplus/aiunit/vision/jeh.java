package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: PmStickerResourcesLoader.kt */
/* loaded from: classes10.dex */
public final class jeh {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f5867a = new ArrayList();
    public static final Mutex b = MutexKt.Mutex$default(false, 1, null);

    /* compiled from: PmStickerResourcesLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5868a;
        public final Drawable b;
        public final Drawable c;

        public a(int i, Drawable drawable, Drawable drawable2) {
            this.f5868a = i;
            this.b = drawable;
            this.c = drawable2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f5868a == (aVar = (a) obj).f5868a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Integer.hashCode(this.f5868a) * 31;
            int i2 = 0;
            Drawable drawable = this.b;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            Drawable drawable2 = this.c;
            if (drawable2 != null) {
                i2 = drawable2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "PmStickerEntry(id=" + this.f5868a + ", normal=" + this.b + ", locked=" + this.c + ')';
        }
    }
}
