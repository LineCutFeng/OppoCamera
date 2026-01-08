package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform;

import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.zd8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager$waveDataMap$2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WaveformDataCacheManager.kt */
/* loaded from: classes11.dex */
public final class WaveformDataCacheManager {

    /* renamed from: a  reason: collision with root package name */
    public static long f15605a;
    public static final Lazy b = LazyKt.lazy(WaveformDataCacheManager$waveDataMap$2.INSTANCE);

    /* compiled from: WaveformDataCacheManager.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f15606a;
        public final float[] b;
        public final long c;
        public final long d;

        public a(String str, float[] fArr, long j, long j2) {
            this.f15606a = str;
            this.b = fArr;
            this.c = j;
            this.d = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f15606a, aVar.f15606a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            String str = this.f15606a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i3 = i * 31;
            float[] fArr = this.b;
            if (fArr != null) {
                i2 = Arrays.hashCode(fArr);
            }
            return Long.hashCode(this.d) + u8b.a(this.c, (i3 + i2) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WaveformDataCacheItem(audioFilePath=");
            sb.append(this.f15606a);
            sb.append(", leftWaveformData=");
            zd8.a(this.b, sb, ", samplesPerGroup=");
            sb.append(this.c);
            sb.append(", audioFileSampleCount=");
            return mu7.a(sb, this.d, ')');
        }
    }

    public static WaveformDataCacheManager$waveDataMap$2.AnonymousClass1 a() {
        return (WaveformDataCacheManager$waveDataMap$2.AnonymousClass1) b.getValue();
    }

    public static a b(String str) {
        a aVar;
        synchronized (a()) {
            aVar = (a) a().get((Object) str);
        }
        return aVar;
    }

    @JvmStatic
    public static final float[] c(String str, String str2, long j, long j2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "audioFilePath");
        boolean z = false;
        if (bArr == null) {
            kg8.l("WaveformDataCacheManager", 3, "[waveformByteArrayToFloatArray], data is null,tag =".concat(str), null);
            return new float[0];
        }
        int length = bArr.length;
        StringBuilder a2 = xdo.a("[waveformByteArrayToFloatArray],tag= ", str, ",audioFilePath= ", str2, ", ");
        a2.append(j);
        ogc.b(a2, ", ", j2, " ,len = ");
        ij8.b(a2, length, "WaveformDataCacheManager", 3);
        if (((long) length) * 4 > 31457280) {
            kg8.l("WaveformDataCacheManager", 3, "[waveformByteArrayToFloatArray],Item too large to cache " + length, null);
            return new float[0];
        }
        float[] fArr = new float[length];
        int length2 = bArr.length;
        for (int i = 0; i < length2; i++) {
            fArr[i] = ((float) bArr[i]) / 128.0f;
        }
        synchronized (a()) {
            if (!a().containsKey((Object) str2)) {
                if (length == 0) {
                    z = true;
                }
                if (true ^ z) {
                    a().put(str2, new a(str2, fArr, j2, j));
                    long length3 = f15605a + (((long) fArr.length) * 4);
                    f15605a = length3;
                    f15605a = Math.max(0L, length3);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return fArr;
    }
}
