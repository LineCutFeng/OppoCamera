package com.oplus.aiunit.vision;

import android.os.Handler;
import android.text.TextUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsMediaFileConvertor;
import com.oplus.gallery.videoeditorpage.resource.data.File;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Hashtable;
import java.util.Timer;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MeicamFileConverter.java */
/* loaded from: classes11.dex */
public final class kqc implements laa, NvsMediaFileConvertor.MeidaFileConvertorCallback {

    /* renamed from: a  reason: collision with root package name */
    public String f6432a;
    public String b;
    public NvsMediaFileConvertor c;
    public kaa d;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public Timer h = null;
    public jqc i = null;
    public Boolean j = Boolean.FALSE;

    @Override // com.oplus.aiunit.vision.laa
    public final void a(kaa kaa) {
        this.d = kaa;
    }

    @Override // com.oplus.aiunit.vision.laa
    public final void b() {
        NvsMediaFileConvertor nvsMediaFileConvertor = this.c;
        if (nvsMediaFileConvertor != null) {
            nvsMediaFileConvertor.cancelTask(this.e);
            this.e = 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: com.meicam.sdk.NvsMediaFileConvertor */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.laa
    public final int c(String str, String str2) {
        int i;
        int i2;
        Hashtable hashtable;
        NvsAVFileInfo a2 = dh6.b().e.a(str);
        if (a2 == null) {
            kg8.l("MeicamFileConverter", 3, "[getAVInfoFromFile] file info is null", null);
            a2 = null;
        }
        if (a2 == null) {
            kg8.K("MeicamFileConverter", "convertFile avFileInfo is null. inputPath = " + str, null);
            d();
            return -1;
        }
        if (a2.getVideoStreamCount() > 0) {
            i2 = a2.getVideoStreamDimension(0).width;
            i = a2.getVideoStreamDimension(0).height;
        } else {
            i2 = 0;
            i = 0;
        }
        d();
        long duration = a2.getDuration();
        int i3 = i2 * i;
        if (i3 >= 8294400) {
            this.g = Math.max((long) (((float) duration) * 5.0f), 20000000L);
        } else {
            this.g = Math.max((long) (((float) duration) * 1.5f), 20000000L);
        }
        StringBuilder sb = new StringBuilder("The convert timeout is ");
        sb.append(this.g);
        ogc.b(sb, " , the duration is ", duration, " , the filepath is ");
        zr2.e(sb, str, "MeicamFileConverter", null);
        if (this.c == null) {
            NvsMediaFileConvertor nvsMediaFileConvertor = new NvsMediaFileConvertor();
            this.c = nvsMediaFileConvertor;
            nvsMediaFileConvertor.setMeidaFileConvertorCallback(this, (Handler) null);
        }
        if (hyl.a(str) || hyl.a(str2)) {
            kg8.K("MeicamFileConverter", "convertFile inputPath or outputPath is null. inputPath = " + str, null);
            return -4;
        }
        this.f6432a = str2;
        kg8.e("MeicamFileConverter", " startPosition:0.0 endPosition:9.223372E18", null);
        StringBuilder sb2 = new StringBuilder();
        String str3 = this.f6432a;
        sb2.append(str3.substring(0, str3.lastIndexOf(47) + 1));
        sb2.append(System.currentTimeMillis());
        sb2.append("_ConvertFile.tmp");
        this.b = sb2.toString();
        if (i3 > 2073600) {
            Hashtable hashtable2 = new Hashtable();
            if (i2 >= i) {
                int i4 = i2 * VideoUtils.VIDEO_RESOLUTION_1080;
                int i5 = i * VideoUtils.VIDEO_RESOLUTION_1920;
                if (i4 <= i5 || i2 == i) {
                    hashtable2.put(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT, Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1080));
                } else {
                    int i6 = i5 / i2;
                    hashtable2.put(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT, Integer.valueOf(i6 - (i6 % 16)));
                }
            } else {
                int i7 = i2 * VideoUtils.VIDEO_RESOLUTION_1920;
                int i8 = i * VideoUtils.VIDEO_RESOLUTION_1080;
                if (i7 <= i8) {
                    hashtable2.put(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT, Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1920));
                } else {
                    int i9 = i8 / i2;
                    hashtable2.put(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT, Integer.valueOf(i9 - (i9 % 16)));
                }
            }
            if (i3 > 8294400) {
                hashtable2.put(NvsMediaFileConvertor.CONVERTOR_DISABLE_HARDWARE_VIDEO_DECODER, Boolean.TRUE);
                kg8.e("MeicamFileConverter", "getConvertHashTable, use software decode, isReverse = false, width = " + i2 + ", height = " + i, null);
            }
            hashtable = hashtable2;
        } else {
            hashtable = null;
        }
        long convertMeidaFile = this.c.convertMeidaFile(str, this.b, false, (long) 0.0f, (long) 9.223372E18f, hashtable);
        this.e = convertMeidaFile;
        if (convertMeidaFile <= 0) {
            kg8.o("MeicamFileConverter", "convertFailedFile for inputPath:" + str, null);
            return -1;
        }
        this.f = System.currentTimeMillis();
        this.j = Boolean.FALSE;
        if (this.h == null) {
            this.h = new Timer();
        }
        if (this.i == null) {
            this.i = new jqc(this, str);
        }
        this.h.schedule(this.i, 0, 500);
        return 0;
    }

