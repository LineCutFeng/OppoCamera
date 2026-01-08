package com.oplus.gallery.photoeditor.editingvvm.mosaic.data;

import android.graphics.PointF;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicEvent.kt */
/* loaded from: classes10.dex */
public interface a {

    /* compiled from: MosaicEvent.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0929a implements a {

        /* renamed from: a  reason: collision with root package name */
        public final MosaicStatus.BrushStyle f14841a;
        public final String b = "BrushStyle";

        public C0929a(MosaicStatus.BrushStyle brushStyle) {
            Intrinsics.checkNotNullParameter(brushStyle, "brushStyle");
            this.f14841a = brushStyle;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
        public final String b() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0929a) && this.f14841a == ((C0929a) obj).f14841a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f14841a.hashCode();
        }

        public final String toString() {
            return "BrushStyleEvent(brushStyle=" + this.f14841a + ')';
        }
    }

    /* compiled from: MosaicEvent.kt */
    /* loaded from: classes10.dex */
    public interface b extends a {

        /* compiled from: MosaicEvent.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0930a implements b {

            /* renamed from: a  reason: collision with root package name */
            public final PointF f14842a;
            public final PointF b;

            public C0930a(PointF pointF, PointF pointF2) {
                Intrinsics.checkNotNullParameter(pointF, "position");
                Intrinsics.checkNotNullParameter(pointF2, "rawTouch");
                this.f14842a = pointF;
                this.b = pointF2;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF a() {
                return this.b;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
            public final String b() {
                return "DrawPosition";
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0930a)) {
                    return false;
                }
                C0930a aVar = (C0930a) obj;
                if (Intrinsics.areEqual(this.f14842a, aVar.f14842a) && Intrinsics.areEqual(this.b, aVar.b)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF getPosition() {
                return this.f14842a;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f14842a.hashCode() * 31);
            }

            public final String toString() {
                return "Begin(position=" + this.f14842a + ", rawTouch=" + this.b + ')';
            }
        }

        /* compiled from: MosaicEvent.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0931b implements b {

            /* renamed from: a  reason: collision with root package name */
            public final PointF f14843a;
            public final PointF b;

            public C0931b(PointF pointF, PointF pointF2) {
                Intrinsics.checkNotNullParameter(pointF, "position");
                Intrinsics.checkNotNullParameter(pointF2, "rawTouch");
                this.f14843a = pointF;
                this.b = pointF2;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF a() {
                return this.b;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
            public final String b() {
                return "DrawPosition";
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0931b)) {
                    return false;
                }
                C0931b bVar = (C0931b) obj;
                if (Intrinsics.areEqual(this.f14843a, bVar.f14843a) && Intrinsics.areEqual(this.b, bVar.b)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF getPosition() {
                return this.f14843a;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f14843a.hashCode() * 31);
            }

            public final String toString() {
                return "End(position=" + this.f14843a + ", rawTouch=" + this.b + ')';
            }
        }

        /* compiled from: MosaicEvent.kt */
        /* loaded from: classes10.dex */
        public static final class c implements b {

            /* renamed from: a  reason: collision with root package name */
            public final PointF f14844a;
            public final PointF b;

            public c(PointF pointF, PointF pointF2) {
                Intrinsics.checkNotNullParameter(pointF, "position");
                Intrinsics.checkNotNullParameter(pointF2, "rawTouch");
                this.f14844a = pointF;
                this.b = pointF2;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF a() {
                return this.b;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
            public final String b() {
                return "DrawPosition";
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                if (Intrinsics.areEqual(this.f14844a, cVar.f14844a) && Intrinsics.areEqual(this.b, cVar.b)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF getPosition() {
                return this.f14844a;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f14844a.hashCode() * 31);
            }

            public final String toString() {
                return "LongPressed(position=" + this.f14844a + ", rawTouch=" + this.b + ')';
            }
        }

        /* compiled from: MosaicEvent.kt */
        /* loaded from: classes10.dex */
        public static final class d implements b {

            /* renamed from: a  reason: collision with root package name */
            public final PointF f14845a;
            public final PointF b;

            public d(PointF pointF, PointF pointF2) {
                Intrinsics.checkNotNullParameter(pointF, "position");
                Intrinsics.checkNotNullParameter(pointF2, "rawTouch");
                this.f14845a = pointF;
                this.b = pointF2;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF a() {
                return this.b;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
            public final String b() {
                return "DrawPosition";
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                if (Intrinsics.areEqual(this.f14845a, dVar.f14845a) && Intrinsics.areEqual(this.b, dVar.b)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a.b
            public final PointF getPosition() {
                return this.f14845a;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f14845a.hashCode() * 31);
            }

            public final String toString() {
                return "MoveTo(position=" + this.f14845a + ", rawTouch=" + this.b + ')';
            }
        }

        PointF a();

        PointF getPosition();
    }

    /* compiled from: MosaicEvent.kt */
    /* loaded from: classes10.dex */
    public static final class c implements a {
        public static final c c = new c(MosaicStatus.OperationMode.Auto);
        public static final c d = new c(MosaicStatus.OperationMode.Manual);

        /* renamed from: a  reason: collision with root package name */
        public final MosaicStatus.OperationMode f14846a;
        public final String b = "OperationMode";

        public c(MosaicStatus.OperationMode operationMode) {
            Intrinsics.checkNotNullParameter(operationMode, "operationMode");
            this.f14846a = operationMode;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
        public final String b() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14846a == ((c) obj).f14846a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f14846a.hashCode();
        }

        public final String toString() {
            return "OperationModeEvent(operationMode=" + this.f14846a + ')';
        }
    }

    /* compiled from: MosaicEvent.kt */
    /* loaded from: classes10.dex */
    public static final class d implements a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14847a;

        public d(boolean z) {
            this.f14847a = z;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
        public final String b() {
            return "PrivacyMosaic";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f14847a == ((d) obj).f14847a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f14847a);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("PrivacyMosaicEvent(enable="), this.f14847a, ')');
        }
    }

    /* compiled from: MosaicEvent.kt */
    /* loaded from: classes10.dex */
    public static final class e implements a {

        /* renamed from: a  reason: collision with root package name */
        public final float f14848a;

        public e(float f) {
            this.f14848a = f;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a
        public final String b() {
            return "StrokeWidth";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Float.compare(this.f14848a, ((e) obj).f14848a) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14848a);
        }

        public final String toString() {
            return tue.b(new StringBuilder("StrokeWidthEvent(strokeWidth="), this.f14848a, ')');
        }
    }

    String b();
}
