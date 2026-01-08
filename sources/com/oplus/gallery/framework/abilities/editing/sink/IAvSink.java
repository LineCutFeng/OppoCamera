package com.oplus.gallery.framework.abilities.editing.sink;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.uh1;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.wh1;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: IAvSink.kt */
/* loaded from: classes9.dex */
public interface IAvSink {

    /* compiled from: IAvSink.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/sink/IAvSink$AvSinkType;", "", "(Ljava/lang/String;I)V", "PREVIEW", "OUTPUT", "BITMAP", "EMPTY", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AvSinkType extends Enum<AvSinkType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AvSinkType[] $VALUES;
        public static final AvSinkType PREVIEW = new AvSinkType("PREVIEW", 0);
        public static final AvSinkType OUTPUT = new AvSinkType("OUTPUT", 1);
        public static final AvSinkType BITMAP = new AvSinkType("BITMAP", 2);
        public static final AvSinkType EMPTY = new AvSinkType("EMPTY", 3);

        private static final /* synthetic */ AvSinkType[] $values() {
            return new AvSinkType[]{PREVIEW, OUTPUT, BITMAP, EMPTY};
        }

        static {
            AvSinkType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AvSinkType(String str, int i) {
        }

        public static EnumEntries<AvSinkType> getEntries() {
            return $ENTRIES;
        }

        public static AvSinkType valueOf(String str) {
            return (AvSinkType) Enum.valueOf(AvSinkType.class, str);
        }

        public static AvSinkType[] values() {
            return (AvSinkType[]) $VALUES.clone();
        }
    }

    /* compiled from: IAvSink.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/sink/IAvSink$HdrFrameType;", "", "(Ljava/lang/String;I)V", "TYPE_LOCAL_HDR", "TYPE_ULTRA_HDR", "SDR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class HdrFrameType extends Enum<HdrFrameType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HdrFrameType[] $VALUES;
        public static final HdrFrameType TYPE_LOCAL_HDR = new HdrFrameType("TYPE_LOCAL_HDR", 0);
        public static final HdrFrameType TYPE_ULTRA_HDR = new HdrFrameType("TYPE_ULTRA_HDR", 1);
        public static final HdrFrameType SDR = new HdrFrameType("SDR", 2);

        private static final /* synthetic */ HdrFrameType[] $values() {
            return new HdrFrameType[]{TYPE_LOCAL_HDR, TYPE_ULTRA_HDR, SDR};
        }

        static {
            HdrFrameType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private HdrFrameType(String str, int i) {
        }

        public static EnumEntries<HdrFrameType> getEntries() {
            return $ENTRIES;
        }

        public static HdrFrameType valueOf(String str) {
            return (HdrFrameType) Enum.valueOf(HdrFrameType.class, str);
        }

        public static HdrFrameType[] values() {
            return (HdrFrameType[]) $VALUES.clone();
        }
    }

    /* compiled from: IAvSink.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static String a(IAvSink iAvSink) {
            return iAvSink.c().name() + Soundex.SILENT_MARKER + iAvSink.g().f11692a + 'x' + iAvSink.g().b + 'x' + iAvSink.g().c + 'x' + iAvSink.hashCode();
        }
    }

    /* compiled from: IAvSink.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public final int f14128a;
        public final int b;
        public final int c;
        public final ColorSpace d;
        public final Bitmap.Config e;
        public final int f;
        public final rba g;
        public final c h;

        public b(int i, int i2, int i3, ColorSpace colorSpace, Bitmap.Config config, int i4, up9 up9, uh1.c cVar) {
            Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(cVar, "frameRecycle");
            this.f14128a = i;
            this.b = i2;
            this.c = i3;
            this.d = colorSpace;
            this.e = config;
            this.f = i4;
            this.g = up9;
            this.h = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            c.a.a(this.h, this.f, this.f14128a);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14128a == (bVar = (b) obj).f14128a && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            int i;
            int a2 = l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f14128a) * 31, 31), 31);
            int hashCode = this.e.hashCode();
            int a3 = l65.a(this.f, (hashCode + ((this.d.hashCode() + a2) * 31)) * 31, 31);
            rba rba = this.g;
            if (rba == null) {
                i = 0;
            } else {
                i = rba.hashCode();
            }
            return this.h.hashCode() + ((a3 + i) * 31);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "Frame(textureId=" + this.f14128a + ", textureWidth=" + this.b + ", textureHeight=" + this.c + ", colorSpace=" + this.d + ", config=" + this.e + ", requestCode=" + this.f + ", hdrImageContent=" + this.g + ", frameRecycle=" + this.h + ')';
        }
    }

    /* compiled from: IAvSink.kt */
    /* loaded from: classes9.dex */
    public interface c {

        /* compiled from: IAvSink.kt */
        /* loaded from: classes9.dex */
        public static final class a {
            public static void a(c cVar, int i, int i2) {
                uh1 uh1 = ((uh1.c) cVar).f10810a.get();
                if (uh1 != null) {
                    uh1.l(i, i2, true);
                }
            }
        }
    }

    String b();

    AvSinkType c();

    void f(b bVar, int i);

    wh1 g();
}