    public final void d() {
        Timer timer = this.h;
        if (timer != null) {
            timer.cancel();
            this.h = null;
        }
        jqc jqc = this.i;
        if (jqc != null) {
            jqc.cancel();
            this.i = null;
        }
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public final void notifyAudioMuteRage(long j, long j2, long j3) {
        vp1.d("[notifyAudioMuteRage] l= ", j, "MeicamFileConverter", 3);
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public final void onFinish(long j, String str, String str2, int i) {
        int i2;
        kg8.G(3, "MeicamFileConverter", String.format("onFinish:%s, output:%s, errorCode:%d, cast time:%dms", str, this.f6432a, Integer.valueOf(i), Long.valueOf(System.currentTimeMillis() - this.f)));
        d();
        this.j = Boolean.TRUE;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(this.f6432a)) {
            File file = new File(str2);
            File file2 = new File(this.f6432a);
            if (file.exists()) {
                try {
                    file.renameTo(file2);
                } catch (Exception e) {
                    kg8.l("MeicamFileConverter", 3, "[onFinish] " + e.getMessage(), null);
                }
            }
        }
        if (i != 0) {
            if (!TextUtils.isEmpty(this.f6432a) && s6o.h(this.f6432a)) {
                s6o.d(new File(this.f6432a));
            }
            i2 = 1;
            if (i == 1) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        kaa kaa = this.d;
        if (kaa != null) {
            kaa.K1(i2, this.f6432a);
        }
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public final void onProgress(long j, float f) {
        kg8.d("MeicamFileConverter", "onProgress:" + f);
        kaa kaa = this.d;
        if (kaa != null) {
            kaa.onProgress((int) (f * 100.0f));
        }
    }

    @Override // com.oplus.aiunit.vision.laa
    public final void release() {
        kg8.e("MeicamFileConverter", "release!", null);
        NvsMediaFileConvertor nvsMediaFileConvertor = this.c;
        if (nvsMediaFileConvertor != null) {
            long j = this.e;
            if (j != 0) {
                nvsMediaFileConvertor.cancelTask(j);
            }
        }
        d();
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.iqc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                kqc kqc = kqc.this;
                NvsMediaFileConvertor nvsMediaFileConvertor2 = kqc.c;
                if (nvsMediaFileConvertor2 != null) {
                    nvsMediaFileConvertor2.release();
                    kqc.c = null;
                }
                return null;
            }
        });
        s6o.e(this.b);
        this.d = null;
    }
}
