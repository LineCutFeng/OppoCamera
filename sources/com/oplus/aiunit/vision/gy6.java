package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.standard_lib.codec.player.effect.EffectUtil$getEisInfo$eisType$1;
import com.oplus.tblplayer.mediainfo.Mp4Util;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectUtil.kt */
@SourceDebugExtension({"SMAP\nEffectUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectUtil.kt\ncom/oplus/gallery/standard_lib/codec/player/effect/EffectUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes10.dex */
public final class gy6 {

    /* compiled from: EffectUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getEisData] can not get eis data , cause video file no exist";
        }
    }

    /* compiled from: EffectUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $offset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$offset = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mu7.a(new StringBuilder("[getEisData] can not get eis data , cause offset error , offset : "), this.$offset, ' ');
        }
    }

    /* compiled from: EffectUtil.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $offset;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, Uri uri) {
            super(0);
            this.$offset = j;
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getEisData] can not get eis data , cause illegal input. offset = " + this.$offset + ", uri = " + this.$uri;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x00e0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.Object] */
    @JvmStatic
    public static final String a(Uri uri, String str, long j) {
        boolean z;
        Object obj;
        String str2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = null;
        String str4 = "";
        if (!z) {
            if (!j5i.a(str)) {
                kg8.s("EffectUtil", 3, null, a.INSTANCE, 4);
                return null;
            } else if (new File(str).length() < j || j < 0) {
                kg8.s("EffectUtil", 3, null, new b(j), 4);
                return null;
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    String livePhotoExtension = Mp4Util.getLivePhotoExtension(new File(str), j);
                    if (livePhotoExtension == null) {
                        livePhotoExtension = str4;
                    } else {
                        Intrinsics.checkNotNull(livePhotoExtension);
                    }
                    str2 = Result.m99constructorimpl(livePhotoExtension);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    str2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r11 = Result.m102exceptionOrNullimpl(str2);
                if (r11 != null) {
                    kg8.H("EffectUtil", 3, new hy6(r11));
                }
                if (!Result.m105isFailureimpl(str2)) {
                    str4 = str2;
                }
                return str4;
            }
        } else if (Intrinsics.areEqual(uri, Uri.EMPTY) || j < 0) {
            kg8.s("EffectUtil", 3, null, new c(j, uri), 4);
            return null;
        } else {
            try {
                Result.Companion companion3 = Result.Companion;
                ut7 j2 = ut7.j();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ParcelFileDescriptor e = j2.e(context, uri);
                if (e != null) {
                    FileInputStream fileInputStream = new FileInputStream(e.getFileDescriptor());
                    try {
                        fileInputStream.skip(j);
                        byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
                        CloseableKt.closeFinally(fileInputStream, null);
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readBytes);
                        CloseableKt.closeFinally(e, null);
                        str3 = Mp4Util.getLivePhotoExtension(byteArrayInputStream);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            CloseableKt.closeFinally(fileInputStream, th2);
                        }
                    }
                }
                if (str3 == null) {
                    str3 = str4;
                }
                obj = Result.m99constructorimpl(str3);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable r112 = Result.m102exceptionOrNullimpl(obj);
            if (r112 != null) {
                kg8.H("EffectUtil", 3, new iy6(r112));
            }
            String str5 = str4;
            if (!Result.m105isFailureimpl(obj)) {
                str5 = obj;
            }
            return str5;
        }
    }

    public static l07 b(Uri uri, long j) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter("", "filePath");
        String a2 = a(uri, "", j);
        if (a2 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(a2, "eisData");
        Type type = new EffectUtil$getEisInfo$eisType$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return (l07) ydb.d(a2, type);
    }

    @JvmStatic
    public static final Float c(long j, Uri uri) {
        List<Float> b2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        l07 b3 = b(uri, j);
        if (b3 == null || (b2 = b3.b()) == null) {
            kg8.b("EffectUtil", 3, "[getVideoEisFactor] Failed to get video crop scale");
            return null;
        } else if (b2.size() < 2) {
            kg8.b("EffectUtil", 3, "[getVideoEisFactor] cropScaleList size is invalid, cropScaleList: " + b2);
            return null;
        } else {
            kg8.b("EffectUtil", 3, "[getVideoEisFactor] cropScaleList: " + b2);
            return b2.get(0);
        }
    }
}
