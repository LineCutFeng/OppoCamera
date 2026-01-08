package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.videoeditorpage.video.cache.CacheType;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AudioGenerator.kt */
/* loaded from: classes11.dex */
public final class xb1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12037a;
    public final String b;
    public final ArrayMap<String, Pair<String, String>> c = new ArrayMap<>();
    public int d;

    /* compiled from: AudioGenerator.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.AudioGenerator", f = "AudioGenerator.kt", i = {0, 0, 0, 0}, l = {80, 84}, m = "convertMediaFile", n = {"this", "convert", "srcFilePath", "dstFilePath"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes11.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ xb1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xb1 xb1, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = xb1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, null, this);
        }
    }

    public xb1() {
        String cacheTypeDir = CacheType.AUDIO.getCacheTypeDir();
        this.f12037a = cacheTypeDir;
        StringBuilder b = zm7.b(cacheTypeDir, "ThumbnailCache");
        b.append(tt7.c);
        this.b = b.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.oplus.aiunit.vision.laa r19, java.lang.String r20, kotlin.coroutines.Continuation<? super java.lang.String> r21) {
        /*
        // Method dump skipped, instructions count: 322
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xb1.a(com.oplus.aiunit.vision.laa, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
