package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public abstract class e {

    /* compiled from: PhotoMenuDefinition.kt */
    /* loaded from: classes8.dex */
    public static final class a extends e {

        /* renamed from: a  reason: collision with root package name */
        public final IconTipType f14622a;
        public final Drawable b;

        public a(IconTipType iconTipType, Drawable drawable) {
            Intrinsics.checkNotNullParameter(iconTipType, "type");
            this.f14622a = iconTipType;
            this.b = drawable;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14622a == (aVar = (a) obj).f14622a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f14622a.hashCode() * 31;
            Drawable drawable = this.b;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "ItemIconTips(type=" + this.f14622a + ", tipsDrawable=" + this.b + ')';
        }
    }

    /* compiled from: PhotoMenuDefinition.kt */
    /* loaded from: classes8.dex */
    public static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14623a = new b();
    }

    /* compiled from: PhotoMenuDefinition.kt */
    /* loaded from: classes8.dex */
    public static final class c extends e {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "ItemTipsNumber(number=0)";
        }
    }

    /* compiled from: PhotoMenuDefinition.kt */
    /* loaded from: classes8.dex */
    public static final class d extends e {

        /* renamed from: a  reason: collision with root package name */
        public final int f14624a;
        public final int b;
        public final Function0<Unit> c;
        public final Function0<Unit> d;
        public final Function0<Unit> e;

        public d() {
            throw null;
        }

        public d(int i, int i2, c.a aVar) {
            f fVar = f.INSTANCE;
            g gVar = g.INSTANCE;
            Intrinsics.checkNotNullParameter(aVar, "onShow");
            Intrinsics.checkNotNullParameter(fVar, "onDismiss");
            Intrinsics.checkNotNullParameter(gVar, "onCloseIconClick");
            this.f14624a = i;
            this.b = i2;
            this.c = aVar;
            this.d = fVar;
            this.e = gVar;
        }

        public final boolean equals(Object obj) {
            d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f14624a == (dVar = (d) obj).f14624a && this.b == dVar.b && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = l65.a(this.b, Integer.hashCode(this.f14624a) * 31, 31);
            int hashCode = this.d.hashCode();
            return this.e.hashCode() + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31);
        }

        public final String toString() {
            return "ItemTipsText(order=" + this.f14624a + ", textRes=" + this.b + ", onShow=" + this.c + ", onDismiss=" + this.d + ", onCloseIconClick=" + this.e + ')';
        }
    }
}
