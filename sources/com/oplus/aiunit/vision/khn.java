package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoPlayProductTracker.kt */
@SourceDebugExtension({"SMAP\nVideoPlayProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/VideoPlayProductTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,334:1\n1#2:335\n13374#3,3:336\n*S KotlinDebug\n*F\n+ 1 VideoPlayProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/VideoPlayProductTracker\n*L\n275#1:336,3\n*E\n"})
/* loaded from: classes8.dex */
public final class khn {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f6321a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public Integer d;
    public boolean e;

    /* compiled from: VideoPlayProductTracker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f6322a;
        public final WeakReference<AVPlayer> b;
        public final long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public final StringBuffer i;

        public a() {
            throw null;
        }

        public a(Uri uri, WeakReference weakReference, long j) {
            StringBuffer stringBuffer = new StringBuffer();
            Intrinsics.checkNotNullParameter(uri, "uriKey");
            Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
            Intrinsics.checkNotNullParameter(stringBuffer, "playerDetailsInfo");
            this.f6322a = uri;
            this.b = weakReference;
            this.c = j;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = stringBuffer;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f6322a, aVar.f6322a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && Intrinsics.areEqual(this.i, aVar.i)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.i.hashCode() + u8b.a(this.h, u8b.a(this.g, u8b.a(this.f, u8b.a(this.e, u8b.a(this.d, u8b.a(this.c, (hashCode + (this.f6322a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            return "PlayBackTrackInfo(uriKey=" + this.f6322a + ", avPlayerRef=" + this.b + ", playerCreateTime=" + this.c + ", playerStartRenderTime=" + this.d + ", playStartTime=" + this.e + ", unMutedPlayStartTime=" + this.f + ", unMutedPlayedTime=" + this.g + ", playedTime=" + this.h + ", playerDetailsInfo=" + ((Object) this.i) + ')';
        }
    }

    public khn(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.f6321a = photoViewModel;
    }

    public static void b(Function1 function1) {
        function1.invoke(Long.valueOf(System.currentTimeMillis()));
    }

    public final void a(int i, Uri uri, String str, String str2, WeakReference<AVPlayer> weakReference, Function1<? super ExtraMap, Unit> function1) {
        Uri uri2;
        Integer num;
        Uri uri3;
        a aVar;
        String str3;
        Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
        Intrinsics.checkNotNullParameter(str2, "actionData");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        Intrinsics.checkNotNullParameter(function1, "content");
        LinkedHashMap linkedHashMap = this.b;
        if (uri == null) {
            uri2 = (Uri) linkedHashMap.get(Integer.valueOf(i));
            if (uri2 == null) {
                return;
            }
        } else {
            uri2 = uri;
        }
        int hashCode = str.hashCode();
        LinkedHashMap linkedHashMap2 = this.c;
        boolean z = true;
        int i2 = 0;
        switch (hashCode) {
            case -1763616987:
                if (str.equals("ACTION_CREATE")) {
                    b(new lhn(this, uri2, i, weakReference));
                    return;
                }
                return;
            case -1685765444:
                if (str.equals("ACTION_FINISH") && (num = this.d) != null && (uri3 = (Uri) linkedHashMap.get(Integer.valueOf(num.intValue()))) != null && (aVar = (a) linkedHashMap2.remove(uri3)) != null) {
                    WeakReference<AVPlayer> weakReference2 = aVar.b;
                    if (weakReference2.get() != null && !this.e) {
                        b(new nhn(this, uri3));
                        b(new mhn(this, true, uri3));
                        h2h a0 = this.f6321a.a0();
                        a0.q(a0, MapsKt.mapOf(TuplesKt.to("render_fps_avg", "NaN"), TuplesKt.to("render_fps_min", "NaN"), TuplesKt.to("render_fps_max", "NaN"), TuplesKt.to("upload_speed_min", "NaN"), TuplesKt.to("upload_speed_max", "NaN"), TuplesKt.to("upload_speed_avg", "NaN"), TuplesKt.to("play_duration", String.valueOf(aVar.h)), TuplesKt.to("mute_play_duration", String.valueOf(aVar.h - aVar.g)), TuplesKt.to("video_open", String.valueOf(aVar.d - aVar.c)), TuplesKt.to("end_type", str2)), weakReference2);
                        this.e = true;
                        return;
                    }
                    return;
                }
                return;
            case -1345914945:
                if (str.equals("ACTION_RENDER")) {
                    b(new phn(this, uri2));
                    return;
                }
                return;
            case -1251728805:
                if (str.equals("ACTION_UNMUTE")) {
                    b(new mhn(this, false, uri2));
                    return;
                }
                return;
            case -529033961:
                if (str.equals("ACTION_INFO")) {
                    ExtraMap extraMap = new ExtraMap();
                    function1.invoke(extraMap);
                    a aVar2 = (a) linkedHashMap2.get(uri2);
                    if (aVar2 != null) {
                        String string$default = ExtraMap.getString$default(extraMap, "extra", null, 2, null);
                        String string$default2 = ExtraMap.getString$default(extraMap, "details", null, 2, null);
                        StringBuffer stringBuffer = aVar2.i;
                        if (stringBuffer.length() != 0) {
                            z = false;
                        }
                        if (z) {
                            str3 = "[";
                        } else {
                            str3 = ",";
                        }
                        stringBuffer.append(str3);
                        String[] strArr = {str2, string$default, string$default2};
                        StringBuffer stringBuffer2 = new StringBuffer("{");
                        int i3 = 0;
                        while (i2 < 3) {
                            String str4 = strArr[i2];
                            int i4 = i3 + 1;
                            if (i3 != ArraysKt.getLastIndex(strArr)) {
                                stringBuffer2.append(str4 + FileHighlighter.PARAMS_DIVIDER);
                            } else {
                                stringBuffer2.append(str4);
                            }
                            i2++;
                            i3 = i4;
                        }
                        stringBuffer2.append("}");
                        stringBuffer.append(stringBuffer2);
                        return;
                    }
                    return;
                }
                return;
            case -528907646:
                if (str.equals("ACTION_MUTE")) {
                    b(new mhn(this, true, uri2));
                    return;
                }
                return;
            case -528827491:
                if (str.equals("ACTION_PLAY")) {
                    b(new ohn(this, uri2));
                    return;
                }
                return;
            case 785908365:
                if (str.equals("ACTION_PAUSE")) {
                    b(new nhn(this, uri2));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
